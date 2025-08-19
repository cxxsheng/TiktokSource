package X;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294400jgB implements Closeable {
    public final InputStream[] a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        for (InputStream inputStream : this.a) {
            C1294360jg7.LIZIZ(inputStream);
        }
    }

    public C1294400jgB(InputStream[] inputStreamArr) {
        this.a = inputStreamArr;
    }
}
