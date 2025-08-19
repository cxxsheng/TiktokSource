package X;

import com.bytedance.fresco.sr.SRPostProcessor;

/* renamed from: X.0z67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887080z67 {
    public static volatile SRPostProcessor LIZ;

    public static SRPostProcessor LIZ(int i) {
        if (i == 32768) {
            if (LIZ == null) {
                return null;
            }
            LIZ.updateScaleTypeAndEnableAllSr(32768, true);
            return LIZ;
        }
        if (LIZ == null) {
            return null;
        }
        LIZ.updateScaleTypeAndEnableAllSr(i, false);
        return LIZ;
    }

    public static void LIZIZ(int i, int i2) {
        if (LIZ == null) {
            LIZ = new SRPostProcessor(32768, i, i2, true);
        }
    }
}
