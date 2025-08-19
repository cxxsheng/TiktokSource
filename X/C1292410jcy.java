package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.RequestBody;

/* renamed from: X.0jcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292410jcy {
    public String LIZ;
    public TypedOutput LIZIZ;
    public RequestBody LIZJ;
    public boolean LIZLLL;

    public final TypedOutput LIZ() {
        RequestBody requestBody = this.LIZJ;
        if (requestBody != null) {
            return Utils.convert(requestBody);
        }
        return this.LIZIZ;
    }

    public C1292410jcy(Request originRequest) {
        Intrinsics.checkNotNullParameter(originRequest, "originRequest");
        String method = originRequest.getMethod();
        if (method != null) {
            this.LIZ = method;
            this.LIZIZ = originRequest.getBody();
            this.LIZJ = originRequest.getRequestBody();
            return;
        }
        throw new NullPointerException("Method must not be null.");
    }

    public final void LIZIZ(TypedOutput typedOutput, String method) {
        TypedOutput typedOutput2;
        Intrinsics.checkNotNullParameter(method, "method");
        if (!StringsKt__StringsKt.isBlank(method)) {
            if (typedOutput != null) {
                typedOutput2 = typedOutput;
                if (!Utils.permitsRequestBody(method)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("method ");
                    sb.append(method);
                    sb.append(" must not have a request body.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                typedOutput2 = typedOutput;
                if (Utils.requiresRequestBody(method)) {
                    FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
                    formUrlEncodedTypedOutput.addField("body", "null");
                    typedOutput2 = formUrlEncodedTypedOutput;
                }
            }
            this.LIZ = method;
            this.LIZIZ = typedOutput2;
            return;
        }
        throw new IllegalArgumentException("method.length() == 0");
    }
}
