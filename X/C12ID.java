package X;

import com.bytedance.hume.readapk.SignatureNotFoundException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.12ID, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ID {
    public static C12IC<ByteBuffer, Long> LIZ(FileChannel fileChannel) throws IOException, SignatureNotFoundException {
        long size = fileChannel.size();
        if (size >= 22) {
            long j = size - 22;
            long jMin = Math.min(j, EnvExperiment.INTERVAL_MASK);
            int i = 0;
            while (true) {
                long j2 = i;
                if (j2 <= jMin) {
                    long j3 = j - j2;
                    int i2 = 4;
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                    fileChannel.position(j3);
                    fileChannel.read(byteBufferAllocate);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    byteBufferAllocate.order(byteOrder);
                    if (byteBufferAllocate.getInt(0) == 101010256) {
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                        fileChannel.position(j3 + 20);
                        fileChannel.read(byteBufferAllocate2);
                        byteBufferAllocate2.order(byteOrder);
                        short s = byteBufferAllocate2.getShort(0);
                        if (s == i) {
                            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
                            byteBufferAllocate3.order(byteOrder);
                            fileChannel.position((fileChannel.size() - s) - 6);
                            fileChannel.read(byteBufferAllocate3);
                            long j4 = byteBufferAllocate3.getInt(0);
                            if (j4 < 0) {
                                fileChannel.read(byteBufferAllocate3);
                                byte[] bArr = new byte[8];
                                do {
                                    bArr[i2] = byteBufferAllocate3.get((8 - i2) - 1);
                                    i2++;
                                } while (i2 < 8);
                                j4 = ByteBuffer.wrap(bArr).getLong();
                            }
                            if (j4 >= 32) {
                                fileChannel.position(j4 - 24);
                                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(24);
                                fileChannel.read(byteBufferAllocate4);
                                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                byteBufferAllocate4.order(byteOrder2);
                                if (byteBufferAllocate4.getLong(8) == 2334950737559900225L && byteBufferAllocate4.getLong(16) == 3617552046287187010L) {
                                    long j5 = byteBufferAllocate4.getLong(0);
                                    if (j5 >= byteBufferAllocate4.capacity() && j5 <= 2147483639) {
                                        int i3 = (int) (8 + j5);
                                        long j6 = j4 - i3;
                                        if (j6 >= 0) {
                                            fileChannel.position(j6);
                                            ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(i3);
                                            fileChannel.read(byteBufferAllocate5);
                                            byteBufferAllocate5.order(byteOrder2);
                                            long j7 = byteBufferAllocate5.getLong(0);
                                            if (j7 == j5) {
                                                return new C12IC<>(byteBufferAllocate5, Long.valueOf(j6));
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("APK Signing Block sizes in header and footer do not match: ");
                                            sb.append(j7);
                                            sb.append(" vs ");
                                            sb.append(j5);
                                            throw new SignatureNotFoundException(StringBuilderCache.release(sb));
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("APK Signing Block offset out of range: ");
                                        sb2.append(j6);
                                        throw new SignatureNotFoundException(StringBuilderCache.release(sb2));
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("APK Signing Block size out of range: ");
                                    sb3.append(j5);
                                    throw new SignatureNotFoundException(StringBuilderCache.release(sb3));
                                }
                                throw new SignatureNotFoundException("No APK Signing Block before ZIP Central Directory");
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                            sb4.append(j4);
                            throw new SignatureNotFoundException(StringBuilderCache.release(sb4));
                        }
                    }
                    i++;
                } else {
                    throw new IOException("ZIP End of Central Directory (EOCD) record not found");
                }
            }
        } else {
            throw new IOException("APK too small for ZIP End of Central Directory (EOCD) record");
        }
    }

    public static Map<Integer, ByteBuffer> LIZIZ(ByteBuffer byteBuffer) throws SignatureNotFoundException {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int iCapacity = byteBuffer.capacity() - 24;
            if (iCapacity >= 8) {
                int iCapacity2 = byteBuffer.capacity();
                if (iCapacity <= byteBuffer.capacity()) {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    int i = 0;
                    try {
                        byteBuffer.position(0);
                        byteBuffer.limit(iCapacity);
                        byteBuffer.position(8);
                        ByteBuffer byteBufferSlice = byteBuffer.slice();
                        byteBufferSlice.order(byteBuffer.order());
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        while (byteBufferSlice.hasRemaining()) {
                            i++;
                            if (byteBufferSlice.remaining() >= 8) {
                                long j = byteBufferSlice.getLong();
                                if (j >= 4 && j <= 2147483647L) {
                                    int i2 = (int) j;
                                    int iPosition2 = byteBufferSlice.position() + i2;
                                    if (i2 <= byteBufferSlice.remaining()) {
                                        Integer numValueOf = Integer.valueOf(byteBufferSlice.getInt());
                                        int i3 = i2 - 4;
                                        if (i3 >= 0) {
                                            int iLimit2 = byteBufferSlice.limit();
                                            int iPosition3 = byteBufferSlice.position();
                                            int i4 = i3 + iPosition3;
                                            if (i4 >= iPosition3 && i4 <= iLimit2) {
                                                byteBufferSlice.limit(i4);
                                                try {
                                                    ByteBuffer byteBufferSlice2 = byteBufferSlice.slice();
                                                    byteBufferSlice2.order(byteBufferSlice.order());
                                                    byteBufferSlice.position(i4);
                                                    byteBufferSlice.limit(iLimit2);
                                                    linkedHashMap.put(numValueOf, byteBufferSlice2);
                                                    byteBufferSlice.position(iPosition2);
                                                } catch (Throwable th) {
                                                    byteBufferSlice.limit(iLimit2);
                                                    throw th;
                                                }
                                            } else {
                                                throw new BufferUnderflowException();
                                            }
                                        } else {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("size: ");
                                            sb.append(i3);
                                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                        }
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("APK Signing Block entry #");
                                        sb2.append(i);
                                        sb2.append(" size out of range: ");
                                        sb2.append(i2);
                                        sb2.append(", available: ");
                                        sb2.append(byteBufferSlice.remaining());
                                        throw new SignatureNotFoundException(StringBuilderCache.release(sb2));
                                    }
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("APK Signing Block entry #");
                                    sb3.append(i);
                                    sb3.append(" size out of range: ");
                                    sb3.append(j);
                                    throw new SignatureNotFoundException(StringBuilderCache.release(sb3));
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Insufficient data to read size of APK Signing Block entry #");
                                sb4.append(i);
                                throw new SignatureNotFoundException(StringBuilderCache.release(sb4));
                            }
                        }
                        return linkedHashMap;
                    } catch (Throwable th2) {
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        throw th2;
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("end > capacity: ");
                sb5.append(iCapacity);
                sb5.append(" > ");
                sb5.append(iCapacity2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb5));
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("end < start: ");
            sb6.append(iCapacity);
            sb6.append(" < ");
            sb6.append(8);
            throw new IllegalArgumentException(StringBuilderCache.release(sb6));
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }
}
