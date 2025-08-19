package X;

import java.util.zip.CRC32;

/* renamed from: X.0jE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276950jE2 {
    public final CRC32 LIZ = new CRC32();
    public final InterfaceC1276910jDy LIZIZ;

    public final C1276970jE4 LIZJ() {
        return new C1276970jE4(this.LIZIZ, this.LIZ);
    }

    public final void LIZ() {
        this.LIZIZ.LIZIZ(8, new byte[]{83, 110, 105, 112, 101, 114, (byte) 0, (byte) 1});
    }

    public final void LIZIZ() {
        long value = this.LIZ.getValue();
        this.LIZIZ.LIZIZ(10, new byte[]{114, 101, 112, 105, 110, 83, (byte) ((value >>> 24) & 255), (byte) ((value >>> 16) & 255), (byte) ((value >>> 8) & 255), (byte) (value & 255)});
    }

    public C1276950jE2(InterfaceC1276910jDy interfaceC1276910jDy) {
        this.LIZIZ = interfaceC1276910jDy;
    }
}
