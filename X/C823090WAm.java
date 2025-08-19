package X;

import android.webkit.WebSettings;

/* renamed from: X.0WAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823090WAm {
    public static void LIZ(C823080WAl c823080WAl) {
        if (c823080WAl == null) {
            return;
        }
        c823080WAl.removeJavascriptInterface("searchBoxJavaBridge_");
        c823080WAl.removeJavascriptInterface("accessibility");
        c823080WAl.removeJavascriptInterface("accessibilityTraversal");
        WebSettings settings = c823080WAl.getSettings();
        if (settings != null) {
            try {
                settings.setSavePassword(false);
                settings.setAllowFileAccess(false);
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            } catch (Exception e) {
                C0IFT.LIZLLL("WebViewUtils", "Exception", e);
            }
            settings.setJavaScriptEnabled(true);
        }
    }
}
