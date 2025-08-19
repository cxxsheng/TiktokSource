package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Hzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380191Hzi extends InputStream {
    public final C2380201Hzj a;
    public int b;
    public int c;

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.b = this.c;
    }

    public final C2380191Hzi LIZ() {
        C2380201Hzj c2380201Hzj = this.a;
        c2380201Hzj.LIZLLL.incrementAndGet();
        return new C2380191Hzi(c2380201Hzj);
    }

    @Override // java.io.InputStream
    public final int available() {
        return Math.max(this.a.LIZ.LIZ() - this.b, 2);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C2380201Hzj c2380201Hzj = this.a;
        if (c2380201Hzj.LIZLLL.decrementAndGet() <= 0) {
            c2380201Hzj.LIZIZ.close();
            C2380211Hzk c2380211Hzk = c2380201Hzj.LIZ;
            int iLIZ = c2380211Hzk.LIZ();
            if (iLIZ >= 0) {
                c2380211Hzk.LIZ.lock();
                try {
                    c2380211Hzk.LIZJ.LIZ(iLIZ);
                    return;
                } finally {
                    c2380211Hzk.LIZ.unlock();
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.a.LIZLLL.get() <= 0) {
            throw new IOException();
        }
        if (this.b >= this.a.LIZ.LIZ()) {
            this.a.LIZ();
        }
        if (this.a.LIZJ.get() && this.b >= this.a.LIZ.LIZ()) {
            return -1;
        }
        C2380211Hzk c2380211Hzk = this.a.LIZ;
        int i = this.b;
        this.b = i + 1;
        if (i >= 0) {
            c2380211Hzk.LIZIZ.lock();
            try {
                C2380231Hzm c2380231HzmLIZJ = c2380211Hzk.LIZJ.LIZJ(i);
                if (c2380231HzmLIZJ.hasNext()) {
                    C2380241Hzn c2380241Hzn = (C2380241Hzn) c2380231HzmLIZJ.next();
                    byte b = c2380241Hzn.LIZ[i - c2380241Hzn.LIZIZ];
                    c2380211Hzk.LIZIZ.unlock();
                    return b & 255;
                }
                throw new IndexOutOfBoundsException();
            } catch (Throwable th) {
                c2380211Hzk.LIZIZ.unlock();
                throw th;
            }
        }
        c2380211Hzk.getClass();
        throw new IndexOutOfBoundsException();
    }

    public C2380191Hzi(C2380201Hzj c2380201Hzj) {
        this.a = c2380201Hzj;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.c = this.b;
    }

    public C2380191Hzi(InputStream inputStream) {
        C2380201Hzj c2380201Hzj = new C2380201Hzj(inputStream);
        c2380201Hzj.LIZLLL.incrementAndGet();
        this(c2380201Hzj);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
            if (this.a.LIZLLL.get() <= 0) {
                throw new IOException();
            }
            int iMin = Math.min(bArr.length - i, i2);
            int i3 = 0;
            while (i3 < iMin) {
                if (this.b >= this.a.LIZ.LIZ()) {
                    if (i3 > 0) {
                        return i3;
                    }
                    if (this.a.LIZJ.get()) {
                        return -1;
                    }
                    this.a.LIZ();
                }
                C2380211Hzk c2380211Hzk = this.a.LIZ;
                int i4 = this.b;
                int i5 = i + i3;
                int i6 = iMin - i3;
                c2380211Hzk.getClass();
                if (i4 >= 0 && i6 >= 0 && i5 <= bArr.length && i6 <= bArr.length - i5) {
                    int iMin2 = Math.min(i6, bArr.length - i5);
                    c2380211Hzk.LIZIZ.lock();
                    try {
                        C2380231Hzm c2380231HzmLIZJ = c2380211Hzk.LIZJ.LIZJ(i4);
                        int i7 = 0;
                        while (i7 < iMin2 && c2380231HzmLIZJ.hasNext()) {
                            C2380241Hzn c2380241Hzn = (C2380241Hzn) c2380231HzmLIZJ.next();
                            int i8 = c2380241Hzn.LIZJ;
                            int i9 = i4 - c2380241Hzn.LIZIZ;
                            int i10 = i8 - i9;
                            int i11 = i10 + i7;
                            if (i11 <= iMin2) {
                                System.arraycopy(c2380241Hzn.LIZ, i9, bArr, i7 + i5, i10);
                                i4 += i10;
                                i7 = i11;
                            } else {
                                int i12 = iMin2 - i7;
                                System.arraycopy(c2380241Hzn.LIZ, i9, bArr, i7 + i5, i12);
                                i4 += i12;
                                i7 = iMin2;
                            }
                        }
                        c2380211Hzk.LIZIZ.unlock();
                        i3 += i7;
                        this.b += i7;
                    } catch (Throwable th) {
                        c2380211Hzk.LIZIZ.unlock();
                        throw th;
                    }
                } else {
                    throw new IndexOutOfBoundsException();
                }
            }
            return i3;
        }
        throw new IndexOutOfBoundsException();
    }
}
