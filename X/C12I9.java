package X;

import Y.AComparatorS89S0000000_39;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.12I9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12I9 implements Closeable {
    public final FileChannel a;
    public final File b;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileChannel fileChannel = this.a;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    public C12I9(File file) {
        this.a = new RandomAccessFile(file, "r").getChannel();
        this.b = file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C12IB LIZIZ(FileChannel fileChannel) throws IOException {
        C12IB c12ibLIZJ;
        if (fileChannel.size() >= 22 && ((c12ibLIZJ = LIZJ(fileChannel, 0)) != null || (c12ibLIZJ = LIZJ(fileChannel, 65535)) != null)) {
            ByteBuffer byteBuffer = (ByteBuffer) c12ibLIZJ.LIZ;
            long j = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
            if (j >= 32) {
                fileChannel.position(j - 24);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                fileChannel.read(byteBufferAllocate);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferAllocate.order(byteOrder);
                if (byteBufferAllocate.getLong(8) == 2334950737559900225L && byteBufferAllocate.getLong(16) == 3617552046287187010L) {
                    long j2 = byteBufferAllocate.getLong(0);
                    if (j2 >= byteBufferAllocate.capacity() && j2 <= 2147483639) {
                        int i = (int) (8 + j2);
                        long j3 = j - i;
                        if (j3 >= 0) {
                            fileChannel.position(j3);
                            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
                            fileChannel.read(byteBufferAllocate2);
                            byteBufferAllocate2.order(byteOrder);
                            long j4 = byteBufferAllocate2.getLong(0);
                            if (j4 == j2) {
                                return new C12IB(Long.valueOf(j3), Integer.valueOf(i));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("APK Signing Block sizes in header and footer do not match: ");
                            sb.append(j4);
                            sb.append(" vs ");
                            sb.append(j2);
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("APK Signing Block offset out of range: ");
                        sb2.append(j3);
                        throw new IOException(StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("APK Signing Block size out of range: ");
                    sb3.append(j2);
                    throw new IOException(StringBuilderCache.release(sb3));
                }
                throw new IOException("Failed to find signature block, oo APK Signing Block before ZIP Central Directory");
            }
            throw new IOException("Failed to find signature block, apk is too small");
        }
        throw new IOException("Failed to find central directory start offset, the end of central directory is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x017b A[LOOP:2: B:64:0x0179->B:65:0x017b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] LIZ(java.io.File r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12I9.LIZ(java.io.File):byte[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final byte[] LIZLLL(C12IB<Long, Integer> c12ib) throws IOException {
        int iIntValue = c12ib.LIZIZ.intValue();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iIntValue);
        this.a.position(c12ib.LIZ.longValue());
        this.a.read(byteBufferAllocate);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int iCapacity = byteBufferAllocate.capacity() - 24;
        if (iCapacity >= 8) {
            int iCapacity2 = byteBufferAllocate.capacity();
            if (iCapacity <= byteBufferAllocate.capacity()) {
                int iLimit = byteBufferAllocate.limit();
                int iPosition = byteBufferAllocate.position();
                int iIntValue2 = 0;
                try {
                    byteBufferAllocate.position(0);
                    byteBufferAllocate.limit(iCapacity);
                    byteBufferAllocate.position(8);
                    ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
                    byteBufferSlice.order(byteBufferAllocate.order());
                    byteBufferAllocate.position(0);
                    byteBufferAllocate.limit(iLimit);
                    byteBufferAllocate.position(iPosition);
                    ArrayList arrayList = new ArrayList();
                    int i = 8;
                    int i2 = 0;
                    while (byteBufferSlice.hasRemaining()) {
                        i2++;
                        if (byteBufferSlice.remaining() >= 8) {
                            long j = byteBufferSlice.getLong();
                            if (j >= 4 && j <= 2147483647L) {
                                int i3 = (int) j;
                                int iPosition2 = byteBufferSlice.position() + i3;
                                if (i3 <= byteBufferSlice.remaining()) {
                                    int i4 = i3 + 8;
                                    int i5 = byteBufferSlice.getInt();
                                    if (i5 == 1896449818) {
                                        arrayList.add(new C12IB(2, new C12IB(Integer.valueOf(i), Integer.valueOf(i4))));
                                    }
                                    if (i5 == -262969152) {
                                        arrayList.add(new C12IB(3, new C12IB(Integer.valueOf(i), Integer.valueOf(i4))));
                                    }
                                    byteBufferSlice.position(iPosition2);
                                    i += i4;
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("APK Signing Block entry #");
                                    sb.append(i2);
                                    sb.append(" size out of range: ");
                                    sb.append(i3);
                                    sb.append(", available: ");
                                    sb.append(byteBufferSlice.remaining());
                                    throw new IOException(StringBuilderCache.release(sb));
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("APK Signing Block entry #");
                                sb2.append(i2);
                                sb2.append(" size out of range: ");
                                sb2.append(j);
                                throw new IOException(StringBuilderCache.release(sb2));
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Insufficient data to read size of APK Signing Block entry #");
                            sb3.append(i2);
                            throw new IOException(StringBuilderCache.release(sb3));
                        }
                    }
                    if (arrayList.size() != 0) {
                        Collections.sort(arrayList, new AComparatorS89S0000000_39(3));
                        byteBufferAllocate.rewind();
                        byte[] bArrArray = byteBufferAllocate.array();
                        byte[] bArr = new byte[iIntValue];
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C12IB c12ib2 = (C12IB) ((C12IB) it.next()).LIZIZ;
                            Integer num = (Integer) c12ib2.LIZ;
                            Integer num2 = (Integer) c12ib2.LIZIZ;
                            System.arraycopy(bArrArray, num.intValue(), bArr, iIntValue2, num2.intValue());
                            iIntValue2 += num2.intValue();
                        }
                        return bArr;
                    }
                    throw new IOException("No APK Signature Scheme block in APK Signing Block");
                } catch (Throwable th) {
                    byteBufferAllocate.position(0);
                    byteBufferAllocate.limit(iLimit);
                    byteBufferAllocate.position(iPosition);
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

    public static C12IB LIZJ(FileChannel fileChannel, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long size = fileChannel.size();
            if (size < 22) {
                return null;
            }
            int iMin = ((int) Math.min(i, size - 22)) + 22;
            long j = size - iMin;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iMin);
            fileChannel.position(j);
            fileChannel.read(byteBufferAllocate);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            int iCapacity = byteBufferAllocate.capacity();
            if (iCapacity >= 22) {
                int i2 = iCapacity - 22;
                int iMin2 = Math.min(i2, 65535);
                int i3 = 0;
                while (true) {
                    if (i3 > iMin2) {
                        break;
                    }
                    int i4 = i2 - i3;
                    if (byteBufferAllocate.getInt(i4) == 101010256 && (byteBufferAllocate.getShort(i4 + 20) & 65535) == i3) {
                        if (i4 != -1) {
                            byteBufferAllocate.position(i4);
                            ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
                            byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                            return new C12IB(byteBufferSlice, Long.valueOf(j + i4));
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
