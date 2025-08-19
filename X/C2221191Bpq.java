package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1Bpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221191Bpq extends InputStream {
    public long a;
    public final C2221211Bps b;
    public final AbstractC2221171Bpo c;

    @Override // java.io.InputStream
    public final int available() {
        return (int) (this.b.LIZIZ - this.a);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        Integer numValueOf = Integer.valueOf(read(bArr, 0, 1));
        if (numValueOf.intValue() == -1) {
            return -1;
        }
        numValueOf.intValue();
        return bArr[0] & 255;
    }

    public C2221191Bpq(C2221211Bps c2221211Bps, AbstractC2221171Bpo abstractC2221171Bpo) {
        this.b = c2221211Bps;
        this.c = abstractC2221171Bpo;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
            if (i2 == 0) {
                return 0;
            }
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            int iMin = Math.min(i2, iAvailable);
            AbstractC2221171Bpo abstractC2221171Bpo = this.c;
            long j = this.a + this.b.LIZ;
            if (!abstractC2221171Bpo.c.get()) {
                if (iMin >= 0 && iMin <= bArr.length - i) {
                    if (iMin != 0) {
                        ReentrantReadWriteLock.ReadLock lock = abstractC2221171Bpo.b.readLock();
                        lock.lock();
                        try {
                            long j2 = abstractC2221171Bpo.a;
                            lock.unlock();
                            long j3 = j2 - j;
                            if (j3 <= 0) {
                                C1561060qcH c1561060qcH = abstractC2221171Bpo.d;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("no available bytes from ");
                                sb.append(j);
                                sb.append(" of block ");
                                sb.append(abstractC2221171Bpo.e.LIZ);
                                sb.append(" can be read, writePos=");
                                sb.append(j2);
                                C1561060qcH.LIZ(c1561060qcH, "GkFSBlockBuffer", StringBuilderCache.release(sb), 0, false, 12);
                            } else {
                                abstractC2221171Bpo.LJ(i, j, bArr, Math.min(iMin, (int) j3));
                            }
                        } catch (Throwable th) {
                            lock.unlock();
                            throw th;
                        }
                    }
                    this.a += iMin;
                    return iMin;
                }
                throw new IndexOutOfBoundsException();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buffer ");
            sb2.append(abstractC2221171Bpo.e.LIZ);
            sb2.append(" closed");
            throw new IOException(StringBuilderCache.release(sb2));
        }
        throw new IndexOutOfBoundsException();
    }
}
