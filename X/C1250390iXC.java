package X;

import java.util.Arrays;

/* renamed from: X.0iXC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250390iXC {
    public static final int[] LIZJ;
    public static final int[] LIZLLL;
    public static final C1250390iXC LJ;
    public final boolean LIZ = false;
    public final boolean LIZIZ = false;

    static {
        int[] iArr = new int[256];
        LIZJ = iArr;
        Arrays.fill(iArr, -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            char[] cArr = C1250370iXA.LJ;
            if (i2 >= 64) {
                break;
            }
            LIZJ[cArr[i2]] = i2;
            i2++;
        }
        LIZJ[61] = -2;
        int[] iArr2 = new int[256];
        LIZLLL = iArr2;
        Arrays.fill(iArr2, -1);
        while (true) {
            char[] cArr2 = C1250370iXA.LJFF;
            if (i < 64) {
                LIZLLL[cArr2[i]] = i;
                i++;
            } else {
                LIZLLL[61] = -2;
                LJ = new C1250390iXC();
                return;
            }
        }
    }
}
