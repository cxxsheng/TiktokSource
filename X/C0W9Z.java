package X;

import android.webkit.WebView;
import com.bytedance.android.ad.security.api.adlp.IAdLpSecService;
import com.bytedance.news.common.service.manager.ServiceManager;

/* renamed from: X.0W9Z, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W9Z {
    public final C0W9D LIZ;

    public final void LIZ() {
        C0W9D c0w9d = this.LIZ;
        if (c0w9d != null) {
            c0w9d.onDestroy();
        }
    }

    public C0W9Z(WebView webView, String str, String str2, String str3) {
        C0W9D c0w9dCreateAdLpSecManager;
        if (webView != null && str != null && str2 != null) {
            c0w9dCreateAdLpSecManager = ((IAdLpSecService) ServiceManager.getService(IAdLpSecService.class)).createAdLpSecManager(webView, str, str2, str3);
        } else {
            c0w9dCreateAdLpSecManager = null;
        }
        this.LIZ = c0w9dCreateAdLpSecManager;
    }
}
