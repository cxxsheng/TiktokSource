package anet.channel.entity;

import anet.channel.strategy.IConnStrategy;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class a {
    public final IConnStrategy a;
    public int b;
    public int c;
    public final String d;
    public final String e;

    public String f() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public String a() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy != null) {
            return iConnStrategy.getIp();
        }
        return null;
    }

    public int b() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy != null) {
            return iConnStrategy.getPort();
        }
        return 0;
    }

    public ConnType c() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy != null) {
            return ConnType.valueOf(iConnStrategy.getProtocol());
        }
        return ConnType.HTTP;
    }

    public int g() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy != null) {
            return iConnStrategy.getHeartbeat();
        }
        return 45000;
    }

    public int d() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy == null || iConnStrategy.getConnectionTimeout() == 0) {
            return 20000;
        }
        return this.a.getConnectionTimeout();
    }

    public int e() {
        IConnStrategy iConnStrategy = this.a;
        if (iConnStrategy == null || iConnStrategy.getReadTimeout() == 0) {
            return 20000;
        }
        return this.a.getReadTimeout();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnInfo [ip=");
        sb.append(a());
        sb.append(",port=");
        sb.append(b());
        sb.append(",type=");
        sb.append(c());
        sb.append(",hb");
        sb.append(g());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public a(String str, String str2, IConnStrategy iConnStrategy) {
        this.a = iConnStrategy;
        this.d = str;
        this.e = str2;
    }
}
