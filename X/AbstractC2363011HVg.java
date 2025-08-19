package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.util.ArrayList;

/* renamed from: X.1HVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2363011HVg {
    public static final byte[] LIZ = new byte[8];

    public static int[] LIZ(long j) {
        ArrayList arrayList = new ArrayList();
        do {
            j = (((j + 4096) - 1) / 4096) * 32;
            arrayList.add(Long.valueOf((((j + 4096) - 1) / 4096) * 4096));
        } while (j > 4096);
        int[] iArr = new int[arrayList.size() + 1];
        int i = 0;
        iArr[0] = 0;
        while (i < arrayList.size()) {
            int i2 = i + 1;
            int i3 = iArr[i];
            long jLongValue = ((Long) arrayList.get((arrayList.size() - i) - 1)).longValue();
            int i4 = (int) jLongValue;
            if (i4 == jLongValue) {
                iArr[i2] = i3 + i4;
                i = i2;
            } else {
                throw new ArithmeticException("integer overflow");
            }
        }
        return iArr;
    }

    public static void LIZIZ(C1HDA c1hda, InterfaceC2363041HVj interfaceC2363041HVj, int i) {
        long size = interfaceC2363041HVj.size();
        long j = 0;
        while (size > 0) {
            int iMin = (int) Math.min(size, i);
            interfaceC2363041HVj.LIZ(c1hda, j, iMin);
            long j2 = iMin;
            j += j2;
            size -= j2;
        }
    }

    public static ByteBuffer LIZLLL(ByteBuffer byteBuffer, int i, int i2) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(0);
        byteBufferDuplicate.limit(i2);
        byteBufferDuplicate.position(i);
        return byteBufferDuplicate.slice();
    }

    public static C2363021HVh LIZJ(RandomAccessFile randomAccessFile, C2363031HVi c2363031HVi, C2363051HVk c2363051HVk) throws DigestException, IOException {
        int[] iArrLIZ = LIZ(randomAccessFile.length() - (c2363031HVi.LIZJ - c2363031HVi.LIZIZ));
        int i = iArrLIZ[iArrLIZ.length - 1];
        int i2 = i + 4096;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        ByteBuffer byteBufferLIZLLL = LIZLLL(byteBufferAllocate, 0, i);
        int i3 = i + 64;
        ByteBuffer byteBufferLIZLLL2 = LIZLLL(byteBufferAllocate, i, i3);
        ByteBuffer byteBufferLIZLLL3 = LIZLLL(byteBufferAllocate, i3, i2);
        byte[] bArr = new byte[32];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteOrder);
        long j = c2363031HVi.LIZIZ;
        if (j % 4096 == 0) {
            long j2 = c2363031HVi.LIZJ - j;
            if (j2 % 4096 == 0) {
                int[] iArrLIZ2 = LIZ(randomAccessFile.length() - j2);
                byte[] bArr2 = LIZ;
                if (byteBufferLIZLLL != null) {
                    C1HDA c1hda = new C1HDA(bArr2, LIZLLL(byteBufferLIZLLL, iArrLIZ2[iArrLIZ2.length - 2], iArrLIZ2[iArrLIZ2.length - 1]));
                    LIZIZ(c1hda, new C460380Huj(randomAccessFile.getFD(), 0L, c2363031HVi.LIZIZ), 1048576);
                    long j3 = c2363031HVi.LIZLLL + 16;
                    FileDescriptor fd = randomAccessFile.getFD();
                    long j4 = c2363031HVi.LIZJ;
                    LIZIZ(c1hda, new C460380Huj(fd, j4, j3 - j4), 1048576);
                    ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(byteOrder);
                    long j5 = c2363031HVi.LIZIZ;
                    int i4 = (int) j5;
                    if (i4 == j5) {
                        byteBufferOrder.putInt(i4);
                        byteBufferOrder.flip();
                        c1hda.LIZ(byteBufferOrder);
                        long j6 = j3 + 4;
                        LIZIZ(c1hda, new C460380Huj(randomAccessFile.getFD(), j6, randomAccessFile.length() - j6), 1048576);
                        int length = (int) (randomAccessFile.length() % 4096);
                        if (length != 0) {
                            c1hda.LIZ(ByteBuffer.allocate(4096 - length));
                        }
                        c1hda.LIZIZ();
                        int iPosition = c1hda.LIZIZ.position() % 4096;
                        if (iPosition != 0) {
                            c1hda.LIZIZ.put(ByteBuffer.allocate(4096 - iPosition));
                        }
                        for (int length2 = iArrLIZ2.length - 3; length2 >= 0; length2--) {
                            int i5 = length2 + 1;
                            ByteBuffer byteBufferLIZLLL4 = LIZLLL(byteBufferLIZLLL, iArrLIZ2[i5], iArrLIZ2[length2 + 2]);
                            ByteBuffer byteBufferLIZLLL5 = LIZLLL(byteBufferLIZLLL, iArrLIZ2[length2], iArrLIZ2[i5]);
                            C460400Hul c460400Hul = new C460400Hul(byteBufferLIZLLL4);
                            C1HDA c1hda2 = new C1HDA(bArr2, byteBufferLIZLLL5);
                            LIZIZ(c1hda2, c460400Hul, 4096);
                            c1hda2.LIZIZ();
                            int iPosition2 = c1hda2.LIZIZ.position() % 4096;
                            if (iPosition2 != 0) {
                                c1hda2.LIZIZ.put(ByteBuffer.allocate(4096 - iPosition2));
                            }
                        }
                        byte[] bArr3 = new byte[32];
                        C1HDA c1hda3 = new C1HDA(bArr2, ByteBuffer.wrap(bArr3));
                        c1hda3.LIZ(LIZLLL(byteBufferLIZLLL, 0, 4096));
                        c1hda3.LIZIZ();
                        byteBufferWrap.put(bArr3);
                        byteBufferWrap.flip();
                    } else {
                        throw new ArithmeticException("integer overflow");
                    }
                }
                if (byteBufferLIZLLL2 != null) {
                    byteBufferLIZLLL2.order(ByteOrder.LITTLE_ENDIAN);
                    long length3 = randomAccessFile.length();
                    byteBufferLIZLLL2.put("TrueBrew".getBytes());
                    byteBufferLIZLLL2.put((byte) 1);
                    byteBufferLIZLLL2.put((byte) 0);
                    byteBufferLIZLLL2.put((byte) 12);
                    byteBufferLIZLLL2.put((byte) 7);
                    byteBufferLIZLLL2.putShort((short) 1);
                    byteBufferLIZLLL2.putShort((short) 1);
                    byteBufferLIZLLL2.putInt(0);
                    byteBufferLIZLLL2.putInt(0);
                    byteBufferLIZLLL2.putLong(length3);
                    byteBufferLIZLLL2.put((byte) 2);
                    byteBufferLIZLLL2.put((byte) 0);
                    byteBufferLIZLLL2.put(bArr2);
                    byteBufferLIZLLL2.position(byteBufferLIZLLL2.position() + 22);
                    byteBufferLIZLLL2.flip();
                }
                if (byteBufferLIZLLL3 != null) {
                    byteBufferLIZLLL3.order(ByteOrder.LITTLE_ENDIAN);
                    long j7 = c2363031HVi.LIZIZ;
                    long j8 = c2363031HVi.LIZLLL;
                    byteBufferLIZLLL3.putInt(24);
                    byteBufferLIZLLL3.putShort((short) 1);
                    byteBufferLIZLLL3.position(byteBufferLIZLLL3.position() + 2);
                    byteBufferLIZLLL3.putLong(j7);
                    byteBufferLIZLLL3.putLong(j2);
                    byteBufferLIZLLL3.putInt(20);
                    byteBufferLIZLLL3.putShort((short) 2);
                    byteBufferLIZLLL3.position(byteBufferLIZLLL3.position() + 2);
                    byteBufferLIZLLL3.putLong(j8 + 16);
                    int i6 = (int) j7;
                    if (i6 == j7) {
                        byteBufferLIZLLL3.putInt(i6);
                        byteBufferLIZLLL3.position(byteBufferLIZLLL3.position() + 4);
                        byteBufferLIZLLL3.flip();
                    } else {
                        throw new ArithmeticException("integer overflow");
                    }
                }
                byteBufferAllocate.position(i3 + byteBufferLIZLLL3.limit());
                byteBufferAllocate.putInt(byteBufferLIZLLL3.limit() + 64 + 4);
                byteBufferAllocate.flip();
                return new C2363021HVh(bArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Size of APK Signing Block is not a multiple of 4096: ");
            sb.append(c2363031HVi.LIZJ - c2363031HVi.LIZIZ);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("APK Signing Block does not start at the page  boundary: ");
        sb2.append(c2363031HVi.LIZIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
