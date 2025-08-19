package X;

/* renamed from: X.1Iyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405031Iyg {
    public final C2405061Iyj LIZ = new C2405061Iyj();
    public final C2405051Iyi LIZIZ = new C2405051Iyi();
    public final short[] LIZJ = new short[192];
    public final short[] LIZLLL = new short[12];
    public final short[] LJ = new short[12];
    public final short[] LJFF = new short[12];
    public final short[] LJI = new short[12];
    public final short[] LJII = new short[192];
    public final C2405071Iyk[] LJIIIIZZ = new C2405071Iyk[4];
    public final short[] LJIIIZ = new short[114];
    public final C2405071Iyk LJIIJ = new C2405071Iyk(4);
    public final C2405041Iyh LJIIJJI = new C2405041Iyh();
    public final C2405041Iyh LJIIL = new C2405041Iyh();
    public final C2405011Iye LJIILIIL = new C2405011Iye();
    public int LJIILJJIL = -1;
    public int LJIILL = -1;
    public int LJIILLIIL;

    public C2405031Iyg() {
        int i = 0;
        do {
            this.LJIIIIZZ[i] = new C2405071Iyk(6);
            i++;
        } while (i < 4);
    }

    public final boolean LIZIZ(byte[] bArr) {
        if (bArr.length < 5) {
            return false;
        }
        int i = bArr[0] & 255;
        int i2 = i % 9;
        int i3 = i / 9;
        int i4 = i3 % 5;
        int i5 = i3 / 5;
        int i6 = 0;
        int i7 = 0;
        do {
            int i8 = i6 + 1;
            i7 += (bArr[i8] & 255) << (i6 * 8);
            i6 = i8;
        } while (i6 < 4);
        if (i2 > 8 || i4 > 4 || i5 > 4) {
            return false;
        }
        C2405011Iye c2405011Iye = this.LJIILIIL;
        if (c2405011Iye.LIZ == null || c2405011Iye.LIZIZ != i2 || c2405011Iye.LIZJ != i4) {
            c2405011Iye.LIZJ = i4;
            c2405011Iye.LIZLLL = (1 << i4) - 1;
            c2405011Iye.LIZIZ = i2;
            int i9 = 1 << (i2 + i4);
            c2405011Iye.LIZ = new C2405021Iyf[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                c2405011Iye.LIZ[i10] = new C2405021Iyf();
            }
        }
        int i11 = 1 << i5;
        this.LJIIJJI.LIZ(i11);
        this.LJIIL.LIZ(i11);
        this.LJIILLIIL = i11 - 1;
        if (i7 < 0) {
            return false;
        }
        if (this.LJIILJJIL != i7) {
            this.LJIILJJIL = i7;
            int iMax = Math.max(i7, 1);
            this.LJIILL = iMax;
            C2405061Iyj c2405061Iyj = this.LIZ;
            int iMax2 = Math.max(iMax, 4096);
            if (c2405061Iyj.LIZ == null || c2405061Iyj.LIZJ != iMax2) {
                c2405061Iyj.LIZ = new byte[iMax2];
            }
            c2405061Iyj.LIZJ = iMax2;
            c2405061Iyj.LIZIZ = 0;
            c2405061Iyj.LIZLLL = 0;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x029d, code lost:
    
        r17.LIZ.LIZ();
        r0 = r17.LIZ;
        r0.LIZ();
        r0.LJ = null;
        r17.LIZIZ.LIZJ = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02af, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.io.InputStream r18, java.io.OutputStream r19, long r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2405031Iyg.LIZ(java.io.InputStream, java.io.OutputStream, long):boolean");
    }
}
