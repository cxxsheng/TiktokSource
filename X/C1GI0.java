package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.common.math.IntMath;
import java.math.RoundingMode;

/* renamed from: X.1GI0, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GI0 extends BaseEncoding {
    public final C1GI1 LIZJ;
    public final Character LIZLLL;

    public final int hashCode() {
        return this.LIZJ.hashCode() ^ Objects.hashCode(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.LIZJ.LIZ);
        if (8 % this.LIZJ.LIZLLL != 0) {
            if (this.LIZLLL == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.LIZLLL);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.common.io.BaseEncoding
    public final int LIZJ(int i) {
        return (int) (((this.LIZJ.LIZLLL * i) + 7) / 8);
    }

    @Override // com.google.common.io.BaseEncoding
    public final int LIZLLL(int i) {
        C1GI1 c1gi1 = this.LIZJ;
        return c1gi1.LJ * IntMath.LIZ(i, c1gi1.LJFF, RoundingMode.CEILING);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1GI0)) {
            return false;
        }
        C1GI0 c1gi0 = (C1GI0) obj;
        if (!this.LIZJ.equals(c1gi0.LIZJ) || !Objects.equal(this.LIZLLL, c1gi0.LIZLLL)) {
            return false;
        }
        return true;
    }

    @Override // com.google.common.io.BaseEncoding
    public final CharSequence LJ(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Character ch = this.LIZLLL;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public C1GI0(C1GI1 c1gi1, Character ch) {
        Preconditions.checkNotNull(c1gi1);
        this.LIZJ = c1gi1;
        boolean z = true;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = c1gi1.LJI;
            if (cCharValue < bArr.length && bArr[cCharValue] != -1) {
                z = false;
            }
        }
        Preconditions.checkArgument(z, "Padding character %s was already in alphabet", ch);
        this.LIZLLL = ch;
    }

    @Override // com.google.common.io.BaseEncoding
    public int LIZ(byte[] bArr, CharSequence charSequence) throws BaseEncoding.DecodingException {
        C1GI1 c1gi1;
        Preconditions.checkNotNull(bArr);
        CharSequence charSequenceLJ = LJ(charSequence);
        C1GI1 c1gi12 = this.LIZJ;
        if (c1gi12.LJII[charSequenceLJ.length() % c1gi12.LJ]) {
            int i = 0;
            int i2 = 0;
            while (i < charSequenceLJ.length()) {
                long jLIZ = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    c1gi1 = this.LIZJ;
                    if (i3 >= c1gi1.LJ) {
                        break;
                    }
                    jLIZ <<= c1gi1.LIZLLL;
                    if (i + i3 < charSequenceLJ.length()) {
                        jLIZ |= this.LIZJ.LIZ(charSequenceLJ.charAt(i4 + i));
                        i4++;
                    }
                    i3++;
                }
                int i5 = c1gi1.LJFF;
                int i6 = (i5 * 8) - (i4 * c1gi1.LIZLLL);
                int i7 = (i5 - 1) * 8;
                while (i7 >= i6) {
                    bArr[i2] = (byte) ((jLIZ >>> i7) & 255);
                    i7 -= 8;
                    i2++;
                }
                i += this.LIZJ.LJ;
            }
            return i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid input length ");
        sb.append(charSequenceLJ.length());
        throw new BaseEncoding.DecodingException(StringBuilderCache.release(sb));
    }

    public C1GI0(String str, String str2, Character ch) {
        this(new C1GI1(str, str2.toCharArray()), ch);
    }

    @Override // com.google.common.io.BaseEncoding
    public void LIZIZ(byte[] bArr, Appendable appendable, int i) {
        Preconditions.checkNotNull(appendable);
        Preconditions.checkPositionIndexes(0, i, bArr.length);
        int i2 = 0;
        while (i2 < i) {
            LJFF(bArr, appendable, i2, Math.min(this.LIZJ.LJFF, i - i2));
            i2 += this.LIZJ.LJFF;
        }
    }

    public final void LJFF(byte[] bArr, Appendable appendable, int i, int i2) {
        boolean z;
        Preconditions.checkNotNull(appendable);
        Preconditions.checkPositionIndexes(i, i + i2, bArr.length);
        int i3 = 0;
        if (i2 <= this.LIZJ.LJFF) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | (bArr[i + i4] & 255)) << 8;
        }
        int i5 = ((i2 + 1) * 8) - this.LIZJ.LIZLLL;
        while (i3 < i2 * 8) {
            C1GI1 c1gi1 = this.LIZJ;
            ((StringBuilder) appendable).append(c1gi1.LIZIZ[((int) (j >>> (i5 - i3))) & c1gi1.LIZJ]);
            i3 += this.LIZJ.LIZLLL;
        }
        if (this.LIZLLL != null) {
            while (i3 < this.LIZJ.LJFF * 8) {
                ((StringBuilder) appendable).append(this.LIZLLL.charValue());
                i3 += this.LIZJ.LIZLLL;
            }
        }
    }
}
