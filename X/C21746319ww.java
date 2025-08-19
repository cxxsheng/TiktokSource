package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* renamed from: X.19ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21746319ww extends AbstractC21746219wv {
    public final Queue<C454950Hly<C453860HkD>> d;
    public final List<C453860HkD> e;

    public final void finalize() {
        close();
    }

    @Override // X.AbstractC21746619wz
    public final ByteBuffer LIZ() {
        return C21744719wg.LIZJ(this.a, 0L, this.b);
    }

    @Override // X.AbstractC21746219wv, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            C21744919wi.LIZ((C453860HkD) it.next());
        }
    }

    public C21746319ww(File file) {
        super(file, false);
        this.d = new ArrayDeque();
        this.e = new ArrayList();
    }

    public C21746319ww(File file, int i) {
        super(file, true);
        this.d = new ArrayDeque();
        this.e = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0HkD, java.lang.Object] */
    @Override // X.AbstractC21746619wz
    public final InputStream LIZLLL(long j, long j2) {
        final C454950Hly c454950Hly;
        synchronized (this) {
            c454950Hly = (C454950Hly) ((ArrayDeque) this.d).poll();
            if (c454950Hly == null) {
                final File file = this.a;
                ?? r1 = new InputStream(file) { // from class: X.0HkD
                    public final RandomAccessFile a;
                    public long b;
                    public long c;
                    public long d;
                    public final long e;
                    public long f;
                    public boolean g;

                    @Override // java.io.InputStream
                    public final boolean markSupported() {
                        return true;
                    }

                    public final void finalize() throws IOException {
                        close();
                    }

                    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws IOException {
                        this.g = true;
                        this.a.close();
                    }

                    @Override // java.io.InputStream
                    public final int available() {
                        long j3 = this.d - (this.f - this.c);
                        if (j3 > 2147483647L) {
                            return UserPublishActiveness.INVALID_VALUE;
                        }
                        return (int) j3;
                    }

                    @Override // java.io.InputStream
                    public final void reset() throws IOException {
                        long j3 = this.b;
                        if (j3 >= 0) {
                            this.a.seek(j3);
                            this.f = this.b;
                            return;
                        }
                        throw new IOException("mark not set");
                    }

                    @Override // java.io.InputStream
                    public final int read() {
                        if (available() <= 0) {
                            return -1;
                        }
                        this.f++;
                        return this.a.read();
                    }

                    @Override // java.io.InputStream
                    public final void mark(int i) {
                        this.b = this.f;
                    }

                    @Override // java.io.InputStream
                    public final int read(byte[] bArr) {
                        return read(bArr, 0, bArr.length);
                    }

                    @Override // java.io.InputStream
                    public final long skip(long j3) throws IOException {
                        int iAvailable;
                        if (j3 <= 0 || (iAvailable = available()) <= 0) {
                            return 0L;
                        }
                        long jMin = (int) Math.min(iAvailable, j3);
                        long j4 = this.f + jMin;
                        this.f = j4;
                        this.a.seek(j4);
                        return jMin;
                    }

                    {
                        long length = file.length();
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                        this.b = -1L;
                        this.a = randomAccessFile;
                        this.e = randomAccessFile.length();
                        LIZ(0L, length);
                    }

                    public final void LIZ(long j3, long j4) throws IOException {
                        if (!this.g) {
                            if (j3 >= 0) {
                                if (j4 >= 0) {
                                    long j5 = j3 + j4;
                                    if (j5 <= this.e) {
                                        if (j5 >= 0) {
                                            this.c = j3;
                                            this.d = j4;
                                            if (j3 != this.f) {
                                                this.a.seek(j3);
                                                this.f = j3;
                                            }
                                            this.b = -1L;
                                            return;
                                        }
                                        throw new IllegalArgumentException("Insane input size not supported");
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Read range exceeds file length, file length = ");
                                    sb.append(this.e);
                                    sb.append(", receive offset = ");
                                    sb.append(j3);
                                    sb.append(", length = ");
                                    sb.append(j4);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                }
                                throw new IllegalArgumentException("rangeLength must be >= 0");
                            }
                            throw new IllegalArgumentException("rangeOffset must be >= 0");
                        }
                        throw new IllegalArgumentException("raf is closed");
                    }

                    @Override // java.io.InputStream
                    public final int read(byte[] bArr, int i, int i2) throws IOException {
                        if (i2 <= 0) {
                            return 0;
                        }
                        int iAvailable = available();
                        if (iAvailable <= 0) {
                            return -1;
                        }
                        int i3 = this.a.read(bArr, i, Math.min(i2, iAvailable));
                        this.f += i3;
                        return i3;
                    }
                };
                ((ArrayList) this.e).add(r1);
                c454950Hly = new C454950Hly(r1);
            }
            ((C453860HkD) c454950Hly.a).LIZ(j, j2);
            Runnable runnable = new Runnable() { // from class: X.19wy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (this.b) {
                        if (((ArrayDeque) this.b.d).size() > 10) {
                            ((ArrayDeque) this.b.d).remove(c454950Hly);
                            ((ArrayList) this.b.e).remove(c454950Hly.a);
                            C21744919wi.LIZ(c454950Hly.a);
                        } else {
                            ((ArrayDeque) this.b.d).add(c454950Hly);
                        }
                    }
                }
            };
            c454950Hly.c = true;
            c454950Hly.b = runnable;
        }
        return c454950Hly;
    }
}
