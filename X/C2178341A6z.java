package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import com.squareup.okhttp.Protocol;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: X.1A6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178341A6z {
    public final HttpUrl LIZ;
    public final C1A81 LIZIZ;
    public final SocketFactory LIZJ;
    public final C1A71 LIZLLL;
    public final List<Protocol> LJ;
    public final List<C2395101Iif> LJFF;
    public final ProxySelector LJI;
    public final Proxy LJII;
    public final SSLSocketFactory LJIIIIZZ;
    public final HostnameVerifier LJIIIZ;
    public final C21753619y7 LJIIJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4 = (((((((((((527 + this.LIZ.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Proxy proxy = this.LJII;
        int iHashCode5 = 0;
        if (proxy != null) {
            iHashCode = proxy.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode4 + iHashCode) * 31;
        SSLSocketFactory sSLSocketFactory = this.LJIIIIZZ;
        if (sSLSocketFactory != null) {
            iHashCode2 = sSLSocketFactory.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        HostnameVerifier hostnameVerifier = this.LJIIIZ;
        if (hostnameVerifier != null) {
            iHashCode3 = hostnameVerifier.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        C21753619y7 c21753619y7 = this.LJIIJ;
        if (c21753619y7 != null) {
            iHashCode5 = c21753619y7.hashCode();
        }
        return i3 + iHashCode5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2178341A6z)) {
            return false;
        }
        C2178341A6z c2178341A6z = (C2178341A6z) obj;
        if (!this.LIZ.equals(c2178341A6z.LIZ) || !this.LIZIZ.equals(c2178341A6z.LIZIZ) || !this.LIZLLL.equals(c2178341A6z.LIZLLL) || !this.LJ.equals(c2178341A6z.LJ) || !this.LJFF.equals(c2178341A6z.LJFF) || !this.LJI.equals(c2178341A6z.LJI) || !C1292090jcS.LJ(this.LJII, c2178341A6z.LJII) || !C1292090jcS.LJ(this.LJIIIIZZ, c2178341A6z.LJIIIIZZ) || !C1292090jcS.LJ(this.LJIIIZ, c2178341A6z.LJIIIZ) || !C1292090jcS.LJ(this.LJIIJ, c2178341A6z.LJIIJ)) {
            return false;
        }
        return true;
    }

    public C2178341A6z(String str, int i, C1A81 c1a81, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C21753619y7 c21753619y7, C1A71 c1a71, Proxy proxy, List<Protocol> list, List<C2395101Iif> list2, ProxySelector proxySelector) {
        String str2;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        if (sSLSocketFactory != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        if (str2.equalsIgnoreCase("http")) {
            builder.LIZ = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            builder.LIZ = "https";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected scheme: ");
            sb.append(str2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (str != null) {
            String strLIZIZ = HttpUrl.Builder.LIZIZ(str, 0, str.length());
            if (strLIZIZ != null) {
                builder.LIZLLL = strLIZIZ;
                if (i > 0 && i <= 65535) {
                    builder.LJ = i;
                    this.LIZ = builder.LIZ();
                    if (c1a81 != null) {
                        this.LIZIZ = c1a81;
                        if (socketFactory != null) {
                            this.LIZJ = socketFactory;
                            if (c1a71 != null) {
                                this.LIZLLL = c1a71;
                                if (list != null) {
                                    this.LJ = C1292090jcS.LJI(list);
                                    if (list2 != null) {
                                        this.LJFF = C1292090jcS.LJI(list2);
                                        if (proxySelector != null) {
                                            this.LJI = proxySelector;
                                            this.LJII = proxy;
                                            this.LJIIIIZZ = sSLSocketFactory;
                                            this.LJIIIZ = hostnameVerifier;
                                            this.LJIIJ = c21753619y7;
                                            return;
                                        }
                                        throw new IllegalArgumentException("proxySelector == null");
                                    }
                                    throw new IllegalArgumentException("connectionSpecs == null");
                                }
                                throw new IllegalArgumentException("protocols == null");
                            }
                            throw new IllegalArgumentException("authenticator == null");
                        }
                        throw new IllegalArgumentException("socketFactory == null");
                    }
                    throw new IllegalArgumentException("dns == null");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unexpected port: ");
                sb2.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unexpected host: ");
            sb3.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        throw new IllegalArgumentException("host == null");
    }
}
