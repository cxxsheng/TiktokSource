package X;

import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779260wID {
    public final BitMatrix LIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final InterfaceC1779110wHy LJIIIIZZ;
    public final List<C1779320wIJ> LIZIZ = new ArrayList(5);
    public final int[] LJII = new int[3];

    public final boolean LIZ(int[] iArr) {
        float f = this.LJI;
        float f2 = f / 2.0f;
        int i = 0;
        while (Math.abs(f - iArr[i]) < f2) {
            i++;
            if (i >= 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1779320wIJ LIZIZ(int r14, int r15, int[] r16) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779260wID.LIZIZ(int, int, int[]):X.0wIJ");
    }

    public C1779260wID(BitMatrix bitMatrix, int i, int i2, int i3, int i4, float f, InterfaceC1779110wHy interfaceC1779110wHy) {
        this.LIZ = bitMatrix;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = f;
        this.LJIIIIZZ = interfaceC1779110wHy;
    }
}
