package kr.teamocto.wiring;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
public class MainActivity extends Activity {
  private WebView web; private View full; private FrameLayout root;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    root = new FrameLayout(this); web = new WebView(this); root.addView(web); setContentView(root);
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true);
    s.setAllowFileAccessFromFileURLs(true); s.setBuiltInZoomControls(false); s.setSupportZoom(false); s.setTextZoom(100);
    web.setWebViewClient(new WebViewClient());
    web.setWebChromeClient(new WebChromeClient() {
      @Override public void onShowCustomView(View v, CustomViewCallback cb) { full = v; root.addView(v); web.setVisibility(View.GONE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY); }
      @Override public void onHideCustomView() { if (full != null) { root.removeView(full); full = null; } web.setVisibility(View.VISIBLE);
        getWindow().getDecorView().setSystemUiVisibility(0); }
    });
    if (b != null) web.restoreState(b); else web.loadUrl("file:///android_asset/www/index.html");
  }
  @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); web.saveState(o); }
  @Override public void onBackPressed() { if (web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
