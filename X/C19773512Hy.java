package X;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.12Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19773512Hy implements Closeable {
    public final RandomAccessFile a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final void LIZ() throws IOException {
        long filePointer = this.a.getFilePointer();
        long j = 4;
        position(filePointer + ((j - (filePointer % j)) & 3));
    }

    public final void position(long j) throws IOException {
        this.a.seek(j);
    }

    public C19773512Hy(File file) {
        this.a = new RandomAccessFile(file, "r");
    }

    public final int LIZIZ(long j) throws IOException {
        position(j);
        return this.a.readInt();
    }
}
