package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import kotlin.Lazy;

/* renamed from: X.0ZVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905040ZVr {
    public static int LJFF() {
        if (C0ZUU.LIZ()) {
            return 0;
        }
        return C1621630sBy.LIZJ(12.0f);
    }

    public static int LIZIZ() {
        if (C0ZUU.LIZ()) {
            return C1621630sBy.LIZJ(122.0f);
        }
        return C1621630sBy.LIZJ(C912920Zkt.LIZJ.LIZ().intValue());
    }

    public static int LIZJ() {
        if (C0ZUU.LIZIZ()) {
            return C1621630sBy.LIZJ(400.0f);
        }
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZLLL(C1621630sBy.LJI());
    }

    public static int LJIIIIZZ() {
        if (C0ZUU.LIZ() && !C0ZUU.LIZJ()) {
            return C1621630sBy.LIZJ(204.0f);
        }
        if (C0ZUU.LIZIZ()) {
            return 0;
        }
        return C1621630sBy.LIZJ(140.0f);
    }

    public static int LIZLLL(boolean z) {
        if (C0ZUU.LIZIZ() && !z) {
            return C1621630sBy.LIZJ(-40.0f);
        }
        return 0;
    }

    public static int LIZ(Context context, boolean z) {
        if (C0ZUU.LIZIZ()) {
            return C1621630sBy.LIZJ(282.0f);
        }
        if (z) {
            return (UIUtils.getScreenHeight(context) * 3) / 4;
        }
        return C1621630sBy.LIZJ(282.0f);
    }

    public static int LJI(boolean z, boolean z2) {
        if (C0ZUU.LIZ() && !z && !z2) {
            return C1621630sBy.LIZJ(24.0f);
        }
        return 0;
    }

    public static int LJ(boolean z, boolean z2, boolean z3) {
        if (!C0ZUU.LIZIZ() && !z) {
            return 0;
        }
        if (!z2 && !z3) {
            if (C0ZUU.LIZ()) {
                return C1621630sBy.LIZJ(130.0f);
            }
            return C1621630sBy.LIZJ(80.0f);
        }
        if (C0ZUU.LIZ()) {
            return C1621630sBy.LIZJ(89.0f);
        }
        return C1621630sBy.LIZJ(92.0f);
    }

    public static int LJII(boolean z, boolean z2, boolean z3) {
        if (!C0ZUU.LIZIZ() && !z) {
            return 0;
        }
        if (!z2 && !z3) {
            if (C0ZUU.LIZ()) {
                return C1621630sBy.LIZJ(110.0f);
            }
            return C1621630sBy.LIZJ(60.0f);
        }
        if (C0ZUU.LIZ()) {
            return C1621630sBy.LIZJ(55.0f);
        }
        return C1621630sBy.LIZJ(56.0f);
    }
}
