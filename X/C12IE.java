package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.12IE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IE {
    public static String LIZ = "";

    public static ByteBuffer LIZIZ(File file) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        Pair<ByteBuffer, Long> pairLIZIZ = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                boolean z = false;
                if (randomAccessFile2.length() >= 22 && (pairLIZIZ = C1289860jYr.LIZIZ(randomAccessFile2, 0)) == null) {
                    pairLIZIZ = C1289860jYr.LIZIZ(randomAccessFile2, 65535);
                }
                if (pairLIZIZ != null) {
                    ByteBuffer byteBuffer = (ByteBuffer) pairLIZIZ.first;
                    long jLongValue = ((Long) pairLIZIZ.second).longValue();
                    long j = jLongValue - 20;
                    if (j >= 0) {
                        randomAccessFile2.seek(j);
                        if (randomAccessFile2.readInt() == 1347094023) {
                            z = true;
                        }
                    }
                    if (!z) {
                        ByteBuffer byteBuffer2 = (ByteBuffer) LIZ(randomAccessFile2, LIZJ(jLongValue, byteBuffer)).first;
                        randomAccessFile2.close();
                        return byteBuffer2;
                    }
                    throw new Exception("ZIP64 APK not supported");
                }
                throw new Exception("Not an APK file: ZIP End of Central Directory record not found");
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean LIZLLL(ByteBuffer byteBuffer) throws Exception {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int iCapacity = byteBuffer.capacity() - 24;
            if (iCapacity >= 8) {
                int iCapacity2 = byteBuffer.capacity();
                if (iCapacity <= byteBuffer.capacity()) {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    try {
                        byteBuffer.position(0);
                        byteBuffer.limit(iCapacity);
                        byteBuffer.position(8);
                        ByteBuffer byteBufferSlice = byteBuffer.slice();
                        byteBufferSlice.order(byteBuffer.order());
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        int i = 0;
                        while (byteBufferSlice.hasRemaining()) {
                            i++;
                            if (byteBufferSlice.remaining() >= 8) {
                                long j = byteBufferSlice.getLong();
                                if (j >= 4 && j <= 2147483647L) {
                                    int i2 = (int) j;
                                    int iPosition2 = byteBufferSlice.position() + i2;
                                    if (i2 <= byteBufferSlice.remaining()) {
                                        int i3 = byteBufferSlice.getInt();
                                        if (i3 == -262969152) {
                                            LIZ = "V3";
                                            return true;
                                        }
                                        if (i3 == 1896449818) {
                                            LIZ = "V2";
                                            return true;
                                        }
                                        byteBufferSlice.position(iPosition2);
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("APK Signing Block entry #");
                                        sb.append(i);
                                        sb.append(" size out of range: ");
                                        sb.append(i2);
                                        sb.append(", available: ");
                                        sb.append(byteBufferSlice.remaining());
                                        throw new Exception(StringBuilderCache.release(sb));
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("APK Signing Block entry #");
                                    sb2.append(i);
                                    sb2.append(" size out of range: ");
                                    sb2.append(j);
                                    throw new Exception(StringBuilderCache.release(sb2));
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Insufficient data to read size of APK Signing Block entry #");
                                sb3.append(i);
                                throw new Exception(StringBuilderCache.release(sb3));
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        throw th;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("end > capacity: ");
                sb4.append(iCapacity);
                sb4.append(" > ");
                sb4.append(iCapacity2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("end < start: ");
            sb5.append(iCapacity);
            sb5.append(" < ");
            sb5.append(8);
            throw new IllegalArgumentException(StringBuilderCache.release(sb5));
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    public static long LIZJ(long j, ByteBuffer byteBuffer) throws Exception {
        C1289860jYr.LIZ(byteBuffer);
        long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
        if (j2 <= j) {
            C1289860jYr.LIZ(byteBuffer);
            if ((4294967295L & byteBuffer.getInt(byteBuffer.position() + 12)) + j2 == j) {
                return j2;
            }
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZIP Central Directory offset out of range: ");
        sb.append(j2);
        sb.append(". ZIP End of Central Directory offset: ");
        sb.append(j);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public static Pair<ByteBuffer, Long> LIZ(RandomAccessFile randomAccessFile, long j) throws Exception {
        if (j >= 32) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j - byteBufferAllocate.capacity());
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) == 2334950737559900225L && byteBufferAllocate.getLong(16) == 3617552046287187010L) {
                long j2 = byteBufferAllocate.getLong(0);
                if (j2 >= byteBufferAllocate.capacity() && j2 <= 2147483639) {
                    int i = (int) (8 + j2);
                    long j3 = j - i;
                    if (j3 >= 0) {
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
                        byteBufferAllocate2.order(byteOrder);
                        randomAccessFile.seek(j3);
                        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                        long j4 = byteBufferAllocate2.getLong(0);
                        if (j4 == j2) {
                            return Pair.create(byteBufferAllocate2, Long.valueOf(j3));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("APK Signing Block sizes in header and footer do not match: ");
                        sb.append(j4);
                        sb.append(" vs ");
                        sb.append(j2);
                        throw new Exception(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("APK Signing Block offset out of range: ");
                    sb2.append(j3);
                    throw new Exception(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("APK Signing Block size out of range: ");
                sb3.append(j2);
                throw new Exception(StringBuilderCache.release(sb3));
            }
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
        sb4.append(j);
        throw new Exception(StringBuilderCache.release(sb4));
    }
}
