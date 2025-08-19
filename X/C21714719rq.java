package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashSet;

/* renamed from: X.19rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21714719rq {
    /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.io.File r13, boolean r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21714719rq.LIZ(java.io.File, boolean, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(File file, HashSet hashSet, C21719219sZ c21719219sZ) throws Throwable {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            long size = channel.size();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, size);
            byte[] bArr = new byte[4194304];
            long j = 4194304;
            long j2 = size / j;
            int i = (int) (size % j);
            for (int i2 = 0; i2 < j2; i2++) {
                map.get(bArr);
            }
            if (i > 0) {
                map.get(new byte[i]);
            }
            map.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.close();
            int iCapacity = map.capacity();
            if (iCapacity >= 22) {
                int i3 = iCapacity - 22;
                int iMin = Math.min(i3, 65535);
                int i4 = 0;
                while (true) {
                    if (i4 >= iMin) {
                        break;
                    }
                    int i5 = i3 - i4;
                    if (map.getInt(i5) == 101010256 && map.getShort(i5 + 20) == i4) {
                        if (i5 != -1) {
                            int i6 = map.getInt(i5 + 12);
                            int i7 = map.getInt(i5 + 16);
                            int i8 = i6 + i7;
                            while (i7 < i8) {
                                if (map.getInt(i7) == 33639248) {
                                    int i9 = map.getShort(i7 + 28);
                                    short s = map.getShort(i7 + 30);
                                    byte[] bArr2 = new byte[i9];
                                    for (int i10 = 0; i10 < i9; i10++) {
                                        bArr2[i10] = map.get(i7 + 46 + i10);
                                    }
                                    String str = new String(bArr2);
                                    int i11 = map.getInt(i7 + 20);
                                    int i12 = map.getInt(i7 + 24);
                                    if (hashSet.contains(str)) {
                                        if (i11 == i12) {
                                            int i13 = map.getInt(i7 + 42);
                                            if (map.getInt(i13) == 67324752) {
                                                int i14 = map.getInt(i13 + 18);
                                                int i15 = map.getInt(i13 + 22);
                                                if (i14 == i15) {
                                                    byte[] bArr3 = new byte[i15];
                                                    int i16 = i13 + 30 + map.getShort(i13 + 26) + map.getShort(i13 + 28);
                                                    for (int i17 = 0; i17 < i15; i17++) {
                                                        bArr3[i17] = map.get(i16 + i17);
                                                    }
                                                    C21714819rr c21714819rr = new C21714819rr(Integer.valueOf(i16), bArr3);
                                                    try {
                                                        C21718419sR.LIZLLL(str, bArr3, c21719219sZ);
                                                        for (int i18 = 0; i18 < ((byte[]) c21714819rr.LIZIZ).length; i18++) {
                                                            map.put(((Integer) c21714819rr.LIZ).intValue() + i18, ((byte[]) c21714819rr.LIZIZ)[i18]);
                                                        }
                                                    } catch (Throwable th) {
                                                        throw new RuntimeException(th);
                                                    }
                                                } else {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(str);
                                                    sb.append(" is compressed. compressSize:");
                                                    sb.append(i14);
                                                    sb.append(" size:");
                                                    sb.append(i15);
                                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                                }
                                            } else {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("Expected: 0x04034b50, got: ");
                                                sb2.append(map.getInt(i13));
                                                sb2.append(" FileName:");
                                                sb2.append(str);
                                                throw new RuntimeException(StringBuilderCache.release(sb2));
                                            }
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(str);
                                            sb3.append(" is compressed.");
                                            throw new Throwable(StringBuilderCache.release(sb3));
                                        }
                                    }
                                    i7 += i9 + 46 + s;
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Expected: 0x02014b50, got: ");
                                    sb4.append(map.getInt(i7));
                                    throw new RuntimeException(StringBuilderCache.release(sb4));
                                }
                            }
                            return;
                        }
                    } else {
                        i4++;
                    }
                }
            }
            throw new Throwable("endOfCentralPosition == -1");
        } catch (Throwable th2) {
            randomAccessFile.close();
            throw th2;
        }
    }
}
