package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811010x7Q {
    public static C0OA2 LIZ;
    public static int LIZIZ;

    public static void LIZ(C0OA2 bubble, int i, View view, int i2) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        C0OA2 c0oa2 = LIZ;
        if (c0oa2 != null && c0oa2.isShowing()) {
            if (i > LIZIZ) {
                C0OA2 c0oa22 = LIZ;
                if (c0oa22 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa22);
                }
                bubble.LJI(view, i2, false);
                LIZ = bubble;
                LIZIZ = i;
                return;
            }
            return;
        }
        bubble.LJI(view, i2, false);
        LIZ = bubble;
        LIZIZ = i;
    }
}
