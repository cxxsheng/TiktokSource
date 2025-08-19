package X;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;

/* renamed from: X.19uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21730719uQ {
    public static String LIZ(int i, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        int iPosition = byteBuffer.position() + i;
        byteBufferDuplicate.limit(iPosition);
        byteBuffer.position(iPosition);
        byte[] bArr = new byte[byteBufferDuplicate.remaining()];
        byteBufferDuplicate.duplicate().get(bArr);
        return new String(bArr, StandardCharsets.ISO_8859_1);
    }

    public static ByteBuffer LIZIZ(ReadableByteChannel readableByteChannel, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.position();
        while (((C21714519ro) readableByteChannel).a.read(byteBufferAllocate) != -1 && byteBufferAllocate.hasRemaining()) {
        }
        byteBufferAllocate.position();
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
