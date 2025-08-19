package X;

import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WBP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WBP {
    public static int LIZ = 1;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ > 6) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (LIZ < 3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
