package X;

import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* renamed from: X.1A75, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A75 {
    public static SSLSocketFactory LJIIL;
    public static InterfaceC21753019y1 LJIILIIL;
    public final C1A70 LIZ;
    public Socket LIZIZ;
    public Socket LIZJ;
    public C1A15 LIZLLL;
    public Protocol LJ;
    public volatile C1A8G LJFF;
    public int LJI;
    public BufferedSource LJII;
    public BufferedSink LJIIIIZZ;
    public boolean LJIIJ;
    public final List<Reference<C1A76>> LJIIIZ = new ArrayList();
    public long LJIIJJI = Long.MAX_VALUE;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Connection{");
        sb.append(this.LIZ.LIZ.LIZ.LIZLLL);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.LIZ.LIZ.LIZ.LJ);
        sb.append(", proxy=");
        sb.append(this.LIZ.LIZIZ);
        sb.append(" hostAddress=");
        sb.append(this.LIZ.LIZJ);
        sb.append(" cipherSuite=");
        C1A15 c1a15 = this.LIZLLL;
        if (c1a15 != null) {
            str = c1a15.LIZ;
        } else {
            str = "none";
        }
        sb.append(str);
        sb.append(" protocol=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1A75(C1A70 c1a70) {
        this.LIZ = c1a70;
    }

    public static synchronized InterfaceC21753019y1 LIZIZ(SSLSocketFactory sSLSocketFactory) {
        if (sSLSocketFactory != LJIIL) {
            C21753219y3 c21753219y3 = C21753219y3.LIZ;
            LJIILIIL = c21753219y3.LJI(c21753219y3.LJFF(sSLSocketFactory));
            LJIIL = sSLSocketFactory;
        }
        return LJIILIIL;
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [X.19y0] */
    public final void LIZ(int i, int i2, int i3, C1A78 c1a78) throws Throwable {
        boolean z;
        SSLSocket sSLSocket;
        Protocol protocol;
        this.LIZIZ.setSoTimeout(i2);
        try {
            C21753219y3.LIZ.LIZJ(this.LIZIZ, this.LIZ.LIZJ, i);
            this.LJII = Okio.buffer(Okio.source(this.LIZIZ));
            this.LJIIIIZZ = Okio.buffer(Okio.sink(this.LIZIZ));
            C1A70 c1a70 = this.LIZ;
            if (c1a70.LIZ.LJIIIIZZ != null) {
                if (c1a70.LIZIZ.type() == Proxy.Type.HTTP) {
                    z = true;
                } else {
                    z = false;
                }
                String strLIZLLL = null;
                if (z) {
                    Request.Builder builder = new Request.Builder();
                    builder.url(this.LIZ.LIZ.LIZ);
                    builder.header("Host", C1292090jcS.LJFF(this.LIZ.LIZ.LIZ));
                    builder.header("Proxy-Connection", "Keep-Alive");
                    builder.header("User-Agent", "okhttp/2.7.5");
                    Request requestBuild = builder.build();
                    HttpUrl httpUrl = requestBuild.httpUrl();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CONNECT ");
                    sb.append(httpUrl.LIZLLL);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(httpUrl.LJ);
                    sb.append(" HTTP/1.1");
                    String strRelease = StringBuilderCache.release(sb);
                    do {
                        BufferedSource bufferedSource = this.LJII;
                        C1A7F c1a7f = new C1A7F(null, bufferedSource, this.LJIIIIZZ);
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        bufferedSource.timeout().timeout(i2, timeUnit);
                        this.LJIIIIZZ.timeout().timeout(i3, timeUnit);
                        c1a7f.LJIIIZ(requestBuild.headers(), strRelease);
                        c1a7f.finishRequest();
                        C1A7K c1a7kLJIIIIZZ = c1a7f.LJIIIIZZ();
                        c1a7kLJIIIIZZ.LIZ = requestBuild;
                        Response responseLIZ = c1a7kLJIIIIZZ.LIZ();
                        AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
                        long jLIZ = C1A7C.LIZ(responseLIZ.headers());
                        if (jLIZ == -1) {
                            jLIZ = 0;
                        }
                        C1A7P c1a7pLJI = c1a7f.LJI(jLIZ);
                        C1292090jcS.LJIIJ(c1a7pLJI, UserPublishActiveness.INVALID_VALUE, timeUnit);
                        c1a7pLJI.close();
                        int iCode = responseLIZ.code();
                        if (iCode != 200) {
                            if (iCode == 407) {
                                C1A70 c1a702 = this.LIZ;
                                requestBuild = C1A7C.LIZJ(c1a702.LIZ.LIZLLL, responseLIZ, c1a702.LIZIZ);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Unexpected response code for CONNECT: ");
                                sb2.append(responseLIZ.code());
                                throw new IOException(StringBuilderCache.release(sb2));
                            }
                        } else if (!this.LJII.buffer().exhausted() || !this.LJIIIIZZ.buffer().exhausted()) {
                            throw new IOException("TLS tunnel buffered too many bytes!");
                        }
                    } while (requestBuild != null);
                    throw new IOException("Failed to authenticate with proxy");
                }
                C2178341A6z c2178341A6z = this.LIZ.LIZ;
                SSLSocketFactory sSLSocketFactory = c2178341A6z.LJIIIIZZ;
                try {
                    try {
                        Socket socket = this.LIZIZ;
                        HttpUrl httpUrl2 = c2178341A6z.LIZ;
                        sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, httpUrl2.LIZLLL, httpUrl2.LJ, true);
                    } catch (Throwable th) {
                        th = th;
                        sSLSocket = null;
                    }
                } catch (AssertionError e) {
                    e = e;
                }
                try {
                    C2395101Iif c2395101IifLIZ = c1a78.LIZ(sSLSocket);
                    if (c2395101IifLIZ.LIZIZ) {
                        C21753219y3.LIZ.LIZIZ(sSLSocket, c2178341A6z.LIZ.LIZLLL, c2178341A6z.LJ);
                    }
                    sSLSocket.startHandshake();
                    C1A15 c1a15LIZ = C1A15.LIZ(sSLSocket.getSession());
                    if (c2178341A6z.LJIIIZ.verify(c2178341A6z.LIZ.LIZLLL, sSLSocket.getSession())) {
                        if (c2178341A6z.LJIIJ != C21753619y7.LIZIZ) {
                            final InterfaceC21753019y1 interfaceC21753019y1LIZIZ = LIZIZ(c2178341A6z.LJIIIIZZ);
                            c2178341A6z.LJIIJ.LIZ(c2178341A6z.LIZ.LIZLLL, new Object(interfaceC21753019y1LIZIZ) { // from class: X.19y0
                                public final InterfaceC21753019y1 LIZ;

                                {
                                    this.LIZ = interfaceC21753019y1LIZIZ;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
                                /* JADX WARN: Removed duplicated region for block: B:44:0x0055 A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:48:0x0083 A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:51:? A[LOOP:1: B:21:0x005c->B:51:?, LOOP_END, SYNTHETIC] */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.util.List<java.security.cert.Certificate> LIZ(java.util.List<java.security.cert.Certificate> r10) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException, java.security.cert.CertificateException, java.security.NoSuchProviderException, javax.net.ssl.SSLPeerUnverifiedException {
                                    /*
                                        r9 = this;
                                        java.util.ArrayDeque r5 = new java.util.ArrayDeque
                                        r5.<init>(r10)
                                        java.util.ArrayList r4 = new java.util.ArrayList
                                        r4.<init>()
                                        java.lang.Object r0 = r5.removeFirst()
                                        r4.add(r0)
                                        r6 = 0
                                        r8 = 0
                                    L13:
                                        r0 = 9
                                        if (r6 >= r0) goto La5
                                        int r0 = r4.size()
                                        r1 = 1
                                        int r0 = r0 - r1
                                        java.lang.Object r7 = r4.get(r0)
                                        java.security.cert.X509Certificate r7 = (java.security.cert.X509Certificate) r7
                                        X.19y1 r0 = r9.LIZ
                                        java.security.cert.X509Certificate r2 = r0.findByIssuerAndSignature(r7)
                                        if (r2 == 0) goto L58
                                        int r0 = r4.size()
                                        if (r0 > r1) goto L37
                                        boolean r0 = r7.equals(r2)
                                        if (r0 != 0) goto L3a
                                    L37:
                                        r4.add(r2)
                                    L3a:
                                        java.security.Principal r1 = r2.getIssuerDN()
                                        java.security.Principal r0 = r2.getSubjectDN()
                                        boolean r0 = r1.equals(r0)
                                        if (r0 == 0) goto L50
                                        java.security.PublicKey r0 = r2.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L50
                                        r2.verify(r0)     // Catch: java.security.GeneralSecurityException -> L50
                                        goto L52
                                    L50:
                                        r0 = 0
                                        goto L53
                                    L52:
                                        r0 = 1
                                    L53:
                                        if (r0 == 0) goto L56
                                        return r4
                                    L56:
                                        r8 = 1
                                        goto L89
                                    L58:
                                        java.util.Iterator r3 = r5.iterator()
                                    L5c:
                                        boolean r0 = r3.hasNext()
                                        if (r0 == 0) goto L8c
                                        java.lang.Object r2 = r3.next()
                                        java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
                                        java.security.Principal r1 = r7.getIssuerDN()
                                        java.security.Principal r0 = r2.getSubjectDN()
                                        boolean r0 = r1.equals(r0)
                                        if (r0 == 0) goto L7e
                                        java.security.PublicKey r0 = r2.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L7e
                                        r7.verify(r0)     // Catch: java.security.GeneralSecurityException -> L7e
                                        goto L80
                                    L7e:
                                        r0 = 0
                                        goto L81
                                    L80:
                                        r0 = 1
                                    L81:
                                        if (r0 == 0) goto L5c
                                        r3.remove()
                                        r4.add(r2)
                                    L89:
                                        int r6 = r6 + 1
                                        goto L13
                                    L8c:
                                        if (r8 == 0) goto L8f
                                        return r4
                                    L8f:
                                        javax.net.ssl.SSLPeerUnverifiedException r2 = new javax.net.ssl.SSLPeerUnverifiedException
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "Failed to find a trusted cert that signed "
                                        r1.append(r0)
                                        r1.append(r7)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        r2.<init>(r0)
                                        throw r2
                                    La5:
                                        javax.net.ssl.SSLPeerUnverifiedException r2 = new javax.net.ssl.SSLPeerUnverifiedException
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = "Certificate chain too long: "
                                        r1.append(r0)
                                        r1.append(r4)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        r2.<init>(r0)
                                        throw r2
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C21752919y0.LIZ(java.util.List):java.util.List");
                                }
                            }.LIZ(c1a15LIZ.LIZIZ));
                        }
                        if (c2395101IifLIZ.LIZIZ) {
                            strLIZLLL = C21753219y3.LIZ.LIZLLL(sSLSocket);
                        }
                        this.LIZJ = sSLSocket;
                        this.LJII = Okio.buffer(Okio.source(sSLSocket));
                        this.LJIIIIZZ = Okio.buffer(Okio.sink(this.LIZJ));
                        this.LIZLLL = c1a15LIZ;
                        if (strLIZLLL == null) {
                            protocol = Protocol.HTTP_1_1;
                        } else {
                            protocol = Protocol.get(strLIZLLL);
                        }
                        this.LJ = protocol;
                        C21753219y3.LIZ.LIZ(sSLSocket);
                    } else {
                        X509Certificate x509Certificate = (X509Certificate) c1a15LIZ.LIZIZ.get(0);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Hostname ");
                        sb3.append(c2178341A6z.LIZ.LIZLLL);
                        sb3.append(" not verified:");
                        sb3.append("\n    certificate: ");
                        sb3.append(C21753619y7.LIZIZ(x509Certificate));
                        sb3.append("\n    DN: ");
                        sb3.append(x509Certificate.getSubjectDN().getName());
                        sb3.append("\n    subjectAltNames: ");
                        sb3.append(C460330Hue.LIZ(x509Certificate));
                        throw new SSLPeerUnverifiedException(StringBuilderCache.release(sb3));
                    }
                } catch (AssertionError e2) {
                    e = e2;
                    if (C1292090jcS.LJIIIZ(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    if (sSLSocket != null) {
                        C21753219y3.LIZ.LIZ(sSLSocket);
                    }
                    C1292090jcS.LIZLLL(sSLSocket);
                    throw th;
                }
            } else {
                this.LJ = Protocol.HTTP_1_1;
                this.LIZJ = this.LIZIZ;
            }
            Protocol protocol2 = this.LJ;
            if (protocol2 == Protocol.SPDY_3 || protocol2 == Protocol.HTTP_2) {
                this.LIZJ.setSoTimeout(0);
                C1A8L c1a8l = new C1A8L();
                Socket socket2 = this.LIZJ;
                String str = this.LIZ.LIZ.LIZ.LIZLLL;
                BufferedSource bufferedSource2 = this.LJII;
                BufferedSink bufferedSink = this.LJIIIIZZ;
                c1a8l.LIZ = socket2;
                c1a8l.LIZIZ = str;
                c1a8l.LIZJ = bufferedSource2;
                c1a8l.LIZLLL = bufferedSink;
                c1a8l.LJFF = this.LJ;
                C1A8G c1a8g = new C1A8G(c1a8l);
                c1a8g.r.connectionPreface();
                c1a8g.r.LJJIJIIJIL(c1a8g.f4558m);
                if (c1a8g.f4558m.LIZIZ() != 65536) {
                    c1a8g.r.windowUpdate(0, r1 - LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                }
                this.LJFF = c1a8g;
            }
        } catch (ConnectException unused) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Failed to connect to ");
            sb4.append(this.LIZ.LIZJ);
            throw new ConnectException(StringBuilderCache.release(sb4));
        }
    }
}
