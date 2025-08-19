package cn.ever.cloud.network.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ApiBundle {
    public final String baseUrl;
    public final String sourceFrom;

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
    }

    public ApiBundle(String domain, boolean z, String sourceFrom) {
        String str;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        this.sourceFrom = sourceFrom;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "https://";
        } else {
            str = "http://";
        }
        sb.append(str);
        sb.append(domain);
        this.baseUrl = StringBuilderCache.release(sb);
    }
}
