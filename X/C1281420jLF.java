package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* renamed from: X.0jLF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281420jLF extends RequestBody {
    public final Map<String, String> LIZ;
    public final MediaType LIZIZ;
    public final String LIZJ;

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.LIZIZ;
    }

    public final String toString() {
        return this.LIZJ;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        Intrinsics.checkNotNullExpressionValue(this.LIZJ.getBytes(Charsets.UTF_8), "getBytes(...)");
        return r1.length;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        byte[] bytes = this.LIZJ.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sink.write(bytes, 0, bytes.length);
    }

    public C1281420jLF(Map<String, String> params, MediaType mediaType, String content) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = params;
        this.LIZIZ = mediaType;
        this.LIZJ = content;
    }
}
