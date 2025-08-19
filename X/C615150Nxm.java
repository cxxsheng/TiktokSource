package X;

/* renamed from: X.0Nxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615150Nxm {
    public static C615160Nxn LIZ(C615170Nxo c615170Nxo) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        if (c615170Nxo == null) {
            return C615160Nxn.LJ;
        }
        Float fLIZJ = c615170Nxo.LIZJ();
        float fFloatValue4 = 0.0f;
        if (fLIZJ != null) {
            fFloatValue = fLIZJ.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Float fLIZLLL = c615170Nxo.LIZLLL();
        if (fLIZLLL != null) {
            fFloatValue2 = fLIZLLL.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float fLIZIZ = c615170Nxo.LIZIZ();
        if (fLIZIZ != null) {
            fFloatValue3 = fLIZIZ.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        Float fLIZ = c615170Nxo.LIZ();
        if (fLIZ != null) {
            fFloatValue4 = fLIZ.floatValue();
        }
        return new C615160Nxn(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4);
    }
}
