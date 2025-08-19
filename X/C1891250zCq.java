package X;

import com.GlobalProxyLancet;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.0zCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891250zCq extends AbstractC1888610z8a<FetchState> {
    public final int LIZ;
    public final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3);

    public C1891250zCq(int i) {
        this.LIZ = i;
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public FetchState createFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        return new FetchState(consumer, producerContext);
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public void fetch(final FetchState fetchState, final NetworkFetcher.Callback callback) {
        final Future<?> futureSubmit = this.LIZIZ.submit(new Runnable() { // from class: X.0zCr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                HttpURLConnection httpURLConnectionLIZ;
                C1891250zCq c1891250zCq = this.c;
                FetchState fetchState2 = fetchState;
                NetworkFetcher.Callback callback2 = callback;
                c1891250zCq.getClass();
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
                try {
                    httpURLConnectionLIZ = c1891250zCq.LIZ(5, fetchState2.getUri());
                } catch (IOException e) {
                    e = e;
                    httpURLConnectionLIZ = null;
                } catch (Throwable th) {
                    throw th;
                }
                if (httpURLConnectionLIZ != null) {
                    try {
                        try {
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnectionLIZ);
                            callback2.onResponse(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream, -1);
                            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                try {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (httpURLConnectionLIZ == null) {
                                return;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            callback2.onFailure(e);
                            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                                try {
                                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (httpURLConnectionLIZ == null) {
                                return;
                            }
                            httpURLConnectionLIZ.disconnect();
                        }
                        httpURLConnectionLIZ.disconnect();
                    } finally {
                    }
                }
            }
        });
        fetchState.getContext().addCallbacks(new C1887250z6O() { // from class: X.0zCs
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                if (futureSubmit.cancel(false)) {
                    callback.onCancellation();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.net.HttpURLConnection LIZ(int r8, android.net.Uri r9) throws java.io.IOException {
        /*
            r7 = this;
            java.net.URL r0 = com.facebook.common.util.UriUtil.uriToUrl(r9)
            java.net.URLConnection r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r0)
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1
            int r0 = r7.LIZ
            r1.setConnectTimeout(r0)
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r1)
            r0 = 200(0xc8, float:2.8E-43)
            r6 = 0
            r3 = 1
            if (r5 < r0) goto L29
            r0 = 300(0x12c, float:4.2E-43)
            if (r5 >= r0) goto L1e
            return r1
        L1e:
            r0 = 307(0x133, float:4.3E-43)
            if (r5 == r0) goto L56
            r0 = 308(0x134, float:4.32E-43)
            if (r5 == r0) goto L56
            switch(r5) {
                case 300: goto L56;
                case 301: goto L56;
                case 302: goto L56;
                case 303: goto L56;
                default: goto L29;
            }
        L29:
            r0 = 0
        L2a:
            r4 = 2
            if (r0 == 0) goto L8b
            java.lang.String r0 = "Location"
            java.lang.String r0 = r1.getHeaderField(r0)
            r1.disconnect()
            if (r0 != 0) goto L51
            r2 = 0
        L39:
            java.lang.String r1 = r9.getScheme()
            if (r8 <= 0) goto L58
            if (r2 == 0) goto L72
            java.lang.String r0 = r2.getScheme()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L72
            int r8 = r8 - r3
            java.net.HttpURLConnection r0 = r7.LIZ(r8, r2)
            return r0
        L51:
            android.net.Uri r2 = android.net.Uri.parse(r0)
            goto L39
        L56:
            r0 = 1
            goto L2a
        L58:
            if (r8 != 0) goto L72
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r0 = r9.toString()
            r2[r6] = r0
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "URL %s follows too many redirects"
            java.lang.String r1 = java.lang.String.format(r1, r0, r2)
        L6c:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r1)
            throw r0
        L72:
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r0 = r9.toString()
            r2[r6] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2[r3] = r0
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "URL %s returned %d without a valid redirect"
            java.lang.String r1 = java.lang.String.format(r1, r0, r2)
            goto L6c
        L8b:
            r1.disconnect()
            java.io.IOException r2 = new java.io.IOException
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = r9.toString()
            r1[r6] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1[r3] = r0
            java.lang.String r0 = "Image URL %s returned HTTP code %d"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891250zCq.LIZ(int, android.net.Uri):java.net.HttpURLConnection");
    }
}
