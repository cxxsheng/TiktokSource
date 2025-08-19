package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_feed_cache_config_opt")
/* renamed from: X.0c6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003150c6Q {
    public static final boolean LIZ;
    public static final long LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    static {
        boolean z;
        long jLongValue;
        boolean z2;
        boolean z3;
        boolean z4;
        Integer numLJ;
        Integer numLIZIZ;
        Integer numLJFF;
        Integer numLIZJ;
        Long lLIZ;
        Integer numLIZLLL;
        C1003160c6R c1003160c6R = (C1003160c6R) ABManager.getInstance().getValueSafely(true, "nearby_feed_cache_config_opt", 31744, C1003160c6R.class, new C1003160c6R(0, 0L, 0, 0, 0, 0));
        boolean z5 = true;
        if (c1003160c6R != null && (numLIZLLL = c1003160c6R.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (c1003160c6R != null && (lLIZ = c1003160c6R.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        LIZIZ = jLongValue;
        if (c1003160c6R != null && (numLIZJ = c1003160c6R.LIZJ()) != null && numLIZJ.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (c1003160c6R != null && (numLJFF = c1003160c6R.LJFF()) != null && numLJFF.intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (c1003160c6R != null && (numLIZIZ = c1003160c6R.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        if (c1003160c6R == null || (numLJ = c1003160c6R.LJ()) == null || numLJ.intValue() != 1) {
            z5 = false;
        }
        LJFF = z5;
    }
}
