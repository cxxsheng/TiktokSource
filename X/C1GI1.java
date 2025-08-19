package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: X.1GI1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GI1 {
    public final String LIZ;
    public final char[] LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final byte[] LJI;
    public final boolean[] LJII;

    public final String toString() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1GI1) {
            return Arrays.equals(this.LIZIZ, ((C1GI1) obj).LIZIZ);
        }
        return false;
    }

    public final int LIZ(char c) throws BaseEncoding.DecodingException {
        if (c <= 127) {
            byte b = this.LJI[c];
            if (b == -1) {
                if (c > ' ' && c != 127) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unrecognized character: ");
                    sb.append(c);
                    throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unrecognized character: 0x");
                sb2.append(Integer.toHexString(c));
                throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb2));
            }
            return b;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Unrecognized character: 0x");
        sb3.append(Integer.toHexString(c));
        throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb3));
    }

    public C1GI1(String str, char[] cArr) {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(str);
        this.LIZ = str;
        Preconditions.checkNotNull(cArr);
        this.LIZIZ = cArr;
        try {
            int iLIZIZ = IntMath.LIZIZ(cArr.length, RoundingMode.UNNECESSARY);
            this.LIZLLL = iLIZIZ;
            int iMin = Math.min(8, Integer.lowestOneBit(iLIZIZ));
            try {
                this.LJ = 8 / iMin;
                this.LJFF = iLIZIZ / iMin;
                this.LIZJ = cArr.length - 1;
                byte[] bArr = new byte[128];
                Arrays.fill(bArr, (byte) -1);
                for (int i = 0; i < cArr.length; i++) {
                    char c = cArr[i];
                    if (c < 128) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Preconditions.checkArgument(z, "Non-ASCII character: %s", c);
                    if (bArr[c] == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Preconditions.checkArgument(z2, "Duplicate character: %s", c);
                    bArr[c] = (byte) i;
                }
                this.LJI = bArr;
                boolean[] zArr = new boolean[this.LJ];
                for (int i2 = 0; i2 < this.LJFF; i2++) {
                    zArr[IntMath.LIZ(i2 * 8, this.LIZLLL, RoundingMode.CEILING)] = true;
                }
                this.LJII = zArr;
            } catch (ArithmeticException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal alphabet ");
                sb.append(new String(cArr));
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        } catch (ArithmeticException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Illegal alphabet length ");
            sb2.append(cArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2), e2);
        }
    }
}
