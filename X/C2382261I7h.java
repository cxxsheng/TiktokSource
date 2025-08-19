package X;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1I7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2382261I7h implements Closeable {
    public final FileChannel a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final List<String> LIZ() throws IOException {
        final boolean z;
        AbstractC2382361I7r abstractC2382361I7r;
        C1I83 c1i83LIZ;
        this.a.position(0L);
        ArrayList arrayList = new ArrayList();
        this.a.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        if (LIZLLL(0L, byteBufferAllocate) == 1179403647) {
            LIZIZ(1, byteBufferAllocate, 4L);
            short s = (short) (byteBufferAllocate.get() & 255);
            LIZIZ(1, byteBufferAllocate, 5L);
            int i = 0;
            if (((short) (byteBufferAllocate.get() & 255)) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (s == 1) {
                abstractC2382361I7r = new AbstractC2382361I7r(z, this) { // from class: X.1I7t
                    public final C2382261I7h LJI;

                    @Override // X.AbstractC2382361I7r
                    public final C1I85 LIZJ() {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I85(c2382261I7h, this) { // from class: X.1I7y
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                this.LIZ = c2382261I7h.LIZLLL(this.LIZJ + (0 * this.LJFF) + 28, byteBufferAllocate2);
                            }
                        };
                    }

                    @Override // X.AbstractC2382361I7r
                    public final C1I81 LIZIZ(final long j) {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I81(c2382261I7h, this, j) { // from class: X.1I7v
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                long j2 = this.LIZIZ + (j * this.LIZLLL);
                                this.LIZ = c2382261I7h.LIZLLL(j2, byteBufferAllocate2);
                                this.LIZIZ = c2382261I7h.LIZLLL(4 + j2, byteBufferAllocate2);
                                this.LIZJ = c2382261I7h.LIZLLL(8 + j2, byteBufferAllocate2);
                                this.LIZLLL = c2382261I7h.LIZLLL(j2 + 20, byteBufferAllocate2);
                            }
                        };
                    }

                    @Override // X.AbstractC2382361I7r
                    public final C1I83 LIZ(final int i2, final long j) {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I83(c2382261I7h, this, j, i2) { // from class: X.1I7x
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                long j2 = j + (i2 * 8);
                                this.LIZ = c2382261I7h.LIZLLL(j2, byteBufferAllocate2);
                                this.LIZIZ = c2382261I7h.LIZLLL(j2 + 4, byteBufferAllocate2);
                            }
                        };
                    }

                    {
                        ByteOrder byteOrder2;
                        this.LIZ = z;
                        this.LJI = this;
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                        if (z) {
                            byteOrder2 = ByteOrder.BIG_ENDIAN;
                        } else {
                            byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                        }
                        byteBufferAllocate2.order(byteOrder2);
                        this.LIZJ(16L, byteBufferAllocate2);
                        this.LIZIZ = this.LIZLLL(28L, byteBufferAllocate2);
                        this.LIZJ = this.LIZLLL(32L, byteBufferAllocate2);
                        this.LIZLLL = this.LIZJ(42L, byteBufferAllocate2);
                        this.LJ = this.LIZJ(44L, byteBufferAllocate2);
                        this.LJFF = this.LIZJ(46L, byteBufferAllocate2);
                        this.LIZJ(48L, byteBufferAllocate2);
                        this.LIZJ(50L, byteBufferAllocate2);
                    }
                };
            } else if (s == 2) {
                abstractC2382361I7r = new AbstractC2382361I7r(z, this) { // from class: X.1I7s
                    public final C2382261I7h LJI;

                    @Override // X.AbstractC2382361I7r
                    public final C1I85 LIZJ() {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I85(c2382261I7h, this) { // from class: X.1I7z
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                this.LIZ = c2382261I7h.LIZLLL(this.LIZJ + (0 * this.LJFF) + 44, byteBufferAllocate2);
                            }
                        };
                    }

                    @Override // X.AbstractC2382361I7r
                    public final C1I81 LIZIZ(final long j) {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I81(c2382261I7h, this, j) { // from class: X.1I7u
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                long j2 = this.LIZIZ + (j * this.LIZLLL);
                                this.LIZ = c2382261I7h.LIZLLL(j2, byteBufferAllocate2);
                                c2382261I7h.LIZIZ(8, byteBufferAllocate2, 8 + j2);
                                this.LIZIZ = byteBufferAllocate2.getLong();
                                c2382261I7h.LIZIZ(8, byteBufferAllocate2, 16 + j2);
                                this.LIZJ = byteBufferAllocate2.getLong();
                                c2382261I7h.LIZIZ(8, byteBufferAllocate2, j2 + 40);
                                this.LIZLLL = byteBufferAllocate2.getLong();
                            }
                        };
                    }

                    @Override // X.AbstractC2382361I7r
                    public final C1I83 LIZ(final int i2, final long j) {
                        final C2382261I7h c2382261I7h = this.LJI;
                        return new C1I83(c2382261I7h, this, j, i2) { // from class: X.1I7w
                            {
                                ByteOrder byteOrder2;
                                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                                if (this.LIZ) {
                                    byteOrder2 = ByteOrder.BIG_ENDIAN;
                                } else {
                                    byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                }
                                byteBufferAllocate2.order(byteOrder2);
                                long j2 = j + (i2 * 16);
                                c2382261I7h.LIZIZ(8, byteBufferAllocate2, j2);
                                this.LIZ = byteBufferAllocate2.getLong();
                                c2382261I7h.LIZIZ(8, byteBufferAllocate2, j2 + 8);
                                this.LIZIZ = byteBufferAllocate2.getLong();
                            }
                        };
                    }

                    {
                        ByteOrder byteOrder2;
                        this.LIZ = z;
                        this.LJI = this;
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
                        if (z) {
                            byteOrder2 = ByteOrder.BIG_ENDIAN;
                        } else {
                            byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                        }
                        byteBufferAllocate2.order(byteOrder2);
                        this.LIZJ(16L, byteBufferAllocate2);
                        this.LIZIZ(8, byteBufferAllocate2, 32L);
                        this.LIZIZ = byteBufferAllocate2.getLong();
                        this.LIZIZ(8, byteBufferAllocate2, 40L);
                        this.LIZJ = byteBufferAllocate2.getLong();
                        this.LIZLLL = this.LIZJ(54L, byteBufferAllocate2);
                        this.LJ = this.LIZJ(56L, byteBufferAllocate2);
                        this.LJFF = this.LIZJ(58L, byteBufferAllocate2);
                        this.LIZJ(60L, byteBufferAllocate2);
                        this.LIZJ(62L, byteBufferAllocate2);
                    }
                };
            } else {
                throw new IllegalStateException("Invalid class type!");
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
            if (abstractC2382361I7r.LIZ) {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            byteBufferAllocate2.order(byteOrder);
            long j = abstractC2382361I7r.LJ;
            if (j == EnvExperiment.INTERVAL_MASK) {
                j = abstractC2382361I7r.LIZJ().LIZ;
            }
            long j2 = 0;
            while (true) {
                if (j2 >= j) {
                    break;
                }
                C1I81 c1i81LIZIZ = abstractC2382361I7r.LIZIZ(j2);
                if (c1i81LIZIZ.LIZ == 2) {
                    long j3 = c1i81LIZIZ.LIZIZ;
                    if (j3 != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        long j4 = 0;
                        do {
                            c1i83LIZ = abstractC2382361I7r.LIZ(i, j3);
                            long j5 = c1i83LIZ.LIZ;
                            if (j5 == 1) {
                                arrayList2.add(Long.valueOf(c1i83LIZ.LIZIZ));
                            } else if (j5 == 5) {
                                j4 = c1i83LIZ.LIZIZ;
                            }
                            i++;
                        } while (c1i83LIZ.LIZ != 0);
                        if (j4 != 0) {
                            for (long j6 = 0; j6 < j; j6++) {
                                C1I81 c1i81LIZIZ2 = abstractC2382361I7r.LIZIZ(j6);
                                if (c1i81LIZIZ2.LIZ == 1) {
                                    long j7 = c1i81LIZIZ2.LIZJ;
                                    if (j7 <= j4 && j4 <= c1i81LIZIZ2.LIZLLL + j7) {
                                        long j8 = (j4 - j7) + c1i81LIZIZ2.LIZIZ;
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            long jLongValue = ((Long) it.next()).longValue() + j8;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                long j9 = jLongValue + 1;
                                                LIZIZ(1, byteBufferAllocate2, jLongValue);
                                                short s2 = (short) (byteBufferAllocate2.get() & 255);
                                                if (s2 != 0) {
                                                    sb.append((char) s2);
                                                    jLongValue = j9;
                                                }
                                            }
                                            arrayList.add(sb.toString());
                                        }
                                        return arrayList;
                                    }
                                }
                            }
                            throw new IllegalStateException("Could not map vma to file offset!");
                        }
                        throw new IllegalStateException("String table offset not found!");
                    }
                } else {
                    j2++;
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        throw new IllegalArgumentException("Invalid ELF Magic!");
    }

    public C2382261I7h(File file) {
        if (file.exists()) {
            this.a = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }

    public final int LIZJ(long j, ByteBuffer byteBuffer) throws IOException {
        LIZIZ(2, byteBuffer, j);
        return byteBuffer.getShort() & 65535;
    }

    public final long LIZLLL(long j, ByteBuffer byteBuffer) throws IOException {
        LIZIZ(4, byteBuffer, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    public final void LIZIZ(int i, ByteBuffer byteBuffer, long j) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.a.read(byteBuffer, j + j2);
            if (i2 != -1) {
                j2 += i2;
            } else {
                throw new EOFException();
            }
        }
        byteBuffer.position(0);
    }
}
