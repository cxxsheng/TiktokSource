package X;

import android.content.Context;
import com.bytedance.lynx.webview.adblock.TTAdblockEngineFactory;
import com.bytedance.lynx.webview.adblock.TTWebViewAdblockWrapper;

/* renamed from: X.19pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21698219pB {
    public TTWebViewAdblockWrapper LIZ;
    public final Object LIZIZ = new Object();

    public final String LIZIZ(String str) {
        synchronized (this.LIZIZ) {
            TTWebViewAdblockWrapper tTWebViewAdblockWrapper = this.LIZ;
            if (tTWebViewAdblockWrapper != null) {
                return tTWebViewAdblockWrapper.LJ(str);
            }
            return "";
        }
    }

    public C21698219pB(Context context, String str) {
    }

    public final boolean LIZ(String str, String str2, TTAdblockEngineFactory.ResourceType resourceType) {
        synchronized (this.LIZIZ) {
            TTWebViewAdblockWrapper tTWebViewAdblockWrapper = this.LIZ;
            if (tTWebViewAdblockWrapper != null) {
                return tTWebViewAdblockWrapper.LIZLLL(resourceType.getValue(), str, str2);
            }
            return false;
        }
    }
}
