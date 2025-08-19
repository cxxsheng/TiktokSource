package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1HHM config, String str) {
        C1HHN c1hhnLJII;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!Intrinsics.areEqual(config.LIZ(), "single") || (c1hhnLJII = config.LJII(str)) == null) {
            return false;
        }
        if (StringUtilsKt.isNonNullOrEmpty(config.LIZ()) && StringUtilsKt.isNonNullOrEmpty(config.LIZIZ()) && config.LJ() != null && config.LJI() >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (c1hhnLJII.LJIJ() > 0 && c1hhnLJII.LJIIIIZZ() > 0 && StringUtilsKt.isNonNullOrEmpty(c1hhnLJII.LIZLLL()) && StringUtilsKt.isNonNullOrEmpty(c1hhnLJII.LJIIZILJ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        CrashlyticsWrapper.log(6, "generic_button_error", "generic button config format error.");
        return false;
    }
}
