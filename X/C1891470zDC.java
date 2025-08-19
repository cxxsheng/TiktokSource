package X;

import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.image.FrescoDomainLRUCache;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestUrlSortOpt;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONException;

/* renamed from: X.0zDC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891470zDC implements ExpandCallback<TypedInput> {
    public HttpRequestInfo a;
    public long b = -1;
    public final /* synthetic */ C1891210zCm c;
    public final /* synthetic */ InterfaceC1888650z8e d;
    public final /* synthetic */ C1891460zDB e;

    @Override // com.bytedance.retrofit2.ExpandCallback
    public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<TypedInput> call, Throwable th) {
        boolean z;
        Exception exc;
        boolean z2 = false;
        if ((th instanceof CronetIOException) && ((CronetIOException) th).getStatusCode() == 403) {
            z = true;
        } else {
            z = false;
        }
        Object obj = this.c.LJIIJJI;
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.contains("%%from=im") || str.contains("%%from=emoji")) {
                z2 = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_media onFailure isExpired");
        sb.append(z);
        sb.append(" mRetryCount");
        sb.append(this.e.LJI);
        sb.append(" fromImOrEmoji ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        if (z2 && z && this.e.LJI < 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getValidResourceUrlWithExpired(), retryCount = ");
            sb2.append(this.e.LJI);
            sb2.append(", oldUrl = ");
            sb2.append(call.request().getUrl());
            IMLog.i(StringBuilderCache.release(sb2));
            IMProxy.get().getUtilService().LJIILIIL("image", call.request().getUrl(), new InterfaceC2248051Cs4() { // from class: X.0zDD
                @Override // X.InterfaceC2248051Cs4
                public final void onFailure(Throwable th2) {
                    Exception exc2;
                    IMLog.i("im_media getValidResourceUrlWithExpired onFailure");
                    if (th2 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("im_media getValidResourceUrlWithExpired onFailure ");
                        sb3.append(th2.getStackTrace());
                        IMLog.i(StringBuilderCache.release(sb3));
                    }
                    this.LIZ.b = System.currentTimeMillis();
                    C1891210zCm c1891210zCm = this.LIZ.c;
                    long j = c1891210zCm.LIZJ - c1891210zCm.LIZ;
                    long jCurrentTimeMillis = 0;
                    if (j <= 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.c.LIZ;
                    }
                    C1891470zDC c1891470zDC = this.LIZ;
                    c1891470zDC.e.LJIIIIZZ(null, c1891470zDC.c, th2, j, jCurrentTimeMillis);
                    C1891470zDC c1891470zDC2 = this.LIZ;
                    if (th2 instanceof Exception) {
                        exc2 = (Exception) th2;
                    } else {
                        exc2 = new Exception(th2.getMessage(), th2.getCause());
                    }
                    c1891470zDC2.LIZ(null, exc2, this.LIZ.a, j, jCurrentTimeMillis);
                    C1891470zDC c1891470zDC3 = this.LIZ;
                    c1891470zDC3.e.LJII(c1891470zDC3.d, th2);
                }

                @Override // X.InterfaceC2248051Cs4
                public final void LIZ(C408980Fu1 c408980Fu1) throws JSONException {
                    if (c408980Fu1.LIZIZ().isEmpty()) {
                        IMLog.i("im_media onSuccess but getUrlList().isEmpty() ");
                        onFailure(new IllegalStateException("Empty urlList"));
                        return;
                    }
                    C1891470zDC c1891470zDC = this.LIZ;
                    C1891210zCm c1891210zCm = c1891470zDC.c;
                    C0HP3 c0hp3 = c1891470zDC.e.LIZLLL;
                    Uri uri = c1891210zCm.LJFF;
                    Uri uri2 = Uri.parse(c408980Fu1.LIZIZ().get(0));
                    c0hp3.getClass();
                    if (uri != null && uri2 != null) {
                        String string = uri.toString();
                        if (string.contains("%%secretKey=")) {
                            String strSubstring = string.substring(string.lastIndexOf("=") + 1);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(uri2.toString());
                            sb3.append("%%secretKey=");
                            sb3.append(strSubstring);
                            uri2 = Uri.parse(StringBuilderCache.release(sb3));
                        }
                    }
                    c1891210zCm.LJFF = uri2;
                    if (c408980Fu1.LIZIZ().size() >= 2) {
                        ArrayList arrayList = new ArrayList(c408980Fu1.LIZIZ().size() - 1);
                        for (int i = 1; i < c408980Fu1.LIZIZ().size(); i++) {
                            arrayList.add(Uri.parse(c408980Fu1.LIZIZ().get(i)));
                        }
                        this.LIZ.c.LJIIIZ = arrayList;
                    }
                    this.LIZ.e.LJI++;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("im_media onSuccess fetchData start fetchParams.fetchUri ");
                    sb4.append(this.LIZ.c.LJFF);
                    IMLog.i(StringBuilderCache.release(sb4));
                    C1891470zDC c1891470zDC2 = this.LIZ;
                    c1891470zDC2.e.LIZIZ(c1891470zDC2.c, c1891470zDC2.d);
                    C1891470zDC c1891470zDC3 = this.LIZ;
                    C1891460zDB c1891460zDB = c1891470zDC3.e;
                    C1891210zCm c1891210zCm2 = c1891470zDC3.c;
                    InterfaceC1888650z8e interfaceC1888650z8e = c1891470zDC3.d;
                    if (c1891460zDB.LJ != null && c1891210zCm2 != null && interfaceC1888650z8e != null) {
                        c1891460zDB.LJ.enqueue(new C1891470zDC(c1891460zDB, c1891210zCm2, interfaceC1888650z8e));
                    }
                }
            });
            return;
        }
        IMLog.i("im_media onFailure no need retry");
        this.b = System.currentTimeMillis();
        C1891210zCm c1891210zCm = this.c;
        long j = c1891210zCm.LIZJ - c1891210zCm.LIZ;
        long jCurrentTimeMillis = 0;
        if (j <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.c.LIZ;
        }
        this.e.LJIIIIZZ(null, this.c, th, j, jCurrentTimeMillis);
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = new Exception(th.getMessage(), th.getCause());
        }
        LIZ(null, exc, this.a, j, jCurrentTimeMillis);
        this.e.LJII(this.d, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.0zDB] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.bytedance.retrofit2.SsResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.ss.android.ugc.aweme.image.FrescoDomainLRUCache] */
    @Override // com.bytedance.retrofit2.ExpandCallback
    public final void onAsyncResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) throws Throwable {
        InputStream inputStream;
        SsResponse ssResponse2;
        long jCurrentTimeMillis;
        Uri uri;
        C1891520zDH c1891520zDH;
        MatchResult matchResultFind$default;
        String value;
        C1891210zCm c1891210zCm = this.c;
        InputStream inputStream2 = null;
        if (c1891210zCm != null && (uri = c1891210zCm.LJFF) != null && ABFrescoRequestUrlSortOpt.LIZ()) {
            ssResponse2 = FrescoDomainLRUCache.LIZ;
            String domain = uri.getHost();
            Intrinsics.checkNotNullParameter(domain, "domain");
            if (FrescoDomainLRUCache.LIZ()) {
                if (((Boolean) ABFrescoRequestUrlSortOpt.LIZJ.getValue()).booleanValue() && (matchResultFind$default = Regex.find$default(FrescoDomainLRUCache.LJII, domain, 0, 2, null)) != null && (value = matchResultFind$default.getValue()) != null) {
                    Map<String, Integer> map = FrescoDomainLRUCache.LJIIIIZZ;
                    if (map.containsKey(value)) {
                        Integer num = map.get(value);
                        Intrinsics.checkNotNull(num);
                        map.put(value, Integer.valueOf(num.intValue() + 1));
                    }
                }
                if (((Boolean) ABFrescoRequestUrlSortOpt.LIZIZ.getValue()).booleanValue()) {
                    synchronized (ssResponse2) {
                        ConcurrentHashMap<String, C1891520zDH> concurrentHashMap = FrescoDomainLRUCache.LJ;
                        C1891520zDH c1891520zDH2 = concurrentHashMap.get(domain);
                        if (c1891520zDH2 != null) {
                            C1891520zDH c1891520zDH3 = c1891520zDH2.LIZIZ;
                            Intrinsics.checkNotNull(c1891520zDH3);
                            c1891520zDH3.LIZJ = c1891520zDH2.LIZJ;
                            C1891520zDH c1891520zDH4 = c1891520zDH2.LIZJ;
                            Intrinsics.checkNotNull(c1891520zDH4);
                            c1891520zDH4.LIZIZ = c1891520zDH2.LIZIZ;
                            AtomicInteger atomicInteger = FrescoDomainLRUCache.LJI;
                            atomicInteger.decrementAndGet();
                            C1891520zDH c1891520zDH5 = FrescoDomainLRUCache.LJFF;
                            c1891520zDH2.LIZJ = c1891520zDH5.LIZJ;
                            c1891520zDH2.LIZIZ = c1891520zDH5;
                            C1891520zDH c1891520zDH6 = c1891520zDH5.LIZJ;
                            Intrinsics.checkNotNull(c1891520zDH6);
                            c1891520zDH6.LIZIZ = c1891520zDH2;
                            c1891520zDH5.LIZJ = c1891520zDH2;
                            atomicInteger.incrementAndGet();
                        } else {
                            C1891520zDH c1891520zDH7 = new C1891520zDH(domain);
                            concurrentHashMap.put(domain, c1891520zDH7);
                            C1891520zDH c1891520zDH8 = FrescoDomainLRUCache.LJFF;
                            c1891520zDH7.LIZJ = c1891520zDH8.LIZJ;
                            c1891520zDH7.LIZIZ = c1891520zDH8;
                            C1891520zDH c1891520zDH9 = c1891520zDH8.LIZJ;
                            Intrinsics.checkNotNull(c1891520zDH9);
                            c1891520zDH9.LIZIZ = c1891520zDH7;
                            c1891520zDH8.LIZJ = c1891520zDH7;
                            AtomicInteger atomicInteger2 = FrescoDomainLRUCache.LJI;
                            atomicInteger2.incrementAndGet();
                            if (atomicInteger2.get() > 100 && (c1891520zDH = c1891520zDH8.LIZ().LIZIZ) != null && (!Intrinsics.areEqual(c1891520zDH, c1891520zDH8))) {
                                C1891520zDH c1891520zDH10 = c1891520zDH.LIZIZ;
                                Intrinsics.checkNotNull(c1891520zDH10);
                                c1891520zDH10.LIZJ = c1891520zDH.LIZJ;
                                C1891520zDH c1891520zDH11 = c1891520zDH.LIZJ;
                                Intrinsics.checkNotNull(c1891520zDH11);
                                c1891520zDH11.LIZIZ = c1891520zDH.LIZIZ;
                                atomicInteger2.decrementAndGet();
                                concurrentHashMap.remove(c1891520zDH.LIZ);
                            }
                        }
                    }
                }
            }
        }
        long jCurrentTimeMillis2 = 0;
        try {
            try {
                try {
                    ssResponse2 = ssResponse;
                    this.b = System.currentTimeMillis();
                    C1891210zCm c1891210zCm2 = this.c;
                    System.currentTimeMillis();
                    c1891210zCm2.getClass();
                    if (ssResponse2 == 0) {
                        try {
                            StreamParser.safeClose(null);
                            return;
                        } catch (Throwable th) {
                            return;
                        }
                    }
                    TypedInput typedInput = (TypedInput) ssResponse2.body();
                    if (!ssResponse2.isSuccessful()) {
                        C1891210zCm c1891210zCm3 = this.c;
                        long j = c1891210zCm3.LIZJ - c1891210zCm3.LIZ;
                        if (j <= 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() - this.c.LIZ;
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        ?? r1 = StringBuilderCache.get();
                        r1.append("Unexpected HTTP code ");
                        r1.append(ssResponse2);
                        IOException iOException = new IOException(StringBuilderCache.release(r1));
                        this.e.LJIIIIZZ(ssResponse2, this.c, iOException, j, jCurrentTimeMillis);
                        this.e.LJII(this.d, iOException);
                        try {
                            StreamParser.safeClose(null);
                            return;
                        } catch (Throwable th2) {
                            return;
                        }
                    }
                    C1891460zDB c1891460zDB = this.e;
                    List<Header> listHeaders = ssResponse2.headers();
                    InterfaceC1888650z8e interfaceC1888650z8e = this.d;
                    c1891460zDB.getClass();
                    C1891460zDB.LJI(listHeaders, interfaceC1888650z8e);
                    Pair pairLIZIZ = this.e.LIZLLL.LIZIZ(typedInput.in(), typedInput.length(), ssResponse2.raw().getUrl());
                    inputStream = (InputStream) pairLIZIZ.first;
                    try {
                        long jLongValue = ((Long) pairLIZIZ.second).longValue();
                        if (jLongValue >= 0) {
                            this.c.getClass();
                        } else {
                            jLongValue = 0;
                        }
                        C1891210zCm c1891210zCm4 = this.c;
                        c1891210zCm4.LJI = new RunnableC1891350zD0(this, c1891210zCm4, ssResponse2, jLongValue, call);
                        ((C1888630z8c) this.d).LIZ.onResponse(inputStream, (int) jLongValue);
                        StreamParser.safeClose(inputStream);
                    } catch (Exception e) {
                        e = e;
                        inputStream2 = inputStream;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.TTNetImageFetcher$1", "onAsyncResponse", "java/lang/Exception", ProfileManager.VERSION);
                        C1891210zCm c1891210zCm5 = this.c;
                        long j2 = c1891210zCm5.LIZJ - c1891210zCm5.LIZ;
                        if (j2 <= 0) {
                            jCurrentTimeMillis2 = System.currentTimeMillis() - this.c.LIZ;
                        }
                        this.e.LJIIIIZZ(ssResponse2, this.c, e, j2, jCurrentTimeMillis2);
                        LIZ(ssResponse2, e, this.a, j2, jCurrentTimeMillis2);
                        this.e.LJII(this.d, e);
                        StreamParser.safeClose(inputStream2);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            StreamParser.safeClose(inputStream);
                            throw th;
                        } finally {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ima.TTNetImageFetcher$1", "onAsyncResponse", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
            }
        } catch (Throwable th22) {
        }
    }

    public C1891470zDC(C1891460zDB c1891460zDB, C1891210zCm c1891210zCm, InterfaceC1888650z8e interfaceC1888650z8e) {
        this.e = c1891460zDB;
        this.c = c1891210zCm;
        this.d = interfaceC1888650z8e;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074 A[Catch: all -> 0x00d6, PHI: r13
      0x0074: PHI (r13v2 com.bytedance.ttnet.http.HttpRequestInfo) = 
      (r13v1 com.bytedance.ttnet.http.HttpRequestInfo)
      (r13v1 com.bytedance.ttnet.http.HttpRequestInfo)
      (r13v6 com.bytedance.ttnet.http.HttpRequestInfo)
     binds: [B:28:0x005f, B:30:0x006d, B:32:0x0072] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00d6, blocks: (B:41:0x009a, B:43:0x00a3, B:45:0x00b1, B:46:0x00b5, B:50:0x00c4, B:51:0x00ca, B:40:0x0096, B:27:0x0059, B:29:0x0061, B:31:0x006f, B:33:0x0074, B:39:0x0083, B:48:0x00b9), top: B:58:0x0059, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f A[PHI: r13
      0x007f: PHI (r13v9 com.bytedance.ttnet.http.HttpRequestInfo) = 
      (r13v1 com.bytedance.ttnet.http.HttpRequestInfo)
      (r13v2 com.bytedance.ttnet.http.HttpRequestInfo)
      (r13v2 com.bytedance.ttnet.http.HttpRequestInfo)
      (r13v6 com.bytedance.ttnet.http.HttpRequestInfo)
     binds: [B:22:0x0043, B:34:0x007a, B:35:0x007c, B:32:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.retrofit2.SsResponse r20, java.lang.Exception r21, com.bytedance.ttnet.http.HttpRequestInfo r22, long r23, long r25) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891470zDC.LIZ(com.bytedance.retrofit2.SsResponse, java.lang.Exception, com.bytedance.ttnet.http.HttpRequestInfo, long, long):void");
    }
}
