package X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.1A2F, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A2F {
    public final ByteBuffer LIZ;

    public final long LIZ() {
        return this.LIZ.getInt() & 4294967295L;
    }

    public C1A2F(ByteBuffer byteBuffer) {
        this.LIZ = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public final void LIZIZ(int i) {
        ByteBuffer byteBuffer = this.LIZ;
        byteBuffer.position(byteBuffer.position() + i);
    }
}
