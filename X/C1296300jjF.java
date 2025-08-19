package X;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0jjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296300jjF {
    public static ByteBuffer LIZIZ = ByteBuffer.wrap(new byte[64]);
    public ByteBuffer LIZ;

    public final int LIZIZ() {
        return this.LIZ.getInt();
    }

    public final String LIZJ() {
        byte[] bArr = new byte[this.LIZ.getShort()];
        this.LIZ.get(bArr);
        return new String(bArr, Charsets.UTF_8);
    }

    public void LIZLLL(boolean z) {
        LIZ(1);
        this.LIZ.put(z ? (byte) 1 : (byte) 0);
    }

    public void LJ(byte b) {
        LIZ(1);
        this.LIZ.put(b);
    }

    public void LJI(int i) {
        LIZ(4);
        this.LIZ.putInt(i);
    }

    public void LJIIIIZZ(long j) {
        LIZ(8);
        this.LIZ.putLong(j);
    }

    public void LJIIIZ(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        LJFF(bytes);
    }

    public void LJFF(byte[] bArr) {
        LIZ(bArr.length + 2);
        this.LIZ.putShort((short) bArr.length);
        this.LIZ.put(bArr);
    }

    public void LJII(int[] iArr) {
        LIZ((iArr.length * 4) + 2);
        this.LIZ.putShort((short) iArr.length);
        for (int i : iArr) {
            this.LIZ.putInt(i);
        }
    }

    public void LJIIJ(String[] strArr) {
        LIZ(2);
        this.LIZ.putShort((short) strArr.length);
        for (String str : strArr) {
            LJIIIZ(str);
        }
    }

    public final void LIZ(int i) {
        int iCapacity;
        if (this.LIZ.remaining() < i) {
            if (this.LIZ.capacity() > 1000) {
                iCapacity = (int) (this.LIZ.capacity() * 1.2d);
            } else {
                iCapacity = this.LIZ.capacity() * 2;
            }
            LIZIZ = ByteBuffer.allocate(Math.max(this.LIZ.position() + i, iCapacity));
            this.LIZ.flip();
            LIZIZ.put(this.LIZ);
            ByteBuffer BUFFER = LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(BUFFER, "BUFFER");
            this.LIZ = BUFFER;
        }
    }

    public C1296300jjF(ByteBuffer byteBuffer, boolean z) {
        this.LIZ = byteBuffer;
        if (z) {
            byteBuffer.clear();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1296300jjF(ByteBuffer BUFFER, int i) {
        boolean z;
        if ((i & 1) != 0) {
            BUFFER = LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(BUFFER, "BUFFER");
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(BUFFER, z);
    }
}
