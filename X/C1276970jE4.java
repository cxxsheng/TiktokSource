package X;

import java.util.zip.CRC32;

/* renamed from: X.0jE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276970jE4 {
    public final InterfaceC1276910jDy LIZ;
    public final CRC32 LIZIZ;

    public C1276970jE4(InterfaceC1276910jDy interfaceC1276910jDy, CRC32 crc32) {
        this.LIZ = interfaceC1276910jDy;
        this.LIZIZ = crc32;
    }

    public final void LIZIZ(byte[] bArr, int i) {
        this.LIZ.LIZIZ(i, bArr);
        this.LIZIZ.update(bArr, 0, i);
    }

    public final void LIZ(int i, int i2) {
        byte[] bArr = {(byte) (i & 255), (byte) 0, (byte) ((i2 >>> 24) & 255), (byte) ((i2 >>> 16) & 255), (byte) ((i2 >>> 8) & 255), (byte) (i2 & 255)};
        this.LIZ.LIZIZ(6, bArr);
        this.LIZIZ.update(bArr);
    }
}
