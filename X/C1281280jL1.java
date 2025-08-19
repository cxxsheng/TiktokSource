package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.lynx.webview.internal.TTWebContext;

/* renamed from: X.0jL1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281280jL1 {
    public static C1281280jL1 LIZIZ;
    public final Keva LIZ;

    public static C1281280jL1 LIZ() {
        if (LIZIZ == null) {
            synchronized (C1281280jL1.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1281280jL1(TTWebContext.getInstance().LIZ);
                }
            }
        }
        return LIZIZ;
    }

    public C1281280jL1(Context context) {
        KevaBuilder.getInstance().setContext(context);
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("WebViewBytedanceKeva", 1);
    }
}
