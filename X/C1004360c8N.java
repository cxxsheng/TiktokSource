package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("nearby_feed_net_retry_config")
/* renamed from: X.0c8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004360c8N {
    public static final C1004370c8O LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    @JvmStatic
    public static final int LIZ() {
        int iIntValue;
        Integer numLIZJ;
        Integer numLIZJ2;
        C1004370c8O c1004370c8O = LIZ;
        if (c1004370c8O != null && (numLIZJ2 = c1004370c8O.LIZJ()) != null) {
            iIntValue = numLIZJ2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue <= 0 || c1004370c8O == null || (numLIZJ = c1004370c8O.LIZJ()) == null) {
            return 5;
        }
        return numLIZJ.intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Integer numLIZIZ;
        Integer numLIZLLL;
        Integer numLIZ;
        Integer numLJFF;
        Integer numLJI;
        Integer numLJ;
        C1004370c8O c1004370c8O = (C1004370c8O) ABManager.getInstance().getValueSafely(true, "nearby_feed_net_retry_config", 31744, C1004370c8O.class, new C1004370c8O(0, 0, 0, 0, 0, 0, 0));
        LIZ = c1004370c8O;
        boolean z6 = true;
        if (c1004370c8O != null && (numLJ = c1004370c8O.LJ()) != null && numLJ.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (c1004370c8O != null && (numLJI = c1004370c8O.LJI()) != null && numLJI.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (c1004370c8O != null && (numLJFF = c1004370c8O.LJFF()) != null && numLJFF.intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (c1004370c8O != null && (numLIZ = c1004370c8O.LIZ()) != null && numLIZ.intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        if (c1004370c8O != null && (numLIZLLL = c1004370c8O.LIZLLL()) != null && numLIZLLL.intValue() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJFF = z5;
        if (c1004370c8O == null || (numLIZIZ = c1004370c8O.LIZIZ()) == null || numLIZIZ.intValue() != 1) {
            z6 = false;
        }
        LJI = z6;
    }
}
