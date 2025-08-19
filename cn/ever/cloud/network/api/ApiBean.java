package cn.ever.cloud.network.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ApiBean<REQ, RESP> {
    public final String methodName;
    public final Class<REQ> request;
    public final Class<RESP> response;
    public final String version;

    public final String getMethodName() {
        return this.methodName;
    }

    public final Class<REQ> getRequest() {
        return this.request;
    }

    public final Class<RESP> getResponse() {
        return this.response;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getPath() {
        String str = this.version;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.version);
            sb.append('/');
            sb.append(this.methodName);
            return StringBuilderCache.release(sb);
        }
        return this.methodName;
    }

    public ApiBean(String str, String methodName, Class<REQ> request, Class<RESP> response) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.version = str;
        this.methodName = methodName;
        this.request = request;
        this.response = response;
    }
}
