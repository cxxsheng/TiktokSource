package X;

import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* renamed from: X.1A7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2178381A7d extends ResponseBody {
    public final C2178431A7i a;
    public final BufferedSource b;
    public final String c;
    public final String d;

    @Override // com.squareup.okhttp.ResponseBody
    public final BufferedSource source() {
        return this.b;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public final long contentLength() {
        try {
            String str = this.d;
            if (str == null) {
                return -1L;
            }
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // com.squareup.okhttp.ResponseBody
    public final C1250300iX3 contentType() {
        String str = this.c;
        if (str != null) {
            return C1250300iX3.LIZ(str);
        }
        return null;
    }

    public C2178381A7d(final C2178431A7i c2178431A7i, String str, String str2) {
        this.a = c2178431A7i;
        this.c = str;
        this.d = str2;
        final Source source = c2178431A7i.c[1];
        this.b = Okio.buffer(new ForwardingSource(source) { // from class: X.1A7r
            @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                c2178431A7i.close();
                super.close();
            }
        });
    }
}
