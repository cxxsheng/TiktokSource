package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;

/* renamed from: X.0j3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270290j3I {
    public static Response LIZ(Interceptor.Chain chain, String str) {
        Response.Builder builder = new Response.Builder();
        builder.request(chain.request());
        builder.protocol(Protocol.HTTP_2);
        builder.message(str);
        builder.code(CameraPositionSearchWaitTime.DEFAULT);
        final MediaType mediaType = MediaType.parse("text/plain; charset=utf-8");
        builder.body(new ResponseBody(mediaType) { // from class: X.0j3J
            public final MediaType a;
            public final long b = 0;

            @Override // okhttp3.ResponseBody
            public final long contentLength() {
                return this.b;
            }

            @Override // okhttp3.ResponseBody
            public final MediaType contentType() {
                return this.a;
            }

            @Override // okhttp3.ResponseBody
            public final BufferedSource source() {
                return new Buffer();
            }

            {
                this.a = mediaType;
            }
        });
        return builder.build();
    }
}
