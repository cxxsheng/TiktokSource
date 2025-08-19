package X;

import Y.AComparatorS95S0000000_45;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.HttpUrl;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* renamed from: X.1A7E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7E {
    public static final C2178501A7p LJIILLIIL = new ResponseBody() { // from class: X.1A7p
        @Override // com.squareup.okhttp.ResponseBody
        public final long contentLength() {
            return 0L;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final C1250300iX3 contentType() {
            return null;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final BufferedSource source() {
            return new Buffer();
        }
    };
    public final OkHttpClient LIZ;
    public final C1A76 LIZIZ;
    public final Response LIZJ;
    public InterfaceC2178391A7e LIZLLL;
    public long LJ = -1;
    public boolean LJFF;
    public final boolean LJI;
    public final Request LJII;
    public Request LJIIIIZZ;
    public Response LJIIIZ;
    public Response LJIIJ;
    public Sink LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public InterfaceC1293980jfV LJIILJJIL;
    public C2178401A7f LJIILL;

    public final void LIZ() throws IOException {
        InterfaceC2178391A7e interfaceC2178391A7e;
        C1A75 c1a75;
        C1A76 c1a76 = this.LIZIZ;
        synchronized (c1a76.LIZIZ) {
            c1a76.LJFF = true;
            interfaceC2178391A7e = c1a76.LJI;
            c1a75 = c1a76.LIZLLL;
        }
        if (interfaceC2178391A7e != null) {
            interfaceC2178391A7e.cancel();
        } else {
            if (c1a75 == null) {
                return;
            }
            C1292090jcS.LIZLLL(c1a75.LIZIZ);
        }
    }

    public final C1A76 LIZIZ() throws IOException {
        Sink sink = this.LJIIJJI;
        if (sink != null) {
            C1292090jcS.LIZJ(sink);
        }
        Response response = this.LJIIJ;
        if (response != null) {
            C1292090jcS.LIZJ(response.body());
        } else {
            this.LIZIZ.LIZIZ(true, false, true);
        }
        return this.LIZIZ;
    }

    public final Response LIZLLL() throws IOException {
        C1A75 c1a75;
        this.LIZLLL.finishRequest();
        C1A7K c1a7kLIZJ = this.LIZLLL.LIZJ();
        c1a7kLIZJ.LIZ = this.LJIIIIZZ;
        C1A76 c1a76 = this.LIZIZ;
        synchronized (c1a76) {
            c1a75 = c1a76.LIZLLL;
        }
        c1a7kLIZJ.LJ = c1a75.LIZLLL;
        String str = C1A7C.LIZIZ;
        String string = Long.toString(this.LJ);
        C1A7O c1a7o = c1a7kLIZJ.LJFF;
        c1a7o.getClass();
        C1A7O.LJ(str, string);
        c1a7o.LJFF(str);
        c1a7o.LIZJ(str, string);
        String str2 = C1A7C.LIZJ;
        String string2 = Long.toString(System.currentTimeMillis());
        C1A7O c1a7o2 = c1a7kLIZJ.LJFF;
        c1a7o2.getClass();
        C1A7O.LJ(str2, string2);
        c1a7o2.LJFF(str2);
        c1a7o2.LIZJ(str2, string2);
        Response responseLIZ = c1a7kLIZJ.LIZ();
        if (!this.LJIILIIL) {
            C1A7K c1a7kNewBuilder = responseLIZ.newBuilder();
            c1a7kNewBuilder.LJI = this.LIZLLL.LJ(responseLIZ);
            responseLIZ = c1a7kNewBuilder.LIZ();
        }
        if ("close".equalsIgnoreCase(responseLIZ.request().header("Connection")) || "close".equalsIgnoreCase(responseLIZ.header("Connection"))) {
            this.LIZIZ.LIZIZ(true, false, false);
        }
        return responseLIZ;
    }

    public final void LJ() throws IOException {
        Response responseLIZLLL;
        C2178461A7l c2178461A7l;
        String strLIZ;
        Date dateLIZ;
        String strLIZ2;
        Date dateLIZ2;
        if (this.LJIIJ != null) {
            return;
        }
        Request request = this.LJIIIIZZ;
        if (request == null) {
            if (this.LJIIIZ != null) {
                return;
            } else {
                throw new IllegalStateException("call sendRequest() first!");
            }
        }
        if (this.LJIILIIL) {
            this.LIZLLL.LIZLLL(request);
            responseLIZLLL = LIZLLL();
        } else if (!this.LJIIL) {
            new C2178581A7x(this, 0);
            if (this.LIZ.networkInterceptors().size() > 0) {
                C2178581A7x c2178581A7x = new C2178581A7x(this, 1);
                InterfaceC2178601A7z interfaceC2178601A7z = this.LIZ.networkInterceptors().get(0);
                responseLIZLLL = interfaceC2178601A7z.intercept();
                if (c2178581A7x.LIZ == 1) {
                    if (responseLIZLLL == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("network interceptor ");
                        sb.append(interfaceC2178601A7z);
                        sb.append(" returned null");
                        throw new NullPointerException(StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("network interceptor ");
                    sb2.append(interfaceC2178601A7z);
                    sb2.append(" must call proceed() exactly once");
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
            } else {
                this.LIZLLL.LIZLLL(request);
                this.LJIIIIZZ = request;
                if (C2178441A7j.LIZIZ(request.method()) && request.body() != null) {
                    BufferedSink bufferedSinkBuffer = Okio.buffer(this.LIZLLL.LJFF(request, ((C2178511A7q) request.body()).LIZIZ));
                    C2178511A7q c2178511A7q = (C2178511A7q) request.body();
                    bufferedSinkBuffer.write(c2178511A7q.LIZJ, c2178511A7q.LIZLLL, c2178511A7q.LIZIZ);
                    bufferedSinkBuffer.close();
                }
                responseLIZLLL = LIZLLL();
                int iCode = responseLIZLLL.code();
                if ((iCode == 204 || iCode == 205) && responseLIZLLL.body().contentLength() > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("HTTP ");
                    sb3.append(iCode);
                    sb3.append(" had non-zero Content-Length: ");
                    sb3.append(responseLIZLLL.body().contentLength());
                    throw new ProtocolException(StringBuilderCache.release(sb3));
                }
            }
        } else {
            if (this.LJ == -1) {
                AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
                if (C1A7C.LIZ(request.headers()) == -1) {
                    Sink sink = this.LJIIJJI;
                    if (sink instanceof C1A7Z) {
                        long size = ((C1A7Z) sink).c.size();
                        Request.Builder builderNewBuilder = this.LJIIIIZZ.newBuilder();
                        builderNewBuilder.header("Content-Length", Long.toString(size));
                        this.LJIIIIZZ = builderNewBuilder.build();
                    }
                }
                this.LIZLLL.LIZLLL(this.LJIIIIZZ);
            }
            Sink sink2 = this.LJIIJJI;
            if (sink2 != null) {
                sink2.close();
                Sink sink3 = this.LJIIJJI;
                if (sink3 instanceof C1A7Z) {
                    this.LIZLLL.LIZIZ((C1A7Z) sink3);
                }
            }
            responseLIZLLL = LIZLLL();
        }
        C1A7S c1a7sHeaders = responseLIZLLL.headers();
        CookieHandler cookieHandler = this.LIZ.getCookieHandler();
        if (cookieHandler != null) {
            cookieHandler.put(this.LJII.uri(), C1A7C.LIZLLL(c1a7sHeaders));
        }
        Response response = this.LJIIIZ;
        if (response != null) {
            if (responseLIZLLL.code() == 304 || ((strLIZ = response.headers().LIZ("Last-Modified")) != null && (dateLIZ = C1280740jK9.LIZ(strLIZ)) != null && (strLIZ2 = responseLIZLLL.headers().LIZ("Last-Modified")) != null && (dateLIZ2 = C1280740jK9.LIZ(strLIZ2)) != null && dateLIZ2.getTime() < dateLIZ.getTime())) {
                C1A7K c1a7kNewBuilder = this.LJIIIZ.newBuilder();
                c1a7kNewBuilder.LIZ = this.LJII;
                c1a7kNewBuilder.LIZJ(LJIIIZ(this.LIZJ));
                C1A7S c1a7sHeaders2 = this.LJIIIZ.headers();
                C1A7S c1a7sHeaders3 = responseLIZLLL.headers();
                C1A7O c1a7o = new C1A7O();
                int length = c1a7sHeaders2.LIZ.length / 2;
                for (int i = 0; i < length; i++) {
                    String strLIZIZ = c1a7sHeaders2.LIZIZ(i);
                    String strLIZLLL = c1a7sHeaders2.LIZLLL(i);
                    if ((!"Warning".equalsIgnoreCase(strLIZIZ) || !strLIZLLL.startsWith(ProfileManager.VERSION)) && (!C1A7C.LIZIZ(strLIZIZ) || c1a7sHeaders3.LIZ(strLIZIZ) == null)) {
                        c1a7o.LIZ(strLIZIZ, strLIZLLL);
                    }
                }
                int length2 = c1a7sHeaders3.LIZ.length / 2;
                for (int i2 = 0; i2 < length2; i2++) {
                    String strLIZIZ2 = c1a7sHeaders3.LIZIZ(i2);
                    if (!"Content-Length".equalsIgnoreCase(strLIZIZ2) && C1A7C.LIZIZ(strLIZIZ2)) {
                        c1a7o.LIZ(strLIZIZ2, c1a7sHeaders3.LIZLLL(i2));
                    }
                }
                c1a7kNewBuilder.LJFF = new C1A7S(c1a7o).LIZJ();
                Response responseLJIIIZ = LJIIIZ(this.LJIIIZ);
                if (responseLJIIIZ != null) {
                    C1A7K.LIZIZ("cacheResponse", responseLJIIIZ);
                }
                c1a7kNewBuilder.LJIIIIZZ = responseLJIIIZ;
                Response responseLJIIIZ2 = LJIIIZ(responseLIZLLL);
                if (responseLJIIIZ2 != null) {
                    C1A7K.LIZIZ("networkResponse", responseLJIIIZ2);
                }
                c1a7kNewBuilder.LJII = responseLJIIIZ2;
                this.LJIIJ = c1a7kNewBuilder.LIZ();
                responseLIZLLL.body().close();
                this.LIZIZ.LIZIZ(false, true, false);
                C1A79 c1a79 = C1A7B.LIZIZ;
                OkHttpClient okHttpClient = this.LIZ;
                c1a79.getClass();
                C2178571A7w c2178571A7w = (C2178571A7w) okHttpClient.internalCache();
                c2178571A7w.LIZ.trackConditionalCacheHit();
                c2178571A7w.LIZ.update(this.LJIIIZ, LJIIIZ(this.LJIIJ));
                this.LJIIJ = LJIIJ(this.LJIIJ);
                return;
            }
            C1292090jcS.LIZJ(this.LJIIIZ.body());
        }
        C1A7K c1a7kNewBuilder2 = responseLIZLLL.newBuilder();
        c1a7kNewBuilder2.LIZ = this.LJII;
        c1a7kNewBuilder2.LIZJ(LJIIIZ(this.LIZJ));
        Response responseLJIIIZ3 = LJIIIZ(this.LJIIIZ);
        if (responseLJIIIZ3 != null) {
            C1A7K.LIZIZ("cacheResponse", responseLJIIIZ3);
        }
        c1a7kNewBuilder2.LJIIIIZZ = responseLJIIIZ3;
        Response responseLJIIIZ4 = LJIIIZ(responseLIZLLL);
        if (responseLJIIIZ4 != null) {
            C1A7K.LIZIZ("networkResponse", responseLJIIIZ4);
        }
        c1a7kNewBuilder2.LJII = responseLJIIIZ4;
        Response responseLIZ = c1a7kNewBuilder2.LIZ();
        this.LJIIJ = responseLIZ;
        if (LIZJ(responseLIZ)) {
            C1A79 c1a792 = C1A7B.LIZIZ;
            OkHttpClient okHttpClient2 = this.LIZ;
            c1a792.getClass();
            C1A89 c1a89InternalCache = okHttpClient2.internalCache();
            if (c1a89InternalCache != null) {
                if (!C2178401A7f.LIZ(this.LJIIIIZZ, this.LJIIJ)) {
                    if (C2178441A7j.LIZ(this.LJIIIIZZ.method())) {
                        try {
                            ((C2178571A7w) c1a89InternalCache).LIZ.remove(this.LJIIIIZZ);
                        } catch (IOException unused) {
                        }
                    }
                } else {
                    this.LJIILJJIL = ((C2178571A7w) c1a89InternalCache).LIZ.put(LJIIIZ(this.LJIIJ));
                }
            }
            final InterfaceC1293980jfV interfaceC1293980jfV = this.LJIILJJIL;
            Response responseLIZ2 = this.LJIIJ;
            if (interfaceC1293980jfV != null && (c2178461A7l = ((C2178411A7g) interfaceC1293980jfV).LIZLLL) != null) {
                final BufferedSource bufferedSourceSource = responseLIZ2.body().source();
                final BufferedSink bufferedSinkBuffer2 = Okio.buffer(c2178461A7l);
                Source source = new Source() { // from class: X.0jfU
                    public boolean a;

                    @Override // okio.Source
                    public final Timeout timeout() {
                        return bufferedSourceSource.timeout();
                    }

                    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws IOException {
                        if (!this.a) {
                            if (!C1292090jcS.LJIIJ(this, 100, TimeUnit.MILLISECONDS)) {
                                this.a = true;
                                ((C2178411A7g) interfaceC1293980jfV).LIZ();
                            }
                        }
                        bufferedSourceSource.close();
                    }

                    @Override // okio.Source
                    public final long read(Buffer buffer, long j) throws IOException {
                        try {
                            long j2 = bufferedSourceSource.read(buffer, j);
                            if (j2 == -1) {
                                if (!this.a) {
                                    this.a = true;
                                    bufferedSinkBuffer2.close();
                                }
                                return -1L;
                            }
                            buffer.copyTo(bufferedSinkBuffer2.buffer(), buffer.size() - j2, j2);
                            bufferedSinkBuffer2.emitCompleteSegments();
                            return j2;
                        } catch (IOException e) {
                            if (!this.a) {
                                this.a = true;
                                ((C2178411A7g) interfaceC1293980jfV).LIZ();
                            }
                            throw e;
                        }
                    }
                };
                C1A7K c1a7kNewBuilder3 = responseLIZ2.newBuilder();
                c1a7kNewBuilder3.LJI = new C2178451A7k(responseLIZ2.headers(), Okio.buffer(source));
                responseLIZ2 = c1a7kNewBuilder3.LIZ();
            }
            this.LJIIJ = LJIIJ(responseLIZ2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0314  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.squareup.okhttp.Request, com.squareup.okhttp.Response] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1081
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A7E.LJIIIIZZ():void");
    }

    public static Response LJIIIZ(Response response) {
        if (response != null && response.body() != null) {
            C1A7K c1a7kNewBuilder = response.newBuilder();
            c1a7kNewBuilder.LJI = null;
            return c1a7kNewBuilder.LIZ();
        }
        return response;
    }

    public final boolean LJII(HttpUrl httpUrl) {
        HttpUrl httpUrl2 = this.LJII.httpUrl();
        if (httpUrl2.LIZLLL.equals(httpUrl.LIZLLL) && httpUrl2.LJ == httpUrl.LJ && httpUrl2.LIZ.equals(httpUrl.LIZ)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Response response) {
        if (response.request().method().equals("HEAD")) {
            return false;
        }
        int iCode = response.code();
        if (iCode < 100 || (iCode >= 200 && iCode != 204 && iCode != 304)) {
            return true;
        }
        AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
        if (C1A7C.LIZ(response.headers()) == -1 && !"chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1A7E LJFF(com.squareup.okhttp.internal.http.RouteException r10) throws java.io.IOException {
        /*
            r9 = this;
            X.1A76 r1 = r9.LIZIZ
            X.1A75 r0 = r1.LIZLLL
            if (r0 == 0) goto Ld
            java.io.IOException r0 = r10.getLastConnectException()
            r1.LIZ(r0)
        Ld:
            X.1A6E r3 = r1.LIZJ
            r2 = 1
            if (r3 == 0) goto L32
            int r1 = r3.LJI
            java.util.List<java.net.InetSocketAddress> r0 = r3.LJFF
            int r0 = r0.size()
            if (r1 < r0) goto L32
            int r1 = r3.LJ
            java.util.List<java.net.Proxy> r0 = r3.LIZLLL
            int r0 = r0.size()
            if (r1 < r0) goto L32
            java.util.List<X.1A70> r0 = r3.LJII
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L42
        L32:
            java.io.IOException r1 = r10.getLastConnectException()
            boolean r0 = r1 instanceof java.net.ProtocolException
            if (r0 != 0) goto L42
            boolean r0 = r1 instanceof java.io.InterruptedIOException
            if (r0 == 0) goto L47
            boolean r0 = r1 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L43
        L42:
            r2 = 0
        L43:
            r1 = 0
            if (r2 != 0) goto L59
            return r1
        L47:
            boolean r0 = r1 instanceof javax.net.ssl.SSLHandshakeException
            if (r0 == 0) goto L54
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof java.security.cert.CertificateException
            if (r0 == 0) goto L54
            goto L42
        L54:
            boolean r0 = r1 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r0 == 0) goto L43
            goto L42
        L59:
            com.squareup.okhttp.OkHttpClient r0 = r9.LIZ
            boolean r0 = r0.getRetryOnConnectionFailure()
            if (r0 != 0) goto L62
            return r1
        L62:
            X.1A76 r6 = r9.LIZIZ()
            X.1A7E r0 = new X.1A7E
            com.squareup.okhttp.OkHttpClient r1 = r9.LIZ
            com.squareup.okhttp.Request r2 = r9.LJII
            boolean r3 = r9.LJI
            boolean r4 = r9.LJIIL
            boolean r5 = r9.LJIILIIL
            okio.Sink r7 = r9.LJIIJJI
            X.1A7Z r7 = (X.C1A7Z) r7
            com.squareup.okhttp.Response r8 = r9.LIZJ
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A7E.LJFF(com.squareup.okhttp.internal.http.RouteException):X.1A7E");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1A7E LJI(java.io.IOException r10) throws java.io.IOException {
        /*
            r9 = this;
            X.1A76 r2 = r9.LIZIZ
            X.1A75 r0 = r2.LIZLLL
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L13
            int r0 = r0.LJI
            r2.LIZ(r10)
            if (r0 != r1) goto L13
        Lf:
            r1 = 0
            if (r3 != 0) goto L41
            return r1
        L13:
            X.1A6E r2 = r2.LIZJ
            if (r2 == 0) goto L37
            int r1 = r2.LJI
            java.util.List<java.net.InetSocketAddress> r0 = r2.LJFF
            int r0 = r0.size()
            if (r1 < r0) goto L37
            int r1 = r2.LJ
            java.util.List<java.net.Proxy> r0 = r2.LIZLLL
            int r0 = r0.size()
            if (r1 < r0) goto L37
            java.util.List<X.1A70> r0 = r2.LJII
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf
        L37:
            boolean r0 = r10 instanceof java.net.ProtocolException
            if (r0 != 0) goto Lf
            boolean r0 = r10 instanceof java.io.InterruptedIOException
            if (r0 != 0) goto Lf
            r3 = 1
            goto Lf
        L41:
            com.squareup.okhttp.OkHttpClient r0 = r9.LIZ
            boolean r0 = r0.getRetryOnConnectionFailure()
            if (r0 != 0) goto L4a
            return r1
        L4a:
            X.1A76 r6 = r9.LIZIZ()
            X.1A7E r0 = new X.1A7E
            com.squareup.okhttp.OkHttpClient r1 = r9.LIZ
            com.squareup.okhttp.Request r2 = r9.LJII
            boolean r3 = r9.LJI
            boolean r4 = r9.LJIIL
            boolean r5 = r9.LJIILIIL
            com.squareup.okhttp.Response r8 = r9.LIZJ
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A7E.LJI(java.io.IOException):X.1A7E");
    }

    public final Response LJIIJ(Response response) {
        if (!this.LJFF || !"gzip".equalsIgnoreCase(this.LJIIJ.header("Content-Encoding")) || response.body() == null) {
            return response;
        }
        GzipSource gzipSource = new GzipSource(response.body().source());
        C1A7O c1a7oLIZJ = response.headers().LIZJ();
        c1a7oLIZJ.LJFF("Content-Encoding");
        c1a7oLIZJ.LJFF("Content-Length");
        C1A7S c1a7s = new C1A7S(c1a7oLIZJ);
        C1A7K c1a7kNewBuilder = response.newBuilder();
        c1a7kNewBuilder.getClass();
        c1a7kNewBuilder.LJFF = c1a7s.LIZJ();
        c1a7kNewBuilder.LJI = new C2178451A7k(c1a7s, Okio.buffer(gzipSource));
        return c1a7kNewBuilder.LIZ();
    }

    public C1A7E(OkHttpClient okHttpClient, Request request, boolean z, boolean z2, boolean z3, C1A76 c1a76, C1A7Z c1a7z, Response response) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        C21753619y7 certificatePinner;
        C1A76 c1a762 = c1a76;
        this.LIZ = okHttpClient;
        this.LJII = request;
        this.LJI = z;
        this.LJIIL = z2;
        this.LJIILIIL = z3;
        if (c1a762 == null) {
            C1A77 connectionPool = okHttpClient.getConnectionPool();
            if (request.isHttps()) {
                sslSocketFactory = okHttpClient.getSslSocketFactory();
                hostnameVerifier = okHttpClient.getHostnameVerifier();
                certificatePinner = okHttpClient.getCertificatePinner();
            } else {
                sslSocketFactory = null;
                hostnameVerifier = null;
                certificatePinner = null;
            }
            c1a762 = new C1A76(connectionPool, new C2178341A6z(request.httpUrl().LIZLLL, request.httpUrl().LJ, okHttpClient.getDns(), okHttpClient.getSocketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.getAuthenticator(), okHttpClient.getProxy(), okHttpClient.getProtocols(), okHttpClient.getConnectionSpecs(), okHttpClient.getProxySelector()));
        }
        this.LIZIZ = c1a762;
        this.LJIIJJI = c1a7z;
        this.LIZJ = response;
    }
}
