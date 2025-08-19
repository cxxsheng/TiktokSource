package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.1G9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2332001G9z {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final /* synthetic */ C2331981G9x LJIIIZ;

    public final void LIZ() {
        C2331981G9x c2331981G9x = this.LJIIIZ;
        int[] iArr = c2331981G9x.LIZ;
        int[] iArr2 = c2331981G9x.LIZIZ;
        int i = UserPublishActiveness.INVALID_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        int i5 = 0;
        int i6 = UserPublishActiveness.INVALID_VALUE;
        int i7 = UserPublishActiveness.INVALID_VALUE;
        for (int i8 = this.LIZ; i8 <= this.LIZIZ; i8++) {
            int i9 = iArr[i8];
            i5 += iArr2[i9];
            int i10 = (i9 >> 10) & 31;
            int i11 = (i9 >> 5) & 31;
            int i12 = i9 & 31;
            if (i10 > i2) {
                i2 = i10;
            }
            if (i10 < i) {
                i = i10;
            }
            if (i11 > i3) {
                i3 = i11;
            }
            if (i11 < i6) {
                i6 = i11;
            }
            if (i12 > i4) {
                i4 = i12;
            }
            if (i12 < i7) {
                i7 = i12;
            }
        }
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i6;
        this.LJI = i3;
        this.LJII = i7;
        this.LJIIIIZZ = i4;
        this.LIZJ = i5;
    }

    public C2332001G9z(C2331981G9x c2331981G9x, int i, int i2) {
        this.LJIIIZ = c2331981G9x;
        this.LIZ = i;
        this.LIZIZ = i2;
        LIZ();
    }
}
