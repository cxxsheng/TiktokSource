package X;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294440jgF implements Closeable {
    public final InputStream[] a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        for (InputStream inputStream : this.a) {
            C1294410jgC.LIZ(inputStream);
        }
    }

    public C1294440jgF(InputStream[] inputStreamArr) {
        this.a = inputStreamArr;
    }
}
