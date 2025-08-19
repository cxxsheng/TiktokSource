package X;

import com.bytedance.timon.log.codec_v2.ApiCall;

/* renamed from: X.0iVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249640iVz {
    public static ApiCall LIZ(C1296300jjF c1296300jjF) {
        boolean z;
        ApiCall.TraceType traceType;
        int iLIZIZ = c1296300jjF.LIZIZ();
        int i = 0;
        if (c1296300jjF.LIZ.get() > 0) {
            z = true;
        } else {
            z = false;
        }
        int iLIZIZ2 = c1296300jjF.LIZIZ();
        String strLIZJ = c1296300jjF.LIZJ();
        String strLIZJ2 = c1296300jjF.LIZJ();
        byte b = c1296300jjF.LIZ.get();
        byte b2 = c1296300jjF.LIZ.get();
        ApiCall.TraceType[] traceTypeArrValues = ApiCall.TraceType.values();
        int length = traceTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                traceType = traceTypeArrValues[i2];
                if (traceType.ordinal() == b2) {
                    break;
                }
                i2++;
            } else {
                traceType = ApiCall.TraceType.unknown;
                break;
            }
        }
        int i3 = c1296300jjF.LIZ.getShort();
        int[] iArr = new int[i3];
        int i4 = 0;
        while (i < i3) {
            iArr[i4] = c1296300jjF.LIZ.getInt();
            i++;
            i4++;
        }
        return new ApiCall(iLIZIZ, z, iLIZIZ2, strLIZJ, strLIZJ2, b, traceType, iArr);
    }
}
