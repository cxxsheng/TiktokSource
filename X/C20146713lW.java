package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: X.13lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20146713lW implements Closeable {
    public final C20146813lX a;
    public final int b;
    public final List<C20146213lR> c;
    public final SsResponse<?> d;
    public final Response e;

    public final String LIZJ() {
        if (this.d != null) {
            return "HTTP/1.1";
        }
        return this.e.protocol().toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStreamIn;
        SsResponse<?> ssResponse = this.d;
        if (ssResponse != null) {
            TypedInput body = ssResponse.raw().getBody();
            if (body != null && (inputStreamIn = body.in()) != null) {
                inputStreamIn.close();
                return;
            }
            return;
        }
        Response response = this.e;
        if (response == null) {
            return;
        }
        response.close();
    }

    public final InputStream LIZ() {
        SsResponse<?> ssResponse = this.d;
        if (ssResponse != null) {
            TypedInput body = ssResponse.raw().getBody();
            if (body == null) {
                return null;
            }
            try {
                return body.in();
            } catch (IOException unused) {
                return null;
            }
        }
        ResponseBody responseBodyBody = this.e.body();
        if (responseBodyBody == null) {
            return null;
        }
        return responseBodyBody.byteStream();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpResponse{request=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", headers=");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ(String str, String str2) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C20146213lR c20146213lR = (C20146213lR) it.next();
            if (c20146213lR.LIZ.equalsIgnoreCase(str)) {
                return c20146213lR.LIZIZ;
            }
        }
        return str2;
    }

    public C20146713lW(Response response, C20146813lX c20146813lX) {
        this.c = new ArrayList();
        this.a = c20146813lX;
        this.e = response;
        this.d = null;
        this.b = response.code();
        Headers headers = response.headers();
        if (headers != null) {
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                if (headers.name(i).length() != 0 && headers.value(i).length() != 0) {
                    this.c.add(new C20146213lR(headers.name(i), headers.value(i)));
                }
            }
        }
    }

    public C20146713lW(SsResponse<?> ssResponse, C20146813lX c20146813lX) {
        this.c = new ArrayList();
        this.a = c20146813lX;
        this.d = ssResponse;
        this.e = null;
        this.b = ssResponse.code();
        List<Header> headers = ssResponse.raw().getHeaders();
        if (headers != null) {
            for (Header header : headers) {
                if (header.getName().length() != 0 && header.getValue().length() != 0) {
                    this.c.add(new C20146213lR(header.getName(), header.getValue()));
                }
            }
        }
    }
}
