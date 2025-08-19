package cn.ever.cloud.android.config;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NetworkDomain {
    public final String host;
    public final boolean isHttps;

    public final String getHost() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    public NetworkDomain(String host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.isHttps = z;
    }
}
