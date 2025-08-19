package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029817Bd {
    public static C17B7 LIZ(C17B8 param) {
        Float fLIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LIZ == 0 || param.LIZIZ == 0 || (fLIZ = param.LIZ()) == null) {
            return null;
        }
        float fFloatValue = fLIZ.floatValue();
        int i = param.LIZ;
        int i2 = param.LIZIZ;
        if (i / i2 > fFloatValue) {
            Integer numLIZIZ = C21033817Cr.LIZIZ(i2, param.LIZ());
            if (numLIZIZ == null) {
                return null;
            }
            return new C17B7(numLIZIZ.intValue(), i2, 0, (int) ((param.LIZ - r1) / 2.0f));
        }
        Integer numLIZ = C21033817Cr.LIZ(i, param.LIZ());
        if (numLIZ == null) {
            return null;
        }
        return new C17B7(i, numLIZ.intValue(), (int) ((param.LIZIZ - r1) / 2.0f), 0);
    }
}
