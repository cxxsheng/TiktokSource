package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.0jYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1289870jYs {
    public static void LIZ(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
        } else {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static Pair<ByteBuffer, Long> LIZIZ(RandomAccessFile randomAccessFile, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long length = randomAccessFile.length();
            if (length < 22) {
                return null;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, length - 22)) + 22);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            long jCapacity = length - byteBufferAllocate.capacity();
            randomAccessFile.seek(jCapacity);
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            LIZ(byteBufferAllocate);
            int iCapacity = byteBufferAllocate.capacity();
            if (iCapacity >= 22) {
                int i2 = iCapacity - 22;
                int iMin = Math.min(i2, 65535);
                int i3 = 0;
                while (true) {
                    if (i3 > iMin) {
                        break;
                    }
                    int i4 = i2 - i3;
                    if (byteBufferAllocate.getInt(i4) == 101010256 && (byteBufferAllocate.getShort(i4 + 20) & 65535) == i3) {
                        if (i4 != -1) {
                            byteBufferAllocate.position(i4);
                            ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + i4));
                        }
                    } else {
                        i3++;
                    }
                }
            }
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxCommentSize: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
