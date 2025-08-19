package X;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.19wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21746019wt extends AbstractC21746219wv {
    public MappedByteBuffer d;

    @Override // X.AbstractC21746619wz
    public final ByteBuffer LIZ() {
        return this.d.asReadOnlyBuffer();
    }

    @Override // X.AbstractC21746219wv, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (C21744719wg.LIZ()) {
            try {
                C21744719wg.LIZIZ(this.d);
                return;
            } catch (ReflectiveOperationException unused) {
            }
        }
        this.d = null;
        System.gc();
        System.runFinalization();
    }

    public static AbstractC21746219wv LJFF(File file) {
        if (file.length() < 2147483647L) {
            return new C21746019wt(file);
        }
        return new C21746319ww(file);
    }

    public C21746019wt(File file) throws IOException {
        super(file, false);
        if (this.b <= 2147483647L) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                this.d = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, (int) this.b);
                randomAccessFile.close();
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        }
        throw new IllegalArgumentException("MappedByteSource only supports file sizes up to Integer.MAX_VALUE.");
    }

    @Override // X.AbstractC21746619wz
    public final InputStream LIZLLL(long j, long j2) {
        if (j + j2 <= this.b) {
            final ByteBuffer byteBufferAsReadOnlyBuffer = this.d.slice().asReadOnlyBuffer();
            final int i = (int) j;
            final int i2 = (int) j2;
            return new InputStream(byteBufferAsReadOnlyBuffer, i, i2) { // from class: X.0wKR
                public final ByteBuffer a;
                public final int b;
                public int c;

                @Override // java.io.InputStream
                public final int available() {
                    return this.b - this.c;
                }

                @Override // java.io.InputStream
                public final int read() {
                    int i3 = this.c;
                    if (i3 >= this.b) {
                        return -1;
                    }
                    this.a.position(i3);
                    this.c++;
                    return this.a.get() & 255;
                }

                @Override // java.io.InputStream
                public final long skip(long j3) {
                    if (j3 <= 0) {
                        return 0L;
                    }
                    int i3 = this.b;
                    int i4 = this.c;
                    long j4 = i3 - i4;
                    if (j3 > j4) {
                        this.c = i3;
                        return j4;
                    }
                    this.c = i4 + ((int) j3);
                    return j3;
                }

                {
                    this.a = byteBufferAsReadOnlyBuffer;
                    this.c = i;
                    this.b = i + i2;
                }

                @Override // java.io.InputStream
                public final int read(byte[] bArr, int i3, int i4) {
                    int i5 = this.c;
                    if (i5 >= this.b) {
                        return -1;
                    }
                    this.a.position(i5);
                    int i6 = this.b - this.c;
                    if (i4 > i6) {
                        i4 = i6;
                    }
                    this.a.get(bArr, i3, i4);
                    this.c += i4;
                    return i4;
                }
            };
        }
        throw new IllegalArgumentException("Specified offset and length would read out of the bounds of the mapped byte buffer.");
    }
}
