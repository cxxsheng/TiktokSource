package X;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsRecord;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsResult;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HostResolveJob;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A3U, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3U implements WeakHandler.IHandler {
    public static final ExecutorService r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(6);
    public static volatile C1A3U s;

    /* renamed from: t, reason: collision with root package name */
    public static String f4550t;
    public static PthreadHandlerThreadV2 u;
    public static WeakHandler v;
    public volatile String c;

    /* renamed from: m, reason: collision with root package name */
    public final C1A3W f4551m;
    public volatile InterfaceC2177311A3a o;
    public final C1A3R q;
    public final AtomicBoolean a = new AtomicBoolean(true);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentSkipListSet<String> d = new ConcurrentSkipListSet<>();
    public final ConcurrentMap<String, CopyOnWriteArrayList<String>> e = new ConcurrentHashMap();
    public final ConcurrentSkipListSet<String> f = new ConcurrentSkipListSet<>();
    public final AtomicInteger g = new AtomicInteger(30);
    public final AtomicInteger h = new AtomicInteger(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    public final AtomicInteger i = new AtomicInteger(60);
    public final AtomicInteger j = new AtomicInteger(0);
    public final AtomicInteger k = new AtomicInteger(5);
    public final AtomicInteger l = new AtomicInteger(5);
    public final C0HHF n = new C0HHF();
    public boolean p = false;

    public static C1A3U LJ() {
        if (s == null) {
            synchronized (C1A3U.class) {
                if (s == null) {
                    s = new C1A3U();
                }
            }
        }
        return s;
    }

    public static void LJIIJ() {
        try {
            r.submit(new Callable<Void>() { // from class: X.0HSq
                @Override // java.util.concurrent.Callable
                public final Void call() {
                    DatagramSocket datagramSocket;
                    Logger.debug();
                    AtomicBoolean atomicBoolean = C434750GuU.LIZ;
                    boolean z = false;
                    try {
                        datagramSocket = new DatagramSocket();
                        try {
                            try {
                                datagramSocket.connect(new InetSocketAddress("2001:4860:4860::8888", 53));
                                InetAddress localAddress = datagramSocket.getLocalAddress();
                                if (localAddress instanceof Inet6Address) {
                                    boolean z2 = !localAddress.isLinkLocalAddress();
                                    if (!C434750GuU.LIZ(localAddress).startsWith("2001:0000")) {
                                        z = z2;
                                    }
                                }
                            } catch (IOException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.Ipv6ConnectionManager", "isGloballyIpv6Reachable", "java/io/IOException", ProfileManager.VERSION);
                                atomicBoolean.set(z);
                                return null;
                            }
                        } finally {
                            if (datagramSocket != null) {
                                datagramSocket.close();
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        datagramSocket = null;
                    }
                    atomicBoolean.set(z);
                    return null;
                }
            });
        } catch (RejectedExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "submitIpv6Detect", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C1A3U() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1A3R
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    if (message != null && (message.obj instanceof C1A3U)) {
                        Bundle data = message.getData();
                        if (((HostResolveJob) data.getSerializable("callback_dnsresult_job_key")) == null) {
                            Logger.debug();
                        } else if (message.what == 1) {
                            Logger.debug();
                            throw null;
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HttpDns_<init>_mMainThreadHandler");
        this.q = (C1A3R) transmitHandler;
        Logger.debug();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TTOK-HTTPDNS");
        u = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        WeakHandler weakHandler = new WeakHandler(u.getLooper(), this);
        QmiHandler.setName2(weakHandler, "HttpDns_<init>_mHttpDnsHandler");
        v = weakHandler;
        f4550t = "4.2.243.8-douyin";
        this.f4551m = new C1A3W(v);
    }

    public final void LJIIIZ(HostResolveJob hostResolveJob) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(hostResolveJob.getHost());
        LJIIIIZZ(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, false);
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = this;
        Bundle bundle = new Bundle();
        bundle.putSerializable("dns_timeout_job_key", hostResolveJob);
        messageObtain.setData(bundle);
        v.sendMessageDelayed(messageObtain, this.k.get() * 1000);
    }

    public final synchronized void LIZIZ(DnsRecord.CacheStaleReason cacheStaleReason) {
        ConcurrentSkipListSet<String> concurrentSkipListSet;
        if (this.o != null) {
            ((C1A3X) this.o).getClass();
            if (ProcessUtils.LIZJ(SsOkHttp3Client.LJIIIZ) && (concurrentSkipListSet = this.f) != null && concurrentSkipListSet.size() != 0 && this.f.size() <= 10) {
                Logger.debug();
                Iterator<String> it = this.f.iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!this.f4551m.LJFF(next)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.size() == 0) {
                    return;
                }
                Logger.debug();
                LJIIIIZZ(arrayList, cacheStaleReason, false);
            }
        }
    }

    public final DnsResult LIZJ(String str) {
        Logger.debug();
        if (((ConcurrentHashMap) this.e).containsKey(str)) {
            DnsResult dnsResult = new DnsResult();
            Iterator it = ((CopyOnWriteArrayList) ((ConcurrentHashMap) this.e).get(str)).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (C434720GuR.LIZIZ(str2)) {
                    dnsResult.ipv6List.add(str2);
                } else if (C434720GuR.LIZ(str2)) {
                    dnsResult.ipv4List.add(str2);
                } else {
                    Logger.debug();
                }
            }
            dnsResult.source = DnsResult.Source.HARDCODE_IPS;
            return dnsResult;
        }
        return null;
    }

    public final void LJII(JSONArray jSONArray) {
        if (jSONArray.length() > 0) {
            this.d.clear();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.d.add(strOptString);
                }
            }
            this.o.getClass();
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(SsOkHttp3Client.LJIIIZ, "dispatchersdk_httpdns_hardcodeips", 0).edit();
            editorEdit.putString("httpdns_hardcodeips", String.valueOf(jSONArray));
            editorEdit.apply();
        }
    }

    public final synchronized Future<Void> LJIIJJI(final String str) {
        Future<Void> futureSubmit = null;
        if (((ConcurrentHashMap) this.f4551m.LIZLLL).containsKey(str)) {
            Logger.debug();
            C1A3W c1a3w = this.f4551m;
            if (((ConcurrentHashMap) c1a3w.LIZLLL).containsKey(str)) {
                futureSubmit = (Future) ((ConcurrentHashMap) c1a3w.LIZLLL).get(str);
            }
            return futureSubmit;
        }
        Logger.debug();
        try {
            ExecutorService executorService = r;
            final C1A3W c1a3w2 = this.f4551m;
            final WeakHandler weakHandler = v;
            futureSubmit = executorService.submit(new Callable<Void>(str, c1a3w2, weakHandler) { // from class: X.0H0d
                public final String a;
                public final C1A3W b;
                public final WeakHandler c;

                public static String LIZ(InetAddress inetAddress) {
                    if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                        return inetAddress.getHostAddress();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                        return inetAddress.getHostAddress();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(937011568);
                    extraInfo.psm = 1;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String hostAddress = inetAddress.getHostAddress();
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                    return hostAddress;
                }

                @Override // java.util.concurrent.Callable
                public final Void call() throws JSONException, UnknownHostException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (InetAddress inetAddress : InetAddress.getAllByName(this.a)) {
                            if (inetAddress instanceof Inet4Address) {
                                arrayList.add(LIZ(inetAddress));
                            } else if (inetAddress instanceof Inet6Address) {
                                arrayList2.add(LIZ(inetAddress));
                            } else {
                                Logger.debug();
                            }
                        }
                        Logger.debug();
                        if (arrayList.size() > 0 || arrayList2.size() > 0) {
                            this.b.LIZIZ(this.a, new DnsRecord(this.a, System.currentTimeMillis(), arrayList, arrayList2, C1A3U.LJ().g.get()));
                        }
                    } catch (UnknownHostException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.LocalDnsResolveCall", "cal", "java/net/UnknownHostException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!C1A3U.LJ().b.get()) {
                        Message messageObtain = Message.obtain();
                        messageObtain.obj = this;
                        messageObtain.what = 1;
                        Bundle bundle = new Bundle();
                        bundle.putString("localdns_completed_host", this.a);
                        messageObtain.setData(bundle);
                        this.c.sendMessage(messageObtain);
                        Logger.debug();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("host", this.a);
                            if (arrayList.size() == 0 && arrayList2.size() == 0) {
                                jSONObject.put("status", "failed");
                                jSONObject.put("result", "");
                            } else {
                                jSONObject.put("status", "succeed");
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.addAll(arrayList2);
                                arrayList3.addAll(arrayList);
                                jSONObject.put("result", arrayList3);
                            }
                            jSONObject.put("rtt", jCurrentTimeMillis2);
                            Logger.debug();
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.httpdns.LocalDnsResolveCall", "cal", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    ((ConcurrentHashMap) this.b.LIZLLL).remove(this.a);
                    return null;
                }

                {
                    this.a = str;
                    this.b = c1a3w2;
                    this.c = weakHandler;
                }
            });
            ((ConcurrentHashMap) this.f4551m.LIZLLL).put(str, futureSubmit);
        } catch (RejectedExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "submitLocalDnsResolve", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return futureSubmit;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C1A3W c1a3w;
        DnsRecord dnsRecordLJ;
        Logger.debug();
        if (message != null) {
            Object obj = message.obj;
            if (!(obj instanceof C1A3U) && !(obj instanceof C1A3V) && !(obj instanceof CallableC438200H0d) && !(obj instanceof DnsRecord) && !(obj instanceof C1A3W)) {
                return;
            }
            try {
                if ((obj instanceof C1A3U) && message.what == 2) {
                    Logger.debug();
                    HostResolveJob hostResolveJob = (HostResolveJob) message.getData().getSerializable("httpdns_timeout_job_key");
                    if (hostResolveJob == null) {
                        Logger.debug();
                        return;
                    } else {
                        if (!this.f4551m.LJIIJ(hostResolveJob)) {
                            return;
                        }
                        Logger.debug();
                        LIZ(hostResolveJob, LJI(hostResolveJob.getHost(), hostResolveJob.isLocalDnsExpired()));
                        this.f4551m.LJIIIIZZ(hostResolveJob);
                        return;
                    }
                }
                if ((obj instanceof C1A3V) && message.what == 3) {
                    Logger.debug();
                    ArrayList<String> stringArrayList = message.getData().getStringArrayList("httpdns_completed_hosts");
                    if (stringArrayList == null) {
                        Logger.debug();
                        return;
                    }
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (((ConcurrentHashMap) this.f4551m.LJ).containsKey(next)) {
                            Logger.debug();
                            Iterator it2 = ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.f4551m.LJ).get(next)).iterator();
                            while (it2.hasNext()) {
                                HostResolveJob hostResolveJob2 = (HostResolveJob) it2.next();
                                DnsResult dnsResultLJFF = LJFF(next, true);
                                if (LJ().b.get() && dnsResultLJFF == null) {
                                    dnsResultLJFF = LJI(next, hostResolveJob2.isLocalDnsExpired());
                                }
                                Logger.debug();
                                LIZ(hostResolveJob2, dnsResultLJFF);
                                this.f4551m.LJIIIIZZ(hostResolveJob2);
                            }
                        }
                    }
                    return;
                }
                if ((obj instanceof CallableC438200H0d) && message.what == 1) {
                    Logger.debug();
                    String string = message.getData().getString("localdns_completed_host");
                    if (string == null) {
                        Logger.debug();
                        return;
                    }
                    if (!((ConcurrentHashMap) this.f4551m.LJFF).containsKey(string)) {
                        return;
                    }
                    Logger.debug();
                    Iterator it3 = ((ConcurrentSkipListSet) ((ConcurrentHashMap) this.f4551m.LJFF).get(string)).iterator();
                    while (it3.hasNext()) {
                        HostResolveJob hostResolveJob3 = (HostResolveJob) it3.next();
                        DnsResult dnsResultLJI = LJI(string, true);
                        if (dnsResultLJI == null) {
                            DnsResult dnsResultLJFF2 = LJFF(string, false);
                            if (dnsResultLJFF2 == null) {
                                LJIIIZ(hostResolveJob3);
                                this.f4551m.LIZ(hostResolveJob3.getHost(), hostResolveJob3);
                            } else {
                                LIZ(hostResolveJob3, dnsResultLJFF2);
                            }
                        } else {
                            Logger.debug();
                            LIZ(hostResolveJob3, dnsResultLJI);
                        }
                        this.f4551m.LJIIIZ(hostResolveJob3);
                    }
                    return;
                }
                if ((obj instanceof C1A3U) && message.what == 3) {
                    Logger.debug();
                    HostResolveJob hostResolveJob4 = (HostResolveJob) message.getData().getSerializable("dns_timeout_job_key");
                    if (hostResolveJob4 == null) {
                        Logger.debug();
                        return;
                    }
                    C1A3W c1a3w2 = this.f4551m;
                    if (!((ConcurrentHashMap) c1a3w2.LJFF).containsKey(hostResolveJob4.getHost())) {
                        return;
                    }
                    if (!((ConcurrentSkipListSet) ((ConcurrentHashMap) c1a3w2.LJFF).get(hostResolveJob4.getHost())).contains(hostResolveJob4)) {
                        return;
                    }
                    Logger.debug();
                    DnsResult dnsResultLJFF3 = LJFF(hostResolveJob4.getHost(), false);
                    if (dnsResultLJFF3 != null) {
                        LIZ(hostResolveJob4, dnsResultLJFF3);
                    } else {
                        if (!this.f4551m.LJFF(hostResolveJob4.getHost())) {
                            LJIIIZ(hostResolveJob4);
                        }
                        this.f4551m.LIZ(hostResolveJob4.getHost(), hostResolveJob4);
                    }
                    this.f4551m.LJIIIZ(hostResolveJob4);
                    return;
                }
                if ((obj instanceof C1A3U) && message.what == 4) {
                    Logger.debug();
                    HostResolveJob hostResolveJob5 = (HostResolveJob) message.getData().getSerializable("dns_timeout_job_key");
                    if (hostResolveJob5 == null) {
                        Logger.debug();
                        return;
                    } else {
                        if (!this.f4551m.LJIIJ(hostResolveJob5)) {
                            return;
                        }
                        LIZ(hostResolveJob5, null);
                        this.f4551m.LJIIIIZZ(hostResolveJob5);
                        return;
                    }
                }
                if ((obj instanceof C1A3U) && message.what == 5) {
                    Logger.debug();
                    ((C1A3X) this.o).getClass();
                    String string2 = KevaSpAopHook.getSharedPreferences(SsOkHttp3Client.LJIIIZ, "dispatchersdk_httpdns_hardcodeips", 0).getString("httpdns_hardcodeips", "");
                    if (!TextUtils.isEmpty(string2)) {
                        this.d.clear();
                        try {
                            JSONArray jSONArray = new JSONArray(string2);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String strOptString = jSONArray.optString(i);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    this.d.add(strOptString);
                                }
                            }
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "hms", "org/json/JSONException", ProfileManager.VERSION);
                            Logger.debug();
                            return;
                        }
                    }
                    ((C1A3X) this.o).getClass();
                    if (SsOkHttp3Client.LJIIIIZZ == null) {
                        return;
                    }
                    Object obj2 = ((C1A5N) SsOkHttp3Client.LJIIIIZZ).LIZIZ;
                    if (!(obj2 instanceof AbstractC443550HKs)) {
                        return;
                    }
                    ((AbstractC443550HKs) obj2).getClass();
                    return;
                }
                if ((obj instanceof C1A3U) && message.what == 6) {
                    Logger.debug();
                    C1A3W c1a3w3 = this.f4551m;
                    ((C1A3X) LJ().o).getClass();
                    c1a3w3.LJI(SsOkHttp3Client.LJIIIZ);
                    return;
                }
                if ((obj instanceof C1A3U) && message.what == 7) {
                    Logger.debug();
                    LJIIJ();
                    return;
                }
                if (obj instanceof DnsRecord) {
                    String string3 = message.getData().getString("dnsrecord_host");
                    if (TextUtils.isEmpty(string3)) {
                        Logger.debug();
                        return;
                    }
                    switch (message.what) {
                        case 10:
                            Logger.debug();
                            C1A3U c1a3uLJ = LJ();
                            c1a3uLJ.getClass();
                            if (C0WHP.LIZ(string3) && !c1a3uLJ.f4551m.LJFF(string3) && c1a3uLJ.b.get()) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(string3);
                                c1a3uLJ.LJIIIIZZ(arrayList, DnsRecord.CacheStaleReason.CACHE_STALE_EXPIRED, false);
                                break;
                            }
                            break;
                        case 11:
                            Logger.debug();
                            C1A3U c1a3uLJ2 = LJ();
                            c1a3uLJ2.getClass();
                            Logger.debug();
                            if (C0WHP.LIZ(string3) && (dnsRecordLJ = (c1a3w = c1a3uLJ2.f4551m).LJ(string3)) != null) {
                                QmiHandler.removeMessages2(dnsRecordLJ.LJFF, 11);
                                ((ConcurrentHashMap) c1a3w.LIZIZ).remove(string3);
                                break;
                            }
                            break;
                        case 12:
                            Logger.debug();
                            C1A3W c1a3w4 = LJ().f4551m;
                            c1a3w4.LJI.add(string3);
                            if (c1a3w4.LJI.size() >= 10) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.addAll(c1a3w4.LJI);
                                C1A3U c1a3uLJ3 = LJ();
                                c1a3uLJ3.getClass();
                                Logger.debug();
                                c1a3uLJ3.LJIIIIZZ(arrayList2, DnsRecord.CacheStaleReason.REFRESH_BATCH, false);
                                break;
                            }
                            break;
                        case 13:
                            Logger.debug();
                            C1A3U c1a3uLJ4 = LJ();
                            c1a3uLJ4.getClass();
                            if (C0WHP.LIZ(string3) && !c1a3uLJ4.f4551m.LJFF(string3)) {
                                c1a3uLJ4.f4551m.LJII(string3);
                                break;
                            }
                            break;
                    }
                    return;
                }
                if ((obj instanceof C1A3W) && message.what == 20) {
                    Logger.debug();
                    this.f4551m.LJIIIIZZ.set(0);
                } else {
                    Logger.debug();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZ(HostResolveJob hostResolveJob, DnsResult dnsResult) {
        Logger.debug();
        Message messageObtain = Message.obtain();
        messageObtain.obj = this;
        messageObtain.what = 1;
        Bundle bundle = new Bundle();
        bundle.putSerializable("callback_dnsresult_job_key", hostResolveJob);
        bundle.putSerializable("callback_dnsresult_key", dnsResult);
        messageObtain.setData(bundle);
        sendMessage(messageObtain);
    }

    public final DnsResult LJI(String str, boolean z) {
        Logger.debug();
        DnsResult dnsResult = new DnsResult();
        DnsRecord dnsRecordLJ = this.f4551m.LJ(str);
        if (dnsRecordLJ == null) {
            return null;
        }
        dnsResult.ipv4List = dnsRecordLJ.LIZIZ;
        dnsResult.ipv6List = dnsRecordLJ.LIZJ;
        if (z) {
            dnsResult.source = DnsResult.Source.LOCALDNS_REQUEST;
            return dnsResult;
        }
        dnsResult.source = DnsResult.Source.LOCALDNS_CACHE;
        return dnsResult;
    }

    public final DnsResult LIZLLL(String str, boolean z) throws ExecutionException, InterruptedException, TimeoutException {
        Future<Void> futureLJIIIIZZ;
        DnsResult dnsResultLJFF = null;
        if (z) {
            return null;
        }
        if (this.f4551m.LJFF(str)) {
            futureLJIIIIZZ = this.f4551m.LIZLLL(str);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            futureLJIIIIZZ = LJIIIIZZ(arrayList, DnsRecord.CacheStaleReason.CACHE_UNSET, true);
        }
        if (futureLJIIIIZZ == null) {
            return null;
        }
        if (futureLJIIIIZZ.isDone()) {
            return LJFF(str, true);
        }
        try {
            futureLJIIIIZZ.get(this.k.get() * 1000, TimeUnit.MILLISECONDS);
            dnsResultLJFF = LJFF(str, true);
            return dnsResultLJFF;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "getHttpDnsResultForLocalDnsPreferRequest", "java/lang/InterruptedException", ProfileManager.VERSION);
            return dnsResultLJFF;
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "getHttpDnsResultForLocalDnsPreferRequest", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            return dnsResultLJFF;
        } catch (TimeoutException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "getHttpDnsResultForLocalDnsPreferRequest", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
            return dnsResultLJFF;
        }
    }

    public final DnsResult LJFF(String str, boolean z) {
        Logger.debug();
        DnsRecord dnsRecordLIZJ = this.f4551m.LIZJ(str);
        if (dnsRecordLIZJ == null) {
            return null;
        }
        DnsResult dnsResult = new DnsResult();
        dnsResult.ipv4List = dnsRecordLIZJ.LIZIZ;
        dnsResult.ipv6List = dnsRecordLIZJ.LIZJ;
        if (z) {
            if ((dnsRecordLIZJ.LIZLLL * 1000) + dnsRecordLIZJ.LJ <= System.currentTimeMillis()) {
                return null;
            }
            dnsResult.source = DnsResult.Source.HTTPDNS_REQUEST;
            return dnsResult;
        }
        if ((dnsRecordLIZJ.LIZLLL * 1000) + dnsRecordLIZJ.LJ > System.currentTimeMillis()) {
            dnsResult.source = DnsResult.Source.HTTPDNS_CACHE;
            return dnsResult;
        }
        dnsResult.source = DnsResult.Source.HTTPDNS_STALE_CACHE;
        return dnsResult;
    }

    public final synchronized Future<Void> LJIIIIZZ(List<String> list, final DnsRecord.CacheStaleReason cacheStaleReason, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        Future<Void> futureSubmit = null;
        if (arrayList.size() == 0) {
            Logger.debug();
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (this.f4551m.LJFF((String) arrayList.get(i))) {
                if (z && arrayList.size() == 1 && i == 0) {
                    futureSubmit = this.f4551m.LIZLLL((String) arrayList.get(i));
                    Logger.debug();
                }
                arrayList.remove(arrayList.get(i));
            }
        }
        if (arrayList.size() == 0) {
            return futureSubmit;
        }
        Logger.debug();
        try {
            ExecutorService executorService = r;
            final String strLIZIZ = C0WHP.LIZIZ(list);
            final String str = f4550t;
            final C1A3W c1a3w = this.f4551m;
            final WeakHandler weakHandler = v;
            futureSubmit = executorService.submit(new Callable<Void>(strLIZIZ, str, c1a3w, cacheStaleReason, weakHandler) { // from class: X.1A3V
                public final String a;
                public final C1A3W b;
                public final String c;
                public final DnsRecord.CacheStaleReason f;
                public final WeakHandler h;
                public final List<String> d = new ArrayList();
                public final List<String> e = new ArrayList();
                public int g = 0;

                /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00b3 A[EDGE_INSN: B:38:0x00b3->B:30:0x00b3 BREAK  A[LOOP:2: B:18:0x007f->B:43:0x007f], SYNTHETIC] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Void call() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 249
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1A3V.call():java.lang.Object");
                }

                public final void LIZJ(String str2) {
                    Logger.debug();
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject(str2);
                        if (((ArrayList) this.d).size() > 1) {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dns");
                            if (jSONArrayOptJSONArray == null) {
                                return;
                            }
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                LIZLLL(jSONArrayOptJSONArray.optJSONObject(i2));
                            }
                        } else {
                            LIZLLL(jSONObject);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("httpdns_backup_ip");
                        if (jSONArrayOptJSONArray2 != null) {
                            C1A3U.LJ().LJII(jSONArrayOptJSONArray2);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDnsResolveCall", "parseHttpDnsResponse", "org/json/JSONException", ProfileManager.VERSION);
                        Logger.debug();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:101:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:104:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:61:0x013c  */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0146 A[Catch: IOException -> 0x014a, TRY_LEAVE, TryCatch #8 {IOException -> 0x014a, blocks: (B:63:0x0141, B:65:0x0146), top: B:101:0x0141 }] */
                /* JADX WARN: Removed duplicated region for block: B:73:0x016a A[Catch: JSONException -> 0x0181, TRY_ENTER, TryCatch #0 {JSONException -> 0x0181, blocks: (B:70:0x0157, B:73:0x016a, B:75:0x0173, B:74:0x0170), top: B:93:0x0157 }] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0170 A[Catch: JSONException -> 0x0181, TryCatch #0 {JSONException -> 0x0181, blocks: (B:70:0x0157, B:73:0x016a, B:75:0x0173, B:74:0x0170), top: B:93:0x0157 }] */
                /* JADX WARN: Removed duplicated region for block: B:84:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x019a A[Catch: IOException -> 0x019e, TRY_LEAVE, TryCatch #12 {IOException -> 0x019e, blocks: (B:86:0x0195, B:88:0x019a), top: B:104:0x0195 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String LIZ(java.lang.String r15) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 422
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1A3V.LIZ(java.lang.String):java.lang.String");
                }

                public final void LIZLLL(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return;
                    }
                    String strOptString = jSONObject.optString("host");
                    Logger.debug();
                    int iOptInt = jSONObject.optInt("ttl");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            String strOptString2 = jSONArrayOptJSONArray.optString(i2);
                            if (C434720GuR.LIZIZ(strOptString2)) {
                                arrayList3.add(strOptString2);
                            } else if (C434720GuR.LIZ(strOptString2)) {
                                arrayList2.add(strOptString2);
                            } else {
                                Logger.debug();
                            }
                        }
                    }
                    if (((ArrayList) this.d).contains(strOptString)) {
                        if (arrayList2.size() > 0 || arrayList3.size() > 0) {
                            DnsRecord dnsRecord = new DnsRecord(strOptString, System.currentTimeMillis(), arrayList2, arrayList3, iOptInt);
                            C1A3W c1a3w2 = this.b;
                            DnsRecord dnsRecordLIZJ = c1a3w2.LIZJ(strOptString);
                            if (dnsRecordLIZJ != null) {
                                if (C1A3U.LJ().b.get()) {
                                    QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 10);
                                    QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 12);
                                } else {
                                    QmiHandler.removeMessages2(dnsRecordLIZJ.LJFF, 13);
                                }
                            }
                            if (C1A3U.LJ().b.get()) {
                                Message messageObtain = Message.obtain();
                                messageObtain.obj = dnsRecord;
                                messageObtain.what = 12;
                                dnsRecord.LIZ(messageObtain);
                                dnsRecord.LJFF.sendMessageDelayed(messageObtain, dnsRecord.LIZLLL * 1000);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.obj = dnsRecord;
                                messageObtain2.what = 10;
                                dnsRecord.LIZ(messageObtain2);
                                dnsRecord.LJFF.sendMessageDelayed(messageObtain2, (dnsRecord.LIZLLL * 1000) + (C1A3U.LJ().i.get() * 1000));
                            } else {
                                Message messageObtain3 = Message.obtain();
                                messageObtain3.obj = dnsRecord;
                                messageObtain3.what = 13;
                                dnsRecord.LIZ(messageObtain3);
                                dnsRecord.LJFF.sendMessageDelayed(messageObtain3, dnsRecord.LIZLLL * 1000);
                            }
                            synchronized (c1a3w2.LIZ.map()) {
                                c1a3w2.LIZ.LIZJ(strOptString, dnsRecord);
                            }
                            ((ConcurrentHashMap) this.b.LIZJ).remove(strOptString);
                            ((ArrayList) this.d).remove(strOptString);
                        }
                    }
                }

                {
                    this.c = strLIZIZ;
                    this.a = str;
                    this.b = c1a3w;
                    this.f = cacheStaleReason;
                    this.h = weakHandler;
                }
            });
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                ((ConcurrentHashMap) this.f4551m.LIZJ).put(str2, futureSubmit);
                if (this.b.get()) {
                    C1A3W c1a3w2 = this.f4551m;
                    if (c1a3w2.LJI.contains(str2)) {
                        c1a3w2.LJI.remove(str2);
                    }
                }
            }
        } catch (RejectedExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.HttpDns", "submitHttpDnsResolve", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.debug();
        }
        return futureSubmit;
    }
}
