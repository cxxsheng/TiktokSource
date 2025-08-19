package X;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* renamed from: X.1A70, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A70 {
    public final C2178341A6z LIZ;
    public final Proxy LIZIZ;
    public final InetSocketAddress LIZJ;

    public final int hashCode() {
        return ((((527 + this.LIZ.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1A70)) {
            return false;
        }
        C1A70 c1a70 = (C1A70) obj;
        if (!this.LIZ.equals(c1a70.LIZ) || !this.LIZIZ.equals(c1a70.LIZIZ) || !this.LIZJ.equals(c1a70.LIZJ)) {
            return false;
        }
        return true;
    }

    public C1A70(C2178341A6z c2178341A6z, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c2178341A6z != null) {
            if (proxy != null) {
                if (inetSocketAddress != null) {
                    this.LIZ = c2178341A6z;
                    this.LIZIZ = proxy;
                    this.LIZJ = inetSocketAddress;
                    return;
                }
                throw new NullPointerException("inetSocketAddress == null");
            }
            throw new NullPointerException("proxy == null");
        }
        throw new NullPointerException("address == null");
    }
}
