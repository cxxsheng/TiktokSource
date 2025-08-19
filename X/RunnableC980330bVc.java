package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.netecho.Netecho;
import com.bytedance.netecho.result.DnsResolveResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.network.observer.NetworkState;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC980330bVc implements Runnable {
    public CallbackRunnable _d_p;
    public final ArrayList<InterfaceC980320bVb> a;
    public final CopyOnWriteArrayList<Pair<Function2<NetworkState, HashMap<String, HashMap<String, Object>>, Unit>, Function1<HashMap<String, Object>, Unit>>> b;
    public final CopyOnWriteArrayList<Long> c;
    public final HashMap<String, HashMap<String, Object>> d;
    public final HashMap<String, C959670ayI> e;
    public final C980350bVe f;
    public final C980390bVi g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        String str;
        String[] strArrLJFF = this.f.LJFF();
        final long jLIZIZ = this.f.LIZIZ();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CountDownLatch(strArrLJFF.length);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new ConcurrentHashMap();
        for (final String str2 : strArrLJFF) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.02aG
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    DnsResolveResult dnsResolveResult;
                    try {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() == 2 && 1 <= (i = Integer.parseInt((String) listSplit$default.get(1))) && 65534 >= i) {
                            ((ConcurrentHashMap) objectRef2.element).put(str2, new Pair(Netecho.INSTANCE.resolveDns((String) listSplit$default.get(0), jLIZIZ), Integer.valueOf(i)));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dns return ");
                            Pair pair = (Pair) ((ConcurrentHashMap) objectRef2.element).get(str2);
                            Integer num = null;
                            if (pair != null) {
                                dnsResolveResult = (DnsResolveResult) pair.getFirst();
                            } else {
                                dnsResolveResult = null;
                            }
                            sb.append(dnsResolveResult);
                            sb.append(" ");
                            Pair pair2 = (Pair) ((ConcurrentHashMap) objectRef2.element).get(str2);
                            if (pair2 != null) {
                                num = (Integer) pair2.getSecond();
                            }
                            sb.append(num);
                            StringBuilderCache.release(sb);
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            }));
        }
        try {
            ((CountDownLatch) objectRef.element).await(jLIZIZ + 1000, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.n.ob.DetectTask", "parseTargetList", "java/lang/Exception", ProfileManager.VERSION);
        }
        for (Map.Entry entry : ((ConcurrentHashMap) objectRef2.element).entrySet()) {
            DnsResolveResult dnsResolveResult = (DnsResolveResult) ((Pair) entry.getValue()).getFirst();
            this.d.put(entry.getKey(), new HashMap());
            HashMap<String, Object> map = this.d.get(entry.getKey());
            if (map != null) {
                map.put("dns_result", dnsResolveResult);
            }
            if (dnsResolveResult.getSuccess() && dnsResolveResult.getIp() != null) {
                HashMap<String, C959670ayI> map2 = this.e;
                Object key = entry.getKey();
                String ip = ((DnsResolveResult) ((Pair) entry.getValue()).getFirst()).getIp();
                if (ip == null) {
                    Intrinsics.throwNpe();
                }
                map2.put(key, new C959670ayI(ip, ((Number) ((Pair) entry.getValue()).getSecond()).intValue()));
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NetworkState networkState = NetworkState.UNKNOWN_STATUS;
        try {
            Iterator<InterfaceC980320bVb> it = this.a.iterator();
            long jCurrentTimeMillis2 = -1;
            long jCurrentTimeMillis3 = -1;
            while (it.hasNext()) {
                InterfaceC980320bVb next = it.next();
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                C980310bVa c980310bVaLIZ = next.LIZ();
                if (next instanceof C980290bVY) {
                    jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis4;
                } else if (next instanceof C980300bVZ) {
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis4;
                }
                if (!Thread.interrupted()) {
                    networkState = c980310bVaLIZ.LIZIZ;
                    if (!c980310bVaLIZ.LIZ) {
                        break;
                    }
                } else {
                    return;
                }
            }
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            if (networkState == NetworkState.NETWORK_GOOD) {
                C980340bVd.LIZ = jCurrentTimeMillis5;
            }
            if (networkState == NetworkState.NO_NETWORK && this.e.size() == 0) {
                networkState = NetworkState.UNKNOWN_STATUS;
                str = "2";
            } else {
                str = null;
            }
            long j = jCurrentTimeMillis5 - jCurrentTimeMillis;
            if (j > this.f.LIZLLL() + this.f.LJI() + 3000) {
                try {
                    networkState = NetworkState.UNKNOWN_STATUS;
                    str = "3";
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.n.ob.DetectTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            this.d.put("extra_info", C980380bVh.LIZ(str, this.g));
            Iterator<Pair<Function2<NetworkState, HashMap<String, HashMap<String, Object>>, Unit>, Function1<HashMap<String, Object>, Unit>>> it2 = this.b.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                Pair<Function2<NetworkState, HashMap<String, HashMap<String, Object>>, Unit>, Function1<HashMap<String, Object>, Unit>> next2 = it2.next();
                next2.getFirst().invoke(networkState, this.d);
                if (!z) {
                    HashMap<String, Object> map3 = new HashMap<>();
                    map3.put("network_status", String.valueOf(networkState.ordinal()));
                    map3.put("detect_start", Long.valueOf(jCurrentTimeMillis));
                    if (jCurrentTimeMillis2 != -1) {
                        map3.put("tcp_cost", Long.valueOf(jCurrentTimeMillis2));
                    }
                    if (jCurrentTimeMillis3 != -1) {
                        map3.put("ping_cost", Long.valueOf(jCurrentTimeMillis3));
                    }
                    map3.put("total_cost", Long.valueOf(j));
                    map3.put("network_status_detail", this.d);
                    next2.getSecond().invoke(map3);
                    z = true;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public RunnableC980330bVc(C980350bVe c980350bVe, C980390bVi c980390bVi) {
        this.f = c980350bVe;
        this.g = c980390bVi;
        ArrayList<InterfaceC980320bVb> arrayList = new ArrayList<>();
        this.a = arrayList;
        this.b = new CopyOnWriteArrayList<>();
        this.c = new CopyOnWriteArrayList<>();
        HashMap<String, HashMap<String, Object>> map = new HashMap<>();
        this.d = map;
        HashMap<String, C959670ayI> map2 = new HashMap<>();
        this.e = map2;
        arrayList.add(new C980290bVY(map2, map, c980350bVe.LIZLLL()));
        arrayList.add(new C980300bVZ(map2, map, c980350bVe.LJI()));
    }
}
