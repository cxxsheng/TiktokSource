package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.AccessController;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1GIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334221GIn implements InterfaceC2334291GIu {
    public static int LJIILLIIL = 32768;
    public static int LJIIZILJ = 8192;
    public volatile MappedByteBuffer LIZJ;
    public final FileChannel LJ;
    public final RandomAccessFile LJFF;
    public final C1GJ3 LJII;
    public final C1GJ3 LJIIIIZZ;
    public final C1GJ6 LJIIIZ;
    public volatile int LIZ = 16;
    public volatile int LIZIZ = -1;
    public final Map<String, C2334331GIy> LIZLLL = new LinkedHashMap();
    public final C2334181GIj LJIIJ = new C2334181GIj();
    public final C2334281GIt LJIIJJI = new C2334281GIt();
    public final C2334161GIh LJIIL = new C2334161GIh();
    public final C2334211GIm LJIILIIL = new C2334211GIm();
    public final C2334321GIx LJIILJJIL = new ThreadLocal<byte[]>() { // from class: X.1GIx
        @Override // java.lang.ThreadLocal
        public final byte[] initialValue() {
            return new byte[C2334221GIn.LJIIZILJ];
        }
    };
    public final C2334251GIq LJIILL = new C1GJ0() { // from class: X.1GIq
        @Override // X.C1GJ0
        public final void LIZ(String str) {
            this.LIZ.LIZLLL.remove(str);
            ((C2334231GIo) this.LIZ.LJIIIZ).LIZJ.remove(str);
        }

        @Override // X.C1GJ0
        public final void LIZIZ(String str, C2334331GIy c2334331GIy) {
            this.LIZ.LIZLLL.put(str, c2334331GIy);
            ((C2334231GIo) this.LIZ.LJIIIZ).LIZJ.remove(str);
        }
    };
    public final boolean LJI = false;

    @Override // X.InterfaceC2334291GIu
    public final void LIZ() {
        LIZJ(false);
    }

    @Override // X.InterfaceC2334291GIu
    public final void release() throws IOException {
        MappedByteBuffer mappedByteBuffer = this.LIZJ;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.force();
            AccessController.doPrivileged(new C21745219wl(mappedByteBuffer));
        }
        try {
            this.LJ.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.t.superkv.MappedStorage", "rel", "java/lang/Exception", ProfileManager.VERSION);
            C2334241GIp.LIZIZ("Failed to close dataFileChannel", e);
        }
        try {
            this.LJFF.close();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.t.superkv.MappedStorage", "rel", "java/lang/Exception", ProfileManager.VERSION);
            C2334241GIp.LIZ("Failed to close dataRandomAccessFile");
        }
    }

    @Override // X.InterfaceC2334291GIu
    public final void remove(String str) {
        this.LJIIIIZZ.lock();
        try {
            if (this.LJI) {
                LIZJ(false);
            }
            if (this.LIZLLL.remove(str) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Tried to remove item doesn't exist, key: ");
                sb.append(str);
                C2334241GIp.LIZIZ.onLog(2, C2334241GIp.LIZJ(StringBuilderCache.release(sb)));
            } else {
                this.LJIIL.LIZJ();
                C2334161GIh c2334161GIh = this.LJIIL;
                c2334161GIh.LIZIZ = str;
                c2334161GIh.LIZJ = 0;
                LJ(str, (byte) 0);
            }
        } finally {
            this.LJIIIIZZ.unlock();
        }
    }

    public final void LIZJ(boolean z) {
        byte[] bArr = get();
        this.LIZJ.position(0);
        this.LIZJ.get(bArr, 0, 16);
        int i = 1;
        int i2 = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int i3 = (bArr[7] & 255) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
        if (i2 > 0 && i3 > 0) {
            if (this.LIZIZ < i2) {
                ((LinkedHashMap) this.LIZLLL).clear();
                final int[] iArr = new int[1];
                if (LIZLLL(16, i3, new C1GJ0() { // from class: X.1GIw
                    @Override // X.C1GJ0
                    public final void LIZ(String str) {
                        this.LIZIZ.LIZLLL.remove(str);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                    }

                    @Override // X.C1GJ0
                    public final void LIZIZ(String str, C2334331GIy c2334331GIy) {
                        this.LIZIZ.LIZLLL.put(str, c2334331GIy);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                    }
                })) {
                    iArr[0] = -1;
                }
                if ((iArr[0] != this.LIZLLL.size() && z) || iArr[0] == -1) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.LIZJ.capacity() - 16);
                    this.LIZJ.position(16);
                    byte[] bArrArray = byteBufferAllocate.array();
                    int i4 = 0;
                    for (C2334331GIy c2334331GIy : ((LinkedHashMap) this.LIZLLL).values()) {
                        this.LIZJ.position(c2334331GIy.LIZ - 16);
                        this.LIZJ.get(bArrArray, i4, c2334331GIy.LIZIZ + 16);
                        c2334331GIy.LIZ = i4 + 16 + 16;
                        i4 += c2334331GIy.LIZIZ + 16;
                    }
                    this.LIZJ.position(16);
                    this.LIZJ.put(bArrArray, 0, byteBufferAllocate.capacity());
                    this.LIZ = i4 + 16;
                    ((C2334231GIo) this.LJIIIZ).LIZJ.evictAll();
                    i = i2 + 1;
                    LJFF(i, this.LIZ);
                }
            } else if (this.LIZ < i3) {
                LIZLLL(this.LIZ, i3, this.LJIILL);
            }
            i = i2;
        } else {
            LJFF(1, 16);
        }
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC2334291GIu
    public final C2334161GIh get(String str) {
        C2334331GIy c2334331GIy;
        this.LJII.lock();
        try {
            try {
                if (this.LJI) {
                    LIZJ(false);
                }
                c2334331GIy = (C2334331GIy) ((LinkedHashMap) this.LIZLLL).get(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.t.superkv.MappedStorage", "g", "java/lang/Exception", ProfileManager.VERSION);
                C2334241GIp.LIZLLL("Failed to read local data!", e);
            }
            if (c2334331GIy == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Item does not exist, key: ");
                sb.append(str);
                C2334241GIp.LIZIZ.onLog(2, C2334241GIp.LIZJ(StringBuilderCache.release(sb)));
                this.LJII.unlock();
                return null;
            }
            C2334181GIj c2334181GIj = this.LJIIJ;
            C2334211GIm c2334211GIm = this.LJIILIIL;
            MappedByteBuffer mappedByteBuffer = this.LIZJ;
            int i = c2334331GIy.LIZ;
            int i2 = c2334331GIy.LIZIZ;
            c2334211GIm.LIZ = mappedByteBuffer;
            c2334211GIm.LIZIZ = i2 + i;
            mappedByteBuffer.position(i);
            c2334181GIj.LIZ = c2334211GIm;
            c2334181GIj.LIZIZ = 0L;
            c2334181GIj.LIZJ = Long.MAX_VALUE;
            c2334181GIj.LIZLLL = 0;
            c2334181GIj.LJ = 2;
            c2334181GIj.LJFF = -1;
            c2334181GIj.LJI = -1L;
            C2334161GIh c2334161GIh = this.LJIIL;
            C2334171GIi.LIZ(c2334181GIj, c2334161GIh);
            return c2334161GIh;
        } finally {
            this.LJII.unlock();
        }
    }

    @Override // X.InterfaceC2334291GIu
    public final int LIZIZ(String str, List<String> list) {
        this.LJIIIIZZ.lock();
        try {
            this.LJIIL.LIZJ();
            C2334161GIh c2334161GIh = this.LJIIL;
            c2334161GIh.LIZIZ = str;
            c2334161GIh.LIZJ = 10;
            c2334161GIh.LJIIJ = list;
            return LJ(str, (byte) 1);
        } finally {
            this.LJIIIIZZ.unlock();
        }
    }

    @Override // X.InterfaceC2334291GIu
    public final int put(String str, String str2) {
        this.LJIIIIZZ.lock();
        try {
            this.LJIIL.LIZJ();
            C2334161GIh c2334161GIh = this.LJIIL;
            c2334161GIh.LIZIZ = str;
            c2334161GIh.LIZJ = 8;
            c2334161GIh.LJIIIIZZ = str2;
            return LJ(str, (byte) 1);
        } finally {
            this.LJIIIIZZ.unlock();
        }
    }

    public final void LJFF(int i, int i2) {
        byte[] bArr = get();
        bArr[0] = (byte) (i >>> 24);
        bArr[1] = (byte) (i >>> 16);
        bArr[2] = (byte) (i >>> 8);
        bArr[3] = (byte) i;
        bArr[4] = (byte) (i2 >>> 24);
        bArr[5] = (byte) (i2 >>> 16);
        bArr[6] = (byte) (i2 >>> 8);
        bArr[7] = (byte) i2;
        this.LIZJ.position(0);
        this.LIZJ.put(bArr, 0, 16);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GIx] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1GIq] */
    public C2334221GIn(String str, C1GJ6 c1gj6) throws IOException {
        int size;
        this.LJIIIZ = c1gj6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".mapped.data");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.createNewFile();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.LJFF = randomAccessFile;
        FileChannel channel = randomAccessFile.getChannel();
        this.LJ = channel;
        if (channel.size() > 0) {
            size = (int) channel.size();
        } else {
            size = LJIILLIIL;
        }
        this.LIZJ = channel.map(FileChannel.MapMode.READ_WRITE, 0L, size);
        final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        C1GJ3 c1gj3 = new C1GJ3(reentrantReadWriteLock) { // from class: X.1GIr
            public final ReentrantReadWriteLock LIZ;

            @Override // X.C1GJ3
            public final void lock() {
                this.LIZ.readLock().lock();
            }

            @Override // X.C1GJ3
            public final void unlock() {
                this.LIZ.readLock().unlock();
            }

            {
                this.LIZ = reentrantReadWriteLock;
            }
        };
        this.LJII = c1gj3;
        this.LJIIIIZZ = new C1GJ3(reentrantReadWriteLock) { // from class: X.1GIv
            public final ReentrantReadWriteLock LIZ;

            @Override // X.C1GJ3
            public final void lock() {
                this.LIZ.writeLock().lock();
            }

            @Override // X.C1GJ3
            public final void unlock() {
                this.LIZ.writeLock().unlock();
            }

            {
                this.LIZ = reentrantReadWriteLock;
            }
        };
        c1gj3.lock();
        LIZJ(true);
        c1gj3.unlock();
    }

    public final int LJ(String str, byte b) {
        int iLIZ;
        int iLIZIZ;
        int iLIZIZ2;
        byte[] bArr = get();
        if (this.LJI) {
            LIZJ(false);
        }
        C2334331GIy c2334331GIy = new C2334331GIy();
        int i = this.LIZ;
        C2334161GIh c2334161GIh = this.LJIIL;
        int iLIZ2 = C1GJ4.LIZ(2, c2334161GIh.LIZJ) + C2334271GIs.LIZIZ(1, c2334161GIh.LIZIZ);
        int i2 = c2334161GIh.LIZJ;
        if (i2 != 0) {
            switch (i2) {
                case 2:
                    iLIZ = C1GJ4.LIZ(2, i2);
                    iLIZ2 += iLIZ;
                    break;
                case 3:
                    iLIZ = C2334281GIt.LIZIZ(24) + 1;
                    iLIZ2 += iLIZ;
                    break;
                case 4:
                    iLIZ = C1GJ4.LIZ(4, c2334161GIh.LJ);
                    iLIZ2 += iLIZ;
                    break;
                case 5:
                    long j = c2334161GIh.LJFF;
                    if ((j & (-128)) == 0) {
                        iLIZIZ = 1;
                    } else if ((j & (-16384)) == 0) {
                        iLIZIZ = 2;
                    } else if ((j & (-2097152)) == 0) {
                        iLIZIZ = 3;
                    } else if ((j & (-268435456)) == 0) {
                        iLIZIZ = 4;
                    } else if ((j & (-34359738368L)) == 0) {
                        iLIZIZ = 5;
                    } else if ((j & (-4398046511104L)) == 0) {
                        iLIZIZ = 6;
                    } else if ((j & (-562949953421312L)) == 0) {
                        iLIZIZ = 7;
                    } else if ((j & (-72057594037927936L)) == 0) {
                        iLIZIZ = 8;
                    } else if ((j & Long.MIN_VALUE) == 0) {
                        iLIZIZ = 9;
                    } else {
                        iLIZIZ = 10;
                    }
                    iLIZIZ2 = C2334281GIt.LIZIZ(40);
                    iLIZ = iLIZIZ + iLIZIZ2;
                    iLIZ2 += iLIZ;
                    break;
                case 6:
                    iLIZ = C2334281GIt.LIZIZ(48) + 4;
                    iLIZ2 += iLIZ;
                    break;
                case 7:
                    iLIZ = C2334281GIt.LIZIZ(56) + 8;
                    iLIZ2 += iLIZ;
                    break;
                case 8:
                    iLIZ = C2334271GIs.LIZIZ(8, c2334161GIh.LJIIIIZZ);
                    iLIZ2 += iLIZ;
                    break;
                case 9:
                    int length = c2334161GIh.LJIIIZ.length;
                    iLIZIZ = length + C2334281GIt.LIZIZ(length);
                    iLIZIZ2 = C2334281GIt.LIZIZ(72);
                    iLIZ = iLIZIZ + iLIZIZ2;
                    iLIZ2 += iLIZ;
                    break;
                case 10:
                    Iterator<String> it = c2334161GIh.LJIIJ.iterator();
                    int iLIZIZ3 = 0;
                    while (it.hasNext()) {
                        iLIZIZ3 += C2334271GIs.LIZIZ(10, it.next());
                    }
                    iLIZ2 += iLIZIZ3;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown type!");
            }
        }
        c2334331GIy.LIZIZ = iLIZ2;
        c2334331GIy.LIZ = i + 16;
        int i3 = iLIZ2 + 16;
        if (i3 > bArr.length) {
            bArr = new byte[i3];
        }
        C2334281GIt c2334281GIt = this.LJIIJJI;
        c2334281GIt.LIZ = bArr;
        c2334281GIt.LIZIZ = 16;
        C2334161GIh c2334161GIh2 = this.LJIIL;
        C2334271GIs.LIZ(c2334281GIt, 1, c2334161GIh2.LIZIZ);
        int i4 = c2334161GIh2.LIZJ;
        if (i4 != 0) {
            c2334281GIt.LIZJ(16);
            if (i4 >= 0) {
                c2334281GIt.LIZJ(i4);
            } else {
                c2334281GIt.LIZLLL(i4);
            }
            switch (c2334161GIh2.LIZJ) {
                case 3:
                    boolean z = c2334161GIh2.LIZLLL;
                    c2334281GIt.LIZJ(24);
                    c2334281GIt.LIZJ(z ? 1 : 0);
                    break;
                case 4:
                    int i5 = c2334161GIh2.LJ;
                    c2334281GIt.LIZJ(32);
                    if (i5 >= 0) {
                        c2334281GIt.LIZJ(i5);
                        break;
                    } else {
                        c2334281GIt.LIZLLL(i5);
                        break;
                    }
                case 5:
                    long j2 = c2334161GIh2.LJFF;
                    c2334281GIt.LIZJ(40);
                    c2334281GIt.LIZLLL(j2);
                    break;
                case 6:
                    float f = c2334161GIh2.LJI;
                    c2334281GIt.LIZJ(53);
                    int iFloatToIntBits = Float.floatToIntBits(f);
                    byte[] bArr2 = c2334281GIt.LIZ;
                    int i6 = c2334281GIt.LIZIZ;
                    int i7 = i6 + 1;
                    bArr2[i6] = (byte) ((iFloatToIntBits >>> 24) & 255);
                    int i8 = i7 + 1;
                    bArr2[i7] = (byte) ((iFloatToIntBits >>> 16) & 255);
                    int i9 = i8 + 1;
                    bArr2[i8] = (byte) ((iFloatToIntBits >>> 8) & 255);
                    c2334281GIt.LIZIZ = i9 + 1;
                    bArr2[i9] = (byte) (iFloatToIntBits & 255);
                    break;
                case 7:
                    double d = c2334161GIh2.LJII;
                    c2334281GIt.LIZJ(57);
                    long jDoubleToLongBits = Double.doubleToLongBits(d);
                    byte[] bArr3 = c2334281GIt.LIZ;
                    int i10 = c2334281GIt.LIZIZ;
                    int i11 = i10 + 1;
                    bArr3[i10] = (byte) ((jDoubleToLongBits >>> 56) & 255);
                    int i12 = i11 + 1;
                    bArr3[i11] = (byte) ((jDoubleToLongBits >>> 48) & 255);
                    int i13 = i12 + 1;
                    bArr3[i12] = (byte) ((jDoubleToLongBits >>> 40) & 255);
                    int i14 = i13 + 1;
                    bArr3[i13] = (byte) ((jDoubleToLongBits >>> 32) & 255);
                    int i15 = i14 + 1;
                    bArr3[i14] = (byte) ((jDoubleToLongBits >>> 24) & 255);
                    int i16 = i15 + 1;
                    bArr3[i15] = (byte) ((jDoubleToLongBits >>> 16) & 255);
                    int i17 = i16 + 1;
                    bArr3[i16] = (byte) ((jDoubleToLongBits >>> 8) & 255);
                    c2334281GIt.LIZIZ = i17 + 1;
                    bArr3[i17] = (byte) (jDoubleToLongBits & 255);
                    break;
                case 8:
                    C2334271GIs.LIZ(c2334281GIt, 8, c2334161GIh2.LJIIIIZZ);
                    break;
                case 9:
                    byte[] bArr4 = c2334161GIh2.LJIIIZ;
                    c2334281GIt.LIZJ(74);
                    c2334281GIt.LIZJ(bArr4.length);
                    System.arraycopy(bArr4, 0, c2334281GIt.LIZ, c2334281GIt.LIZIZ, bArr4.length);
                    c2334281GIt.LIZIZ += bArr4.length;
                    break;
                case 10:
                    Iterator<String> it2 = c2334161GIh2.LJIIJ.iterator();
                    while (it2.hasNext()) {
                        C2334271GIs.LIZ(c2334281GIt, 10, it2.next());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown type!");
            }
        }
        long jLIZ = C1GJ5.LIZ(16, iLIZ2, bArr);
        bArr[0] = (byte) (iLIZ2 >>> 24);
        bArr[1] = (byte) (iLIZ2 >>> 16);
        bArr[2] = (byte) (iLIZ2 >>> 8);
        bArr[3] = (byte) iLIZ2;
        bArr[4] = b;
        bArr[7] = -1;
        bArr[6] = -1;
        bArr[5] = -1;
        bArr[8] = (byte) (jLIZ >>> 56);
        bArr[9] = (byte) (jLIZ >>> 48);
        bArr[10] = (byte) (jLIZ >>> 40);
        bArr[11] = (byte) (jLIZ >>> 32);
        bArr[12] = (byte) (jLIZ >>> 24);
        bArr[13] = (byte) (jLIZ >>> 16);
        bArr[14] = (byte) (jLIZ >>> 8);
        bArr[15] = (byte) jLIZ;
        if (this.LIZJ.capacity() < c2334331GIy.LIZ + iLIZ2) {
            int i18 = c2334331GIy.LIZ + iLIZ2;
            int iCapacity = this.LIZJ.capacity();
            while (iCapacity < i18) {
                iCapacity = (int) (iCapacity * 1.5f);
            }
            try {
                MappedByteBuffer mappedByteBuffer = this.LIZJ;
                if (mappedByteBuffer != null) {
                    mappedByteBuffer.force();
                    AccessController.doPrivileged(new C21745219wl(mappedByteBuffer));
                }
                this.LIZJ = this.LJ.map(FileChannel.MapMode.READ_WRITE, 0L, iCapacity);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.t.superkv.MappedStorage", "ensureEnoughSpace", "java/lang/Exception", ProfileManager.VERSION);
                C2334241GIp.LIZIZ("Failed to resize mapped buffer", e);
            }
        }
        this.LIZJ.position(i);
        this.LIZJ.put(bArr, 0, i3);
        this.LIZ = i + i3;
        LJFF(this.LIZIZ, this.LIZ);
        if (b == 1) {
            this.LIZLLL.put(str, c2334331GIy);
        }
        return c2334331GIy.LIZIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c0, code lost:
    
        r17.LIZ = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00c2, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0124, code lost:
    
        r1 = r2.LJII();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x012c, code lost:
    
        if ((r14 & 1) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x012f, code lost:
    
        r20.LIZ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0133, code lost:
    
        r20.LIZIZ(r1, new X.C2334331GIy(r7, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x013b, code lost:
    
        r9 = r9 + r4;
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x016f, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("Broken entry info at ");
        r1.append(r6);
        r1.append("! Skipping all the rest...");
        X.C2334241GIp.LIZ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r16 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(int r18, int r19, X.C1GJ0 r20) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334221GIn.LIZLLL(int, int, X.1GJ0):boolean");
    }
}
