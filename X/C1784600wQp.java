package X;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* renamed from: X.0wQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784600wQp {
    public final int LIZ;
    public final ByteBuffer LIZIZ;
    public final MediaCodec.BufferInfo LIZJ;

    public C1784600wQp(int i, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        this.LIZ = -1;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZ = i;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
        this.LIZIZ = byteBufferAllocate;
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        this.LIZJ = bufferInfo2;
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
    }
}
