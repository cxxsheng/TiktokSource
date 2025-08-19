package X;

import android.util.ArrayMap;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.signature.SignatureNotFoundException;
import com.xiaomi.clientreport.data.Config;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1HVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363061HVl {
    public static String LJ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown content digest algorthm: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return "SHA-256";
            }
            return "SHA-512";
        }
        return "SHA-256";
    }

    public static int LJFF(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown content digest algorthm: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return 32;
            }
            return 64;
        }
        return 32;
    }

    public static byte[] LJIIJJI(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i];
                byteBuffer.get(bArr);
                return bArr;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Underflow while reading length-prefixed value. Length: ");
            sb.append(i);
            sb.append(", available: ");
            sb.append(byteBuffer.remaining());
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new IOException("Negative length");
    }

    public static ByteBuffer LJI(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return LIZLLL(i, byteBuffer);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Length-prefixed field longer than remaining buffer. Field length: ");
                sb.append(i);
                sb.append(", remaining: ");
                sb.append(byteBuffer.remaining());
                throw new IOException(StringBuilderCache.release(sb));
            }
            throw new IllegalArgumentException("Negative length");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Remaining buffer too short to contain length of length-prefixed field. Remaining: ");
        sb2.append(byteBuffer.remaining());
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public static int LJII(int i) {
        if (i != 513) {
            if (i != 514) {
                if (i != 769) {
                    if (i == 1057 || i == 1059 || i == 1061) {
                        return 3;
                    }
                    switch (i) {
                        case 257:
                        case 259:
                            return 1;
                        case 258:
                        case 260:
                            return 2;
                        default:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unknown signature algorithm: 0x");
                            sb.append(Long.toHexString(i));
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                return 1;
            }
            return 2;
        }
        return 1;
    }

    public static String LJIIIIZZ(int i) {
        if (i != 513 && i != 514) {
            if (i != 769) {
                if (i != 1057) {
                    if (i != 1059) {
                        if (i != 1061) {
                            switch (i) {
                                case 257:
                                case 258:
                                case 259:
                                case 260:
                                    return "RSA";
                                default:
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Unknown signature algorithm: 0x");
                                    sb.append(Long.toHexString(i));
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                        }
                        return "DSA";
                    }
                    return "EC";
                }
                return "RSA";
            }
            return "DSA";
        }
        return "EC";
    }

    public static Pair<String, ? extends AlgorithmParameterSpec> LJIIIZ(int i) {
        if (i != 513) {
            if (i != 514) {
                if (i != 769) {
                    if (i != 1057) {
                        if (i != 1059) {
                            if (i != 1061) {
                                switch (i) {
                                    case 257:
                                        return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                                    case 258:
                                        return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                                    case 259:
                                        break;
                                    case 260:
                                        return Pair.create("SHA512withRSA", null);
                                    default:
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unknown signature algorithm: 0x");
                                        sb.append(Long.toHexString(i));
                                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                    return Pair.create("SHA256withRSA", null);
                }
                return Pair.create("SHA256withDSA", null);
            }
            return Pair.create("SHA512withECDSA", null);
        }
        return Pair.create("SHA256withECDSA", null);
    }

    public static void LJIIL(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) ((i >>> 24) & 255);
    }

    public static int LIZ(int i, int i2) {
        int iLJII = LJII(i);
        int iLJII2 = LJII(i2);
        if (iLJII != 1) {
            if (iLJII != 2) {
                if (iLJII == 3) {
                    if (iLJII2 != 1) {
                        if (iLJII2 == 2) {
                            return -1;
                        }
                        if (iLJII2 != 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unknown digestAlgorithm2: ");
                            sb.append(iLJII2);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } else {
                        return 1;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unknown digestAlgorithm1: ");
                    sb2.append(iLJII);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
            } else if (iLJII2 != 1) {
                if (iLJII2 != 2) {
                    if (iLJII2 != 3) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Unknown digestAlgorithm2: ");
                        sb3.append(iLJII2);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                    }
                    return 1;
                }
            } else {
                return 1;
            }
        } else if (iLJII2 != 1) {
            if (iLJII2 == 2 || iLJII2 == 3) {
                return -1;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Unknown digestAlgorithm2: ");
            sb4.append(iLJII2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb4));
        }
        return 0;
    }

    public static ByteBuffer LIZLLL(int i, ByteBuffer byteBuffer) {
        if (i >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i2 = i + iPosition;
            if (i2 >= iPosition && i2 <= iLimit) {
                byteBuffer.limit(i2);
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    byteBuffer.position(i2);
                    return byteBufferSlice;
                } finally {
                    byteBuffer.limit(iLimit);
                }
            }
            throw new BufferUnderflowException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static byte[][] LIZIZ(int[] iArr, InterfaceC2363041HVj[] interfaceC2363041HVjArr) throws DigestException {
        long j = 0;
        int i = 0;
        long size = 0;
        for (InterfaceC2363041HVj interfaceC2363041HVj : interfaceC2363041HVjArr) {
            size += ((interfaceC2363041HVj.size() + Config.DEFAULT_MAX_FILE_LENGTH) - 1) / Config.DEFAULT_MAX_FILE_LENGTH;
        }
        if (size < 2097151) {
            int i2 = (int) size;
            byte[][] bArr = new byte[iArr.length][];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                byte[] bArr2 = new byte[(LJFF(iArr[i3]) * i2) + 5];
                bArr2[0] = 90;
                LJIIL(i2, bArr2);
                bArr[i3] = bArr2;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            int length = iArr.length;
            final MessageDigest[] messageDigestArr = new MessageDigest[length];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                String strLJ = LJ(iArr[i4]);
                try {
                    messageDigestArr[i4] = MessageDigest.getInstance(strLJ);
                } catch (NoSuchAlgorithmException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJ);
                    sb.append(" digest not supported");
                    throw new RuntimeException(StringBuilderCache.release(sb), e);
                }
            }
            InterfaceC460390Huk interfaceC460390Huk = new InterfaceC460390Huk(messageDigestArr) { // from class: X.1HDB
                public final MessageDigest[] LIZ;

                {
                    this.LIZ = messageDigestArr;
                }

                @Override // X.InterfaceC460390Huk
                public final void LIZ(ByteBuffer byteBuffer) {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    for (MessageDigest messageDigest : this.LIZ) {
                        byteBufferSlice.position(0);
                        messageDigest.update(byteBufferSlice);
                    }
                }
            };
            int i5 = 0;
            for (InterfaceC2363041HVj interfaceC2363041HVj2 : interfaceC2363041HVjArr) {
                long size2 = interfaceC2363041HVj2.size();
                long j2 = 0;
                while (size2 > j) {
                    int iMin = (int) Math.min(size2, Config.DEFAULT_MAX_FILE_LENGTH);
                    LJIIL(iMin, bArr3);
                    for (int i6 = 0; i6 < length; i6++) {
                        messageDigestArr[i6].update(bArr3);
                    }
                    try {
                        interfaceC2363041HVj2.LIZ(interfaceC460390Huk, j2, iMin);
                        for (int i7 = 0; i7 < iArr.length; i7++) {
                            int i8 = iArr[i7];
                            byte[] bArr4 = bArr[i7];
                            int iLJFF = LJFF(i8);
                            MessageDigest messageDigest = messageDigestArr[i7];
                            int iDigest = messageDigest.digest(bArr4, (i5 * iLJFF) + 5, iLJFF);
                            if (iDigest != iLJFF) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Unexpected output size of ");
                                sb2.append(messageDigest.getAlgorithm());
                                sb2.append(" digest: ");
                                sb2.append(iDigest);
                                throw new RuntimeException(StringBuilderCache.release(sb2));
                            }
                        }
                        long j3 = iMin;
                        j2 += j3;
                        size2 -= j3;
                        i5++;
                        j = 0;
                    } catch (IOException e2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Failed to digest chunk #");
                        sb3.append(i5);
                        sb3.append(" of section #");
                        sb3.append(i);
                        throw new DigestException(StringBuilderCache.release(sb3), e2);
                    }
                }
                i++;
            }
            byte[][] bArr5 = new byte[iArr.length][];
            for (int i9 = 0; i9 < iArr.length; i9++) {
                int i10 = iArr[i9];
                byte[] bArr6 = bArr[i9];
                String strLJ2 = LJ(i10);
                try {
                    bArr5[i9] = MessageDigest.getInstance(strLJ2).digest(bArr6);
                } catch (NoSuchAlgorithmException e3) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLJ2);
                    sb4.append(" digest not supported");
                    throw new RuntimeException(StringBuilderCache.release(sb4), e3);
                }
            }
            return bArr5;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Too many chunks: ");
        sb5.append(size);
        throw new DigestException(StringBuilderCache.release(sb5));
    }

    public static C2363031HVi LIZJ(RandomAccessFile randomAccessFile, int i) throws SignatureNotFoundException, IOException {
        Pair<ByteBuffer, Long> pairLIZIZ;
        int i2 = 0;
        if (randomAccessFile.length() >= 22 && ((pairLIZIZ = AbstractC1289870jYs.LIZIZ(randomAccessFile, 0)) != null || (pairLIZIZ = AbstractC1289870jYs.LIZIZ(randomAccessFile, 65535)) != null)) {
            ByteBuffer byteBuffer = (ByteBuffer) pairLIZIZ.first;
            long jLongValue = ((Long) pairLIZIZ.second).longValue();
            long j = jLongValue - 20;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new SignatureNotFoundException("ZIP64 APK not supported");
                }
            }
            AbstractC1289870jYs.LIZ(byteBuffer);
            long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
            if (j2 <= jLongValue) {
                AbstractC1289870jYs.LIZ(byteBuffer);
                if ((byteBuffer.getInt(byteBuffer.position() + 12) & 4294967295L) + j2 == jLongValue) {
                    if (j2 >= 32) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        byteBufferAllocate.order(byteOrder);
                        randomAccessFile.seek(j2 - byteBufferAllocate.capacity());
                        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
                        if (byteBufferAllocate.getLong(8) == 2334950737559900225L && byteBufferAllocate.getLong(16) == 3617552046287187010L) {
                            long j3 = byteBufferAllocate.getLong(0);
                            if (j3 >= byteBufferAllocate.capacity() && j3 <= 2147483639) {
                                int i3 = (int) (8 + j3);
                                long j4 = j2 - i3;
                                if (j4 >= 0) {
                                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
                                    byteBufferAllocate2.order(byteOrder);
                                    randomAccessFile.seek(j4);
                                    randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                                    long j5 = byteBufferAllocate2.getLong(0);
                                    if (j5 == j3) {
                                        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j4));
                                        ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
                                        long jLongValue2 = ((Long) pairCreate.second).longValue();
                                        if (byteBuffer2.order() == byteOrder) {
                                            int iCapacity = byteBuffer2.capacity() - 24;
                                            if (iCapacity >= 8) {
                                                int iCapacity2 = byteBuffer2.capacity();
                                                if (iCapacity <= byteBuffer2.capacity()) {
                                                    int iLimit = byteBuffer2.limit();
                                                    int iPosition = byteBuffer2.position();
                                                    try {
                                                        byteBuffer2.position(0);
                                                        byteBuffer2.limit(iCapacity);
                                                        byteBuffer2.position(8);
                                                        ByteBuffer byteBufferSlice = byteBuffer2.slice();
                                                        byteBufferSlice.order(byteBuffer2.order());
                                                        while (byteBufferSlice.hasRemaining()) {
                                                            i2++;
                                                            if (byteBufferSlice.remaining() >= 8) {
                                                                long j6 = byteBufferSlice.getLong();
                                                                if (j6 >= 4 && j6 <= 2147483647L) {
                                                                    int i4 = (int) j6;
                                                                    int iPosition2 = byteBufferSlice.position() + i4;
                                                                    if (i4 <= byteBufferSlice.remaining()) {
                                                                        if (byteBufferSlice.getInt() == i) {
                                                                            return new C2363031HVi(LIZLLL(i4 - 4, byteBufferSlice), jLongValue2, j2, jLongValue, byteBuffer);
                                                                        }
                                                                        byteBufferSlice.position(iPosition2);
                                                                    } else {
                                                                        StringBuilder sb = StringBuilderCache.get();
                                                                        sb.append("APK Signing Block entry #");
                                                                        sb.append(i2);
                                                                        sb.append(" size out of range: ");
                                                                        sb.append(i4);
                                                                        sb.append(", available: ");
                                                                        sb.append(byteBufferSlice.remaining());
                                                                        throw new SignatureNotFoundException(StringBuilderCache.release(sb));
                                                                    }
                                                                } else {
                                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                                    sb2.append("APK Signing Block entry #");
                                                                    sb2.append(i2);
                                                                    sb2.append(" size out of range: ");
                                                                    sb2.append(j6);
                                                                    throw new SignatureNotFoundException(StringBuilderCache.release(sb2));
                                                                }
                                                            } else {
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append("Insufficient data to read size of APK Signing Block entry #");
                                                                sb3.append(i2);
                                                                throw new SignatureNotFoundException(StringBuilderCache.release(sb3));
                                                            }
                                                        }
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("No block with ID ");
                                                        sb4.append(i);
                                                        sb4.append(" in APK Signing Block.");
                                                        throw new SignatureNotFoundException(StringBuilderCache.release(sb4));
                                                    } finally {
                                                        byteBuffer2.position(0);
                                                        byteBuffer2.limit(iLimit);
                                                        byteBuffer2.position(iPosition);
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
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("APK Signing Block sizes in header and footer do not match: ");
                                    sb7.append(j5);
                                    sb7.append(" vs ");
                                    sb7.append(j3);
                                    throw new SignatureNotFoundException(StringBuilderCache.release(sb7));
                                }
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("APK Signing Block offset out of range: ");
                                sb8.append(j4);
                                throw new SignatureNotFoundException(StringBuilderCache.release(sb8));
                            }
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("APK Signing Block size out of range: ");
                            sb9.append(j3);
                            throw new SignatureNotFoundException(StringBuilderCache.release(sb9));
                        }
                        throw new SignatureNotFoundException("No APK Signing Block before ZIP Central Directory");
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                    sb10.append(j2);
                    throw new SignatureNotFoundException(StringBuilderCache.release(sb10));
                }
                throw new SignatureNotFoundException("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("ZIP Central Directory offset out of range: ");
            sb11.append(j2);
            sb11.append(". ZIP End of Central Directory offset: ");
            sb11.append(jLongValue);
            throw new SignatureNotFoundException(StringBuilderCache.release(sb11));
        }
        throw new SignatureNotFoundException("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static byte[] LJIIJ(byte[] bArr, long j, C2363031HVi c2363031HVi) {
        if (bArr.length == 40) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.position(32);
            if (byteBufferOrder.getLong() == j - (c2363031HVi.LIZJ - c2363031HVi.LIZIZ)) {
                return Arrays.copyOfRange(bArr, 0, 32);
            }
            throw new SecurityException("APK content size did not verify");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Verity digest size is wrong: ");
        sb.append(bArr.length);
        throw new SecurityException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1HVk] */
    public static void LJIILIIL(Map<Integer, byte[]> map, RandomAccessFile randomAccessFile, C2363031HVi c2363031HVi) {
        ArrayMap arrayMap = (ArrayMap) map;
        if (!arrayMap.isEmpty()) {
            ArrayMap arrayMap2 = new ArrayMap();
            boolean z = true;
            if (arrayMap.containsKey(1)) {
                arrayMap2.put(1, arrayMap.get(1));
            }
            if (arrayMap.containsKey(2)) {
                arrayMap2.put(2, arrayMap.get(2));
            }
            if (!arrayMap2.isEmpty()) {
                try {
                    LJIILJJIL(arrayMap2, randomAccessFile.getFD(), c2363031HVi);
                    z = false;
                } catch (IOException e) {
                    throw new SecurityException("Cannot get FD", e);
                }
            }
            if (arrayMap.containsKey(3)) {
                try {
                    if (!Arrays.equals(LJIIJ((byte[]) arrayMap.get(3), randomAccessFile.length(), c2363031HVi), AbstractC2363011HVg.LIZJ(randomAccessFile, c2363031HVi, new Object() { // from class: X.1HVk
                    }).LIZ)) {
                        throw new SecurityException("APK verity digest of contents did not verify");
                    }
                    return;
                } catch (IOException | DigestException | NoSuchAlgorithmException e2) {
                    throw new SecurityException("Error during verification", e2);
                }
            }
            if (z) {
                throw new SecurityException("No known digest exists for integrity check");
            }
            return;
        }
        throw new SecurityException("No digests provided");
    }

    public static void LJIILJJIL(Map<Integer, byte[]> map, FileDescriptor fileDescriptor, C2363031HVi c2363031HVi) {
        C460380Huj c460380Huj = new C460380Huj(fileDescriptor, 0L, c2363031HVi.LIZIZ);
        long j = c2363031HVi.LIZJ;
        C460380Huj c460380Huj2 = new C460380Huj(fileDescriptor, j, c2363031HVi.LIZLLL - j);
        ByteBuffer byteBufferDuplicate = c2363031HVi.LJ.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        long j2 = c2363031HVi.LIZIZ;
        AbstractC1289870jYs.LIZ(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() + 16;
        if (j2 >= 0 && j2 <= 4294967295L) {
            byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j2);
            C460400Hul c460400Hul = new C460400Hul(byteBufferDuplicate);
            ArrayMap arrayMap = (ArrayMap) map;
            int size = arrayMap.size();
            int[] iArr = new int[size];
            Iterator it = arrayMap.keySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((Integer) it.next()).intValue();
                i++;
            }
            try {
                byte[][] bArrLIZIZ = LIZIZ(iArr, new InterfaceC2363041HVj[]{c460380Huj, c460380Huj2, c460400Hul});
                for (int i2 = 0; i2 < size; i2++) {
                    int i3 = iArr[i2];
                    if (!MessageDigest.isEqual((byte[]) arrayMap.get(Integer.valueOf(i3)), bArrLIZIZ[i2])) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJ(i3));
                        sb.append(" digest of contents did not verify");
                        throw new SecurityException(StringBuilderCache.release(sb));
                    }
                }
                return;
            } catch (DigestException e) {
                throw new SecurityException("Failed to compute digest(s) of contents", e);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uint32 value of out range: ");
        sb2.append(j2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
