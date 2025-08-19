package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_vision_question_orientation")
/* renamed from: X.0UZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778700UZt {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final float LJ;

    static {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        float fFloatValue;
        C778690UZs c778690UZs = (C778690UZs) ABManager.getInstance().getValueSafely(true, "search_vision_question_orientation", 31744, C778690UZs.class, new C778690UZs(20, 30, 20, 45, Float.valueOf(0.3f)));
        if (c778690UZs == null) {
            c778690UZs = new C778690UZs(20, 30, 20, 45, Float.valueOf(0.3f));
        }
        Integer numLIZ = c778690UZs.LIZ();
        int iIntValue4 = 20;
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 20;
        }
        LIZ = iIntValue;
        Integer numLIZLLL = c778690UZs.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue2 = numLIZLLL.intValue();
        } else {
            iIntValue2 = 30;
        }
        LIZIZ = iIntValue2;
        Integer numLIZIZ = c778690UZs.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue4 = numLIZIZ.intValue();
        }
        LIZJ = iIntValue4;
        Integer numLJ = c778690UZs.LJ();
        if (numLJ != null) {
            iIntValue3 = numLJ.intValue();
        } else {
            iIntValue3 = 45;
        }
        LIZLLL = iIntValue3;
        Float fLIZJ = c778690UZs.LIZJ();
        if (fLIZJ != null) {
            fFloatValue = fLIZJ.floatValue();
        } else {
            fFloatValue = 0.3f;
        }
        LJ = fFloatValue;
    }
}
