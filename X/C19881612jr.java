package X;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

/* renamed from: X.12jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19881612jr extends ResponseBody {
    public final ResponseBody a;
    public final BufferedSource b;
    public IOException c;

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        return this.b;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.a.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        return this.a.contentType();
    }

    public C19881612jr(ResponseBody responseBody) {
        this.a = responseBody;
        final BufferedSource bufferedSourceSource = responseBody.source();
        this.b = Okio.buffer(new ForwardingSource(bufferedSourceSource) { // from class: X.12js
            @Override // okio.ForwardingSource, okio.Source
            public final long read(Buffer buffer, long j) throws IOException {
                try {
                    return super.read(buffer, j);
                } catch (IOException e) {
                    this.a.c = e;
                    throw e;
                }
            }
        });
    }
}
