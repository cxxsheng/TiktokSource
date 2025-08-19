package X;

import com.facebook.common.logging.FLog;
import java.io.InputStream;

/* renamed from: X.0z8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888790z8s {
    public static final Class<?> LIZ = C1888790z8s.class;

    public static int LIZ(int i, InputStream inputStream) {
        int i2;
        int i3;
        boolean z;
        C1888950z98 c1888950z98 = new C1888950z98();
        if (i > 8) {
            int iLIZ = C1888930z96.LIZ(inputStream, 4, false);
            int i4 = i - 4;
            Class<?> cls = LIZ;
            if (iLIZ != 1229531648) {
                if (iLIZ != 1296891946) {
                    FLog.e(cls, "Invalid TIFF header");
                    i2 = 0;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            c1888950z98.LIZ = z;
            int iLIZ2 = C1888930z96.LIZ(inputStream, 4, z);
            c1888950z98.LIZIZ = iLIZ2;
            i2 = i4 - 4;
            if (iLIZ2 < 8 || iLIZ2 - 8 > i2) {
                FLog.e(cls, "Invalid offset");
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        int i5 = c1888950z98.LIZIZ - 8;
        if (i2 == 0 || i5 > i2) {
            return 0;
        }
        inputStream.skip(i5);
        int i6 = i2 - i5;
        boolean z2 = c1888950z98.LIZ;
        if (i6 >= 14) {
            int iLIZ3 = C1888930z96.LIZ(inputStream, 2, z2);
            int i7 = i6 - 2;
            while (true) {
                int i8 = iLIZ3 - 1;
                if (iLIZ3 > 0 && i7 >= 12) {
                    i3 = i7 - 2;
                    if (C1888930z96.LIZ(inputStream, 2, z2) == 274) {
                        break;
                    }
                    inputStream.skip(10L);
                    i7 = i3 - 10;
                    iLIZ3 = i8;
                } else {
                    break;
                }
            }
        } else {
            i3 = 0;
        }
        boolean z3 = c1888950z98.LIZ;
        if (i3 < 10 || C1888930z96.LIZ(inputStream, 2, z3) != 3 || C1888930z96.LIZ(inputStream, 4, z3) != 1) {
            return 0;
        }
        int iLIZ4 = C1888930z96.LIZ(inputStream, 2, z3);
        C1888930z96.LIZ(inputStream, 2, z3);
        return iLIZ4;
    }
}
