package X;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* renamed from: X.0jfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294230jfu implements Closeable {
    public final InputStream[] a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.a) {
            C1294300jg1.LIZIZ(inputStream);
        }
    }

    public final String LIZ() throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(this.a[0], C1294300jg1.n);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    return stringWriter.toString();
                }
            }
        } finally {
            inputStreamReader.close();
        }
    }

    public C1294230jfu(InputStream[] inputStreamArr) {
        this.a = inputStreamArr;
    }
}
