package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;

/* renamed from: X.1A7K, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A7K {
    public Request LIZ;
    public Protocol LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public C1A15 LJ;
    public C1A7O LJFF;
    public ResponseBody LJI;
    public Response LJII;
    public Response LJIIIIZZ;
    public Response LJIIIZ;

    public C1A7K() {
        this.LIZJ = -1;
        this.LJFF = new C1A7O();
    }

    public final Response LIZ() {
        if (this.LIZ != null) {
            if (this.LIZIZ != null) {
                if (this.LIZJ >= 0) {
                    return new Response(this);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code < 0: ");
                sb.append(this.LIZJ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            throw new IllegalStateException("protocol == null");
        }
        throw new IllegalStateException("request == null");
    }

    public final void LIZJ(Response response) {
        if (response != null && response.body != null) {
            throw new IllegalArgumentException("priorResponse.body != null");
        }
        this.LJIIIZ = response;
    }

    public C1A7K(Response response) {
        this.LIZJ = -1;
        this.LIZ = response.request;
        this.LIZIZ = response.protocol;
        this.LIZJ = response.code;
        this.LIZLLL = response.message;
        this.LJ = response.handshake;
        this.LJFF = response.headers.LIZJ();
        this.LJI = response.body;
        this.LJII = response.networkResponse;
        this.LJIIIIZZ = response.cacheResponse;
        this.LJIIIZ = response.priorResponse;
    }

    public static void LIZIZ(String str, Response response) {
        if (response.body == null) {
            if (response.networkResponse == null) {
                if (response.cacheResponse == null) {
                    if (response.priorResponse == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".priorResponse != null");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(".cacheResponse != null");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(".networkResponse != null");
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append(".body != null");
        throw new IllegalArgumentException(StringBuilderCache.release(sb4));
    }
}
