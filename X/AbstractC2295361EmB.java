package X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* renamed from: X.1EmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2295361EmB {
    public final ByteBuffer a;
    public int b;
    public final int c;
    public int d;

    public abstract int LIZ(int i);

    public final int count() {
        return this.b;
    }

    public final int hashCode() {
        this.a.rewind();
        return this.a.hashCode();
    }

    public final byte[] LIZLLL(int i) {
        int i2 = this.d + this.a.getInt(i);
        int i3 = this.a.getInt(i2);
        byte[] bArr = new byte[i3];
        this.a.position(i2 + 4);
        this.a.get(bArr, 0, i3);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2295361EmB abstractC2295361EmB = (AbstractC2295361EmB) obj;
        if (this.b == abstractC2295361EmB.b && Objects.equals(this.a, abstractC2295361EmB.a)) {
            return true;
        }
        return false;
    }

    public AbstractC2295361EmB(ByteBuffer byteBuffer, int i, int i2) {
        this.a = byteBuffer;
        this.b = i;
        this.c = i2;
        if (byteBuffer != null) {
            byteBuffer.order(ByteOrder.nativeOrder());
            if (this.b == -1) {
                byteBuffer.position(2);
                this.b = byteBuffer.getShort(byteBuffer.position());
            }
            this.d = LIZ(this.b);
        }
    }
}
