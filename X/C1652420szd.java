package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652420szd {
    public static final int LIZ = C1621630sBy.LJ(R.color.__res_0x7f061cbf);
    public static final String LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11af16);
    public static int LIZJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9);
    public static long LIZLLL = SystemClock.uptimeMillis();

    public static int LIZ() {
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIJI.getValue()).booleanValue()) {
            return LIZ;
        }
        return C1621630sBy.LJ(R.color.__res_0x7f061cbf);
    }

    public static String LIZJ() {
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIJI.getValue()).booleanValue()) {
            String sendText = LIZIZ;
            Intrinsics.checkNotNullExpressionValue(sendText, "sendText");
            return sendText;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af16);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @JvmStatic
    public static final int LIZIZ(int i) {
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIJI.getValue()).booleanValue() && i == R.dimen.__res_0x7f070be9) {
            if (SystemClock.uptimeMillis() - LIZLLL > 1000) {
                LIZJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9);
                LIZLLL = SystemClock.uptimeMillis();
            }
            return LIZJ;
        }
        return C1621630sBy.LJIIIIZZ(i);
    }
}
