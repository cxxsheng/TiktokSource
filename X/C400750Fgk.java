package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.HashMap;

@ABKey("nearby_diamond_lynx_pre_opt")
/* renamed from: X.0Fgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400750Fgk {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final ArrayList<C990380blp> LJ;
    public static final HashMap<String, Integer> LJFF;

    static {
        int iIntValue;
        boolean z;
        int iIntValue2;
        ArrayList<C990380blp> arrayList;
        HashMap<String, Integer> mapLIZLLL;
        Integer numLIZ;
        Integer numLIZIZ;
        Integer numLIZ2;
        Integer numLIZIZ2;
        C400740Fgj c400740Fgj = (C400740Fgj) ABManager.getInstance().getValueSafely(true, "nearby_diamond_lynx_pre_opt", 31744, C400740Fgj.class, new C400740Fgj(0, 0, new ArrayList(), new HashMap()));
        int iIntValue3 = 0;
        if (c400740Fgj != null && (numLIZIZ2 = c400740Fgj.LIZIZ()) != null) {
            iIntValue = numLIZIZ2.intValue();
        } else {
            iIntValue = 0;
        }
        boolean z2 = true;
        if (iIntValue > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (c400740Fgj == null || (numLIZ2 = c400740Fgj.LIZ()) == null || numLIZ2.intValue() <= 0) {
            z2 = false;
        }
        LIZIZ = z2;
        if (c400740Fgj != null && (numLIZIZ = c400740Fgj.LIZIZ()) != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = 0;
        }
        LIZJ = iIntValue2;
        if (c400740Fgj != null && (numLIZ = c400740Fgj.LIZ()) != null) {
            iIntValue3 = numLIZ.intValue();
        }
        LIZLLL = iIntValue3;
        if (c400740Fgj == null || (arrayList = c400740Fgj.LIZJ()) == null) {
            arrayList = new ArrayList<>();
        }
        LJ = arrayList;
        if (c400740Fgj != null) {
            mapLIZLLL = c400740Fgj.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        LJFF = mapLIZLLL;
    }
}
