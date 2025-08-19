package cn.ever.cloud.sdk;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcNetworkDomain {
    public final String host;
    public final boolean isHttps;

    private Object[] getObjects() {
        return new Object[]{this.host, Boolean.valueOf(this.isHttps)};
    }

    public final EcNetworkDomain copy(String host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new EcNetworkDomain(host, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcNetworkDomain) {
            return CheckNpe.checkEqual(((EcNetworkDomain) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcNetworkDomain:%s,%s", getObjects());
    }

    public final String getHost() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    public EcNetworkDomain(String host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.isHttps = z;
    }
}
