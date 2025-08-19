package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1Bpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221181Bpp extends OutputStream {
    public int a;
    public final C1561060qcH b = new C1561060qcH();
    public final int c;
    public final AbstractC2221171Bpo d;

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.d.flush();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        C1561060qcH c1561060qcH = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stream closed, totalWriteSize=");
        sb.append(this.a);
        C1561060qcH.LIZ(c1561060qcH, "CombinedChunkOutputStream", StringBuilderCache.release(sb), 0, false, 12);
        flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[i]);
    }

    public C2221181Bpp(int i, AbstractC2221171Bpo abstractC2221171Bpo) {
        this.c = i;
        this.d = abstractC2221171Bpo;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int readHoldCount;
        int readHoldCount2;
        if (bArr != null) {
            if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
                if (i2 == 0) {
                    return;
                }
                if (this.a < this.c) {
                    AbstractC2221171Bpo abstractC2221171Bpo = this.d;
                    if (!abstractC2221171Bpo.c.get()) {
                        if (i <= bArr.length && i3 <= bArr.length) {
                            ReentrantReadWriteLock reentrantReadWriteLock = abstractC2221171Bpo.b;
                            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                            int i4 = 0;
                            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                                for (int i5 = 0; i5 < readHoldCount; i5++) {
                                    lock.unlock();
                                }
                            } else {
                                readHoldCount = 0;
                            }
                            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                            writeLock.lock();
                            try {
                                abstractC2221171Bpo.LJI(i2);
                                abstractC2221171Bpo.LJFF(i, abstractC2221171Bpo.a, bArr, i2);
                                abstractC2221171Bpo.a += i2;
                                for (int i6 = 0; i6 < readHoldCount; i6++) {
                                    lock.lock();
                                }
                                writeLock.unlock();
                                AbstractC2221171Bpo.f4613m.getClass();
                                ReentrantReadWriteLock reentrantReadWriteLock2 = AbstractC2221171Bpo.k;
                                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock2.readLock();
                                if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                                    readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                                    for (int i7 = 0; i7 < readHoldCount2; i7++) {
                                        lock2.unlock();
                                    }
                                } else {
                                    readHoldCount2 = 0;
                                }
                                ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                                writeLock2.lock();
                                try {
                                    AbstractC2221171Bpo.l.put(abstractC2221171Bpo.e, new C2221161Bpn(abstractC2221171Bpo));
                                    while (i4 < readHoldCount2) {
                                        lock2.lock();
                                        i4++;
                                    }
                                    writeLock2.unlock();
                                    this.a += i2;
                                    return;
                                } catch (Throwable th) {
                                    while (i4 < readHoldCount2) {
                                        lock2.lock();
                                        i4++;
                                    }
                                    writeLock2.unlock();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                while (i4 < readHoldCount) {
                                    lock.lock();
                                    i4++;
                                }
                                writeLock.unlock();
                                throw th2;
                            }
                        }
                        throw new IndexOutOfBoundsException();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buffer ");
                    sb.append(abstractC2221171Bpo.e.LIZ);
                    sb.append(" closed");
                    throw new IOException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Already write ");
                sb2.append(this.a);
                throw new IOException(StringBuilderCache.release(sb2));
            }
            throw new IndexOutOfBoundsException();
        }
        throw null;
    }
}
