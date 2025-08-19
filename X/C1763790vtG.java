package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: X.0vtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1763790vtG {
    public final byte[] LIZ;
    public int LIZIZ;

    public final String LJFF() {
        int iLIZJ = LIZJ();
        return LIZLLL(iLIZJ, iLIZJ);
    }

    public final boolean LIZ() {
        if (this.LIZIZ + 4 > this.LIZ.length) {
            C1765120vvP.LIZJ("TEParcel", "out of border");
            return false;
        }
        if (LIZJ() == 0) {
            return false;
        }
        return true;
    }

    public final float LIZIZ() {
        if (this.LIZIZ + 4 > this.LIZ.length) {
            C1765120vvP.LIZJ("TEParcel", "out of border");
            return -1.0f;
        }
        return Float.intBitsToFloat(LIZJ());
    }

    public final Long LJ() {
        int i = this.LIZIZ;
        int i2 = i + 8;
        byte[] bArr = this.LIZ;
        if (i2 > bArr.length) {
            C1765120vvP.LIZJ("TEParcel", "out of border");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        this.LIZIZ += 8;
        return Long.valueOf(byteBufferWrap.getLong());
    }

    public final int LIZJ() {
        int i = this.LIZIZ;
        int i2 = i + 4;
        byte[] bArr = this.LIZ;
        if (i2 > bArr.length) {
            C1765120vvP.LIZJ("TEParcel", "out of border");
            return -1;
        }
        int i3 = (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & Byte.MAX_VALUE) << 24);
        if ((bArr[i + 3] >> 7) != 0) {
            i3 -= Integer.MIN_VALUE;
        }
        this.LIZIZ = i + 4;
        return i3;
    }

    public C1763790vtG(byte[] bArr) {
        this.LIZ = bArr;
    }

    public final String LJI(int i) {
        return LIZLLL(LIZJ(), i);
    }

    public final String LIZLLL(int i, int i2) {
        int i3 = this.LIZIZ;
        int i4 = i3 + i2;
        byte[] bArr = this.LIZ;
        if (i4 > bArr.length) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readString out of bound(data size=");
            sb.append(this.LIZ.length);
            sb.append(", start=");
            sb.append(this.LIZIZ);
            sb.append(", len=");
            sb.append(i2);
            sb.append(")");
            C1765120vvP.LIZJ("TEParcel", StringBuilderCache.release(sb));
            return null;
        }
        String str = new String(bArr, i3, i, Charset.forName("UTF-8"));
        this.LIZIZ += i2;
        return str;
    }
}
