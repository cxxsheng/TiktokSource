package X;

import java.nio.ByteBuffer;

/* renamed from: X.0Hul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460400Hul implements InterfaceC2363041HVj {
    public final ByteBuffer LIZ;

    @Override // X.InterfaceC2363041HVj
    public final long size() {
        return this.LIZ.capacity();
    }

    public C460400Hul(ByteBuffer byteBuffer) {
        this.LIZ = byteBuffer.slice();
    }

    @Override // X.InterfaceC2363041HVj
    public final void LIZ(InterfaceC460390Huk interfaceC460390Huk, long j, int i) {
        ByteBuffer byteBufferSlice;
        synchronized (this.LIZ) {
            this.LIZ.position(0);
            int i2 = (int) j;
            this.LIZ.limit(i + i2);
            this.LIZ.position(i2);
            byteBufferSlice = this.LIZ.slice();
        }
        interfaceC460390Huk.LIZ(byteBufferSlice);
    }
}
