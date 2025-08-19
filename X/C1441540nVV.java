package X;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0nVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441540nVV {
    @JvmStatic
    public static final int LIZLLL(int i) {
        if (i == 1) {
            return R.drawable.__res_0x7f086465;
        }
        if (i == 2) {
            return R.drawable.__res_0x7f086467;
        }
        if (i == 3) {
            return R.drawable.__res_0x7f086466;
        }
        if (i != 4) {
            return 0;
        }
        return R.drawable.__res_0x7f086468;
    }

    @JvmStatic
    public static final Boolean LIZ() {
        return C07OV.LIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Integer value = C1773906qM.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        C1773906qM c1773906qM = C1773906qM.LIZ;
        Integer value = c1773906qM.getValue();
        if (value == null || value.intValue() != 2) {
            Integer value2 = c1773906qM.getValue();
            if (value2 != null && value2.intValue() == 3) {
                return true;
            }
            return false;
        }
        return true;
    }
}
