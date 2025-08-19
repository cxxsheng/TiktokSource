package X;

import Y.ARunnableS94S0300000_45;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.bytedance.frameworks.baselib.network.dispatcher.RequestQueue;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177961A5n extends AbstractC2177941A5l implements WeakHandler.IHandler {
    public static boolean L;
    public static final Class M;
    public volatile BaseHttpRequestInfo A;
    public final List<C2177991A5q> B;
    public volatile int C;
    public final CountDownLatch D;
    public final WeakHandler E;
    public final long F;
    public final boolean G;
    public final boolean H;
    public final long I;

    /* renamed from: J, reason: collision with root package name */
    public long f4552J;
    public String k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public String f4553m;
    public C2177991A5q n;
    public final String o;
    public final String p;
    public final String q;
    public final List<String> r;
    public final Object s;

    /* renamed from: t, reason: collision with root package name */
    public volatile AtomicInteger f4554t;
    public final List<HttpURLConnection> u;
    public volatile boolean v;
    public volatile HttpURLConnection w;
    public volatile int x;
    public volatile BaseHttpRequestInfo y;
    public volatile HttpURLConnection z;
    public static final PthreadHandlerThreadV2 K = new PthreadHandlerThreadV2("Concurrent-Handler");
    public static String N = null;

    @Override // X.AbstractC2177941A5l
    public final HttpURLConnection LJJIJIIJIL() {
        if (this.w != null) {
            return this.w;
        }
        return this.z;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public final void cancel() {
        Logger.debug();
        synchronized (this.s) {
            if (!this.H) {
                this.D.countDown();
            }
            LJJJ();
            LJJIJ(this.w);
        }
    }

    static {
        try {
            M = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ttnet.org.chromium.net.impl.NetworkExceptionImpl");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ThreadMethodProxy.start(K);
    }

    public final void LJJJ() {
        QmiHandler.removeCallbacksAndMessages2(this.E, null);
        synchronized (this.s) {
            if (this.v) {
                return;
            }
            Iterator it = ((CopyOnWriteArrayList) this.u).iterator();
            while (it.hasNext()) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) it.next();
                if (httpURLConnection != null) {
                    Iterator it2 = ((CopyOnWriteArrayList) this.B).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        C2177991A5q c2177991A5q = (C2177991A5q) it2.next();
                        if (c2177991A5q.LIZ == httpURLConnection.hashCode()) {
                            c2177991A5q.LIZLLL = System.currentTimeMillis();
                            if (this.H) {
                                c2177991A5q.LJIIJ = System.currentTimeMillis();
                            } else {
                                c2177991A5q.LJ = -999;
                                c2177991A5q.LJI = new IOException("cleanupMessagesAndPendingConnections");
                            }
                        }
                    }
                    httpURLConnection.disconnect();
                    ((CopyOnWriteArrayList) this.u).remove(httpURLConnection);
                }
            }
            this.b.metrics.concurrentRequest = LJJJJJ();
            this.v = true;
        }
    }

    public final JSONObject LJJJJJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("concurrent", ((CopyOnWriteArrayList) this.B).size() - 1);
            jSONObject.put("duration", System.currentTimeMillis() - this.b.requestStart);
            if (this.H && !TextUtils.isEmpty(N)) {
                jSONObject.put("call_msg", N);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((CopyOnWriteArrayList) this.B).iterator();
            while (it.hasNext()) {
                jSONArray.put(((C2177991A5q) it.next()).LIZ());
            }
            jSONObject.put("tasks", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "rcon44remet2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0154  */
    @Override // X.AbstractC2177981A5p, com.bytedance.retrofit2.client.SsCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.client.Response execute() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177961A5n.execute():com.bytedance.retrofit2.client.Response");
    }

    public final void LJJJJL(BaseHttpRequestInfo baseHttpRequestInfo) {
        if (baseHttpRequestInfo == null) {
            return;
        }
        baseHttpRequestInfo.metrics.copyTo(this.b.metrics);
        baseHttpRequestInfo.metrics = this.b.metrics;
        this.b = baseHttpRequestInfo;
    }

    public final void LJJJJ(BaseHttpRequestInfo baseHttpRequestInfo) {
        BaseHttpRequestInfo baseHttpRequestInfoLJJJI = LJJJI(baseHttpRequestInfo);
        BaseHttpRequestInfo baseHttpRequestInfoLJJJI2 = LJJJI(baseHttpRequestInfo);
        RequestQueue.getDefaultRequestQueue().add(new C20215213wZ("Concurrent-Call", IRequest.Priority.IMMEDIATE, 0, new ARunnableS94S0300000_45(this, baseHttpRequestInfo, baseHttpRequestInfoLJJJI, 0)));
        long j = this.F;
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = new Pair(this, baseHttpRequestInfoLJJJI2);
        this.E.sendMessageDelayed(messageObtain, j);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Pair) {
                try {
                    Pair pair = (Pair) obj;
                    C2177961A5n c2177961A5n = (C2177961A5n) pair.first;
                    BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) pair.second;
                    int i = message.what;
                    if (i != 0) {
                        if (i == 1 && c2177961A5n.E.obtainMessage(0) != null) {
                            QmiHandler.removeMessages2(c2177961A5n.E, 0);
                            c2177961A5n.LJJJJ(baseHttpRequestInfo);
                            return;
                        }
                        return;
                    }
                    c2177961A5n.LJJJJ(baseHttpRequestInfo);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.con10", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.AbstractC2177941A5l, com.bytedance.retrofit2.client.SsCall
    public final boolean setThrottleNetSpeed(long j) {
        this.h = j;
        if (this.w == null) {
            return true;
        }
        try {
            Reflect.on(this.w).call("setThrottleNetSpeed", new Class[]{Long.TYPE}, Long.valueOf(j));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.con10", "sethr9net1spe1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static BaseHttpRequestInfo LJJJI(BaseHttpRequestInfo baseHttpRequestInfo) {
        BaseHttpRequestInfo baseHttpRequestInfoCreateHttpRequestInfo = BaseHttpRequestInfo.createHttpRequestInfo();
        RetrofitMetrics retrofitMetrics = baseHttpRequestInfo.metrics;
        if (retrofitMetrics != null) {
            baseHttpRequestInfoCreateHttpRequestInfo.attachMetrics(retrofitMetrics.deepCopy());
        }
        baseHttpRequestInfoCreateHttpRequestInfo.downloadFile = baseHttpRequestInfo.downloadFile;
        baseHttpRequestInfoCreateHttpRequestInfo.reqContext = baseHttpRequestInfo.reqContext;
        C20318214Vl c20318214Vl = baseHttpRequestInfo.rotationHostPathRetryHandler;
        if (c20318214Vl != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) c20318214Vl.LIZ).iterator();
            while (it.hasNext()) {
                C2178021A5t c2178021A5t = (C2178021A5t) it.next();
                c2178021A5t.getClass();
                arrayList.add(new C2178021A5t(c2178021A5t.LIZ, c2178021A5t.LIZIZ));
            }
            C20318214Vl c20318214Vl2 = new C20318214Vl(arrayList);
            Iterator it2 = ((CopyOnWriteArrayList) c20318214Vl.LIZIZ).iterator();
            while (it2.hasNext()) {
                C20318314Vm c20318314Vm = (C20318314Vm) it2.next();
                List<C20318314Vm> list = c20318214Vl2.LIZIZ;
                String str = c20318314Vm.LIZ;
                String str2 = c20318314Vm.LIZIZ;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                copyOnWriteArrayList.add(new C20318314Vm(c20318314Vm.LIZLLL, c20318314Vm.LJ, str, c20318314Vm.LIZJ, c20318314Vm.LJFF, str2));
            }
            baseHttpRequestInfoCreateHttpRequestInfo.rotationHostPathRetryHandler = c20318214Vl2;
        }
        baseHttpRequestInfoCreateHttpRequestInfo.httpClientType = baseHttpRequestInfo.httpClientType;
        try {
            if (baseHttpRequestInfoCreateHttpRequestInfo.extraInfo != null) {
                baseHttpRequestInfoCreateHttpRequestInfo.extraInfo = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseHttpRequestInfoCreateHttpRequestInfo.extraInfo));
                return baseHttpRequestInfoCreateHttpRequestInfo;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "copyRequestInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        return baseHttpRequestInfoCreateHttpRequestInfo;
    }

    public static void LJJJJJL(String str, String str2) {
        try {
            C1A5E.LIZ();
            C1A5E.LIZJ.setBestHostWithRouteSelectionName(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "serousel3beshos", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LJJJIL(String str, C2177991A5q c2177991A5q) {
        if (c2177991A5q == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C1A5E.LIZ();
            String finalUrl = C1A5E.LIZJ.ttUrlDispatch(str, -1, true).getFinalUrl();
            c2177991A5q.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis;
            try {
                c2177991A5q.LJII = new URI(finalUrl).getHost();
                Logger.debug();
                return c2177991A5q.LJII;
            } catch (URISyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "dis2", "java/net/URISyntaxException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.cro.im.con10", "dis2", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }

    public final Boolean LJJJJI(String str, C2177991A5q c2177991A5q) throws URISyntaxException {
        if (TTNetInitMetrics.LJFF()) {
            try {
                new URL(str).toURI();
                if (this.f4554t.get() == 0) {
                    this.f4553m = str;
                    this.n = c2177991A5q;
                    return Boolean.FALSE;
                }
                if (this.f4554t.get() == 1) {
                    ((CopyOnWriteArraySet) this.l).add(LJJJIL(this.f4553m, this.n));
                }
                LJJJIL(str, c2177991A5q);
                if (((CopyOnWriteArraySet) this.l).contains(c2177991A5q.LJII)) {
                    Boolean bool = Boolean.TRUE;
                    c2177991A5q.LJIIIZ = bool;
                    return bool;
                }
                ((CopyOnWriteArraySet) this.l).add(c2177991A5q.LJII);
                return Boolean.FALSE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "droifdup", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Boolean.TRUE;
            }
        }
        Logger.debug();
        return Boolean.TRUE;
    }

    public C2177961A5n(Request request, C1A5I c1a5i) {
        super(request);
        this.l = new CopyOnWriteArraySet();
        this.f4553m = "";
        this.n = null;
        this.r = new ArrayList();
        this.s = new Object();
        int i = 0;
        this.f4554t = new AtomicInteger(0);
        this.u = new CopyOnWriteArrayList();
        this.v = false;
        this.w = null;
        this.x = -1;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = new CopyOnWriteArrayList();
        this.C = 0;
        this.D = new CountDownLatch(1);
        WeakHandler weakHandler = new WeakHandler(K.getLooper(), this);
        QmiHandler.setName2(weakHandler, "ConcurrentCronetSsCall_<init>_mHandler");
        this.E = weakHandler;
        this.H = false;
        this.I = 0L;
        String url = request.getUrl();
        this.k = url;
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scheme);
        sb.append("://");
        sb.append(host);
        String strRelease = StringBuilderCache.release(sb);
        String query = uri.getQuery();
        for (String str : c1a5i.LIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(scheme);
            sb2.append("://");
            sb2.append(str);
            String strReplaceFirst = this.k.replaceFirst(strRelease, StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(query)) {
                if (!query.contains("concurrent=")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strReplaceFirst);
                    sb3.append("&concurrent=");
                    sb3.append(i);
                    strReplaceFirst = StringBuilderCache.release(sb3);
                }
                if (i > 0 && !query.contains("is_retry=")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strReplaceFirst);
                    sb4.append("&is_retry=1");
                    strReplaceFirst = StringBuilderCache.release(sb4);
                }
            }
            i++;
            ((ArrayList) this.r).add(strReplaceFirst);
        }
        String string = UUID.randomUUID().toString();
        this.o = string;
        this.p = c1a5i.LJIIIIZZ;
        this.q = c1a5i.LJIILL;
        this.F = c1a5i.LJIIL;
        L = c1a5i.LJIILIIL;
        this.G = c1a5i.LJIILJJIL;
        this.I = c1a5i.LJIIZILJ;
        this.H = c1a5i.LJIILLIIL;
        this.f4552J = NetworkParams.getConnectTimeout() + NetworkParams.getIoTimeout();
        if (request.getExtraInfo() instanceof BaseRequestContext) {
            BaseRequestContext baseRequestContext = (BaseRequestContext) request.getExtraInfo();
            long j = baseRequestContext.protect_timeout;
            if (j > 0) {
                this.f4552J = j;
            } else {
                long j2 = baseRequestContext.timeout_connect;
                if (j2 > 0) {
                    long j3 = baseRequestContext.timeout_read;
                    if (j3 > 0) {
                        this.f4552J = j2 + j3;
                    }
                }
            }
        }
        this.f4552J += 1000;
        Logger.debug();
        RetrofitMetrics retrofitMetrics = this.b.metrics;
        retrofitMetrics.transactionId = string;
        retrofitMetrics.isConcurrent = true;
    }

    public final IOException LJJJJIZL(Exception exc, String str, HttpURLConnection httpURLConnection, boolean z) {
        int cronetInternalErrorCode;
        String str2 = str;
        if (!this.H && (exc instanceof IOException) && exc.getMessage() != null && exc.getMessage().startsWith("request canceled")) {
            return (IOException) exc;
        }
        if (!"com.ttnet.org.chromium.net.impl.NetworkExceptionImpl".equals(exc.getClass().getName()) && !"com.ttnet.org.chromium.net.impl.QuicExceptionImpl".equals(exc.getClass().getName())) {
            cronetInternalErrorCode = 0;
        } else {
            cronetInternalErrorCode = C1A5E.LIZJ.getCronetInternalErrorCode(httpURLConnection);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = this.k;
        }
        if (!z && httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        try {
            LJIIJ(exc);
            CronetIOException cronetIOException = new CronetIOException(exc, this.b, cronetInternalErrorCode);
            BaseHttpRequestInfo baseHttpRequestInfo = this.b;
            cronetIOException.setInfo(false, z, str2, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
            return cronetIOException;
        } catch (NetworkNotAvailabeException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.con10", "hexc", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            return e;
        }
    }
}
