package bytekn.foundation.encryption;

import X.AbstractC2315571Fdg;
import X.C2316041FeR;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MD5 extends AbstractC2315571Fdg {
    public static final Companion LJIIIIZZ = new Companion();
    public static final int[] LJIIIZ = {7, 12, 17, 22, 5, 9, 14, 20, 4, 11, 16, 23, 6, 10, 15, 21};
    public static final int[] LJIIJ;
    public final int[] LJFF = new int[4];
    public final int[] LJI = new int[4];
    public final int[] LJII = new int[16];

    public static final class Companion extends C2316041FeR {
        public Companion() {
            super(AFLambdaS348S0000000_50.get$arr$(0));
        }
    }

    public MD5() {
        LIZJ();
    }

    @Override // X.AbstractC2315571Fdg
    public final void LIZJ() {
        int[] iArr = this.LJFF;
        iArr[0] = 1732584193;
        iArr[1] = -271733879;
        iArr[2] = -1732584194;
        iArr[3] = 271733878;
    }

    static {
        int[] iArr = new int[64];
        int i = 0;
        do {
            iArr[i] = (int) (4294967296L * Math.abs(Math.sin(i + 1.0d)));
            i++;
        } while (i < 64);
        LJIIJ = iArr;
    }

    @Override // X.AbstractC2315571Fdg
    public final void LIZ(byte[] out) {
        Intrinsics.checkNotNullParameter(out, "out");
        int i = 0;
        do {
            out[i] = (byte) (this.LJFF[i / 4] >>> ((i % 4) * 8));
            i++;
        } while (i < 16);
    }

    @Override // X.AbstractC2315571Fdg
    public final byte[] LIZIZ(long j) {
        long j2 = 8;
        int i = this.LIZ;
        long j3 = ((j + j2) / i) + 1;
        long j4 = j2 * j;
        int i2 = (int) ((j3 * i) - j);
        byte[] bArr = new byte[i2];
        int i3 = 0;
        bArr[0] = Byte.MIN_VALUE;
        do {
            bArr[(i2 - 8) + i3] = (byte) (j4 >>> (i3 * 8));
            i3++;
        } while (i3 < 8);
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    @Override // X.AbstractC2315571Fdg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(byte[] r16) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bytekn.foundation.encryption.MD5.LIZLLL(byte[]):void");
    }
}
