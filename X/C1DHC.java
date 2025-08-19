package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.platform.bytelink.ByteLinkMessageProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1DHC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DHC implements C1DHD {
    public final List<C1DHG> a;
    public final List<Object> b;
    public final List<Object> c;
    public final ConcurrentHashMap<String, WeakContainer<InterfaceC944980aab>> d;
    public final C1611620rvp e;
    public final long[] f;
    public int g;
    public int h;
    public final HashSet<String> i;
    public final long j;
    public final long k;
    public final C1DHF l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DHR f4689m;
    public final /* synthetic */ C1DHD n;

    @Override // X.C1DHD
    public final long LIZIZ() {
        return this.n.LIZIZ();
    }

    @Override // X.C1DHD
    public final long LIZLLL() {
        return this.n.LIZLLL();
    }

    public final void LIZ(int i, boolean z) {
        if (this.f4689m.isRunning() && !QmiHandler.hasMessages2(this.l, 5202)) {
            Message messageObtainMessage = obtainMessage(5202, Integer.valueOf(i));
            if (!z) {
                QmiHandler.removeMessages2(this.l, 5202);
                sendMessage(messageObtainMessage);
            } else {
                sendMessageDelayed(messageObtainMessage, this.j);
            }
        }
    }

    public C1DHC(C1DHR byteLinkContext, ByteLinkMessageProvider dispatcherInfo) {
        Intrinsics.checkNotNullParameter(byteLinkContext, "byteLinkContext");
        Intrinsics.checkNotNullParameter(dispatcherInfo, "dispatcherInfo");
        this.n = dispatcherInfo;
        this.f4689m = byteLinkContext;
        this.a = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = copyOnWriteArrayList;
        this.c = new CopyOnWriteArrayList();
        this.d = new ConcurrentHashMap<>();
        C1611620rvp c1611620rvp = new C1611620rvp();
        this.e = c1611620rvp;
        this.f = new long[5];
        this.h = 1;
        this.i = new HashSet<>();
        this.j = 1200L;
        this.k = 200L;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1DHF
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                long jLongValue;
                String str;
                Long longOrNull;
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1DHC c1dhc = this.r;
                c1dhc.getClass();
                int i = 1;
                switch (msg.what) {
                    case 5201:
                        if (!c1dhc.f4689m.isRunning()) {
                            return;
                        }
                        Object obj = msg.obj;
                        if (obj != null) {
                            List<C1DHG> list = (List) obj;
                            C1DHR c1dhr = c1dhc.f4689m;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("main thread receive message list, size is ");
                            sb.append(list.size());
                            c1dhr.LIZ(StringBuilderCache.release(sb));
                            C1DHR c1dhr2 = c1dhc.f4689m;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("add message list to message queue, size is ");
                            sb2.append(list.size());
                            c1dhr2.LIZ(StringBuilderCache.release(sb2));
                            for (C1DHG c1dhg : list) {
                                Map<String, String> map = c1dhg.LIZ.message_extra;
                                if (map != null && (str = map.get("random_dispatch_ms")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                                    long jLongValue2 = longOrNull.longValue();
                                    if (jLongValue2 > 0) {
                                        long jNextLong = Random.Default.nextLong(0L, jLongValue2);
                                        if (jNextLong > 0) {
                                            C1DHR c1dhr3 = c1dhc.f4689m;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("delay dispatch message: ");
                                            sb3.append(c1dhg.LIZ());
                                            sb3.append(", delay time: ");
                                            sb3.append(jNextLong);
                                            c1dhr3.LIZ(StringBuilderCache.release(sb3));
                                            c1dhc.l.sendMessageDelayed(c1dhc.l.obtainMessage(5203, c1dhg), jNextLong);
                                        }
                                    }
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Object obj2 = c1dhg.LIZIZ;
                                if (obj2 instanceof IMessage) {
                                    ((IMessage) obj2).setEnqueueDispatchTime(jCurrentTimeMillis);
                                }
                                ((ArrayList) c1dhc.a).add(c1dhg);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - c1dhc.LIZIZ();
                            if (jCurrentTimeMillis2 > 0) {
                                long[] jArr = c1dhc.f;
                                int i2 = c1dhc.g;
                                jArr[i2] = jCurrentTimeMillis2;
                                int i3 = i2 + 1;
                                c1dhc.g = i3;
                                if (i3 > 4) {
                                    c1dhc.g = 0;
                                }
                            }
                            int size = ((ArrayList) c1dhc.a).size();
                            long jLIZLLL = c1dhc.LIZLLL();
                            long j = 0;
                            for (long j2 : c1dhc.f) {
                                if (j2 > j) {
                                    j = j2;
                                }
                            }
                            C1DHR c1dhr4 = c1dhc.f4689m;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("maxTime: ");
                            sb4.append(j);
                            c1dhr4.LIZ(StringBuilderCache.release(sb4));
                            if (j <= 0) {
                                j = 200;
                            }
                            long jMin = Math.min(jLIZLLL + Math.min(j, 500L), c1dhc.k);
                            long j3 = c1dhc.j;
                            if (jMin < j3) {
                                jMin = j3;
                            }
                            C1DHR c1dhr5 = c1dhc.f4689m;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("message queue size: ");
                            sb5.append(((ArrayList) c1dhc.a).size());
                            sb5.append(", total dispatch time: ");
                            sb5.append(jMin);
                            c1dhr5.LIZ(StringBuilderCache.release(sb5));
                            int i4 = (int) ((jMin + 100) / c1dhc.j);
                            C1DHR c1dhr6 = c1dhc.f4689m;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("expect dispatch count: ");
                            sb6.append(i4);
                            c1dhr6.LIZ(StringBuilderCache.release(sb6));
                            if (size / i4 >= 1) {
                                i = (size + (i4 / 2)) / i4;
                            }
                            c1dhc.h = i;
                            C1DHR c1dhr7 = c1dhc.f4689m;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("next time dispatch size: ");
                            sb7.append(c1dhc.h);
                            c1dhr7.LIZ(StringBuilderCache.release(sb7));
                            c1dhc.LIZ(0, false);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.ss.ugc.live.sdk.platform.bytelink.data.ByteLinkDecodePacket>");
                    case 5202:
                        if (!c1dhc.f4689m.isRunning()) {
                            return;
                        }
                        int size2 = ((ArrayList) c1dhc.a).size();
                        C1DHR c1dhr8 = c1dhc.f4689m;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("before dispatch, message queue size is ");
                        sb8.append(((ArrayList) c1dhc.a).size());
                        c1dhr8.LIZ(StringBuilderCache.release(sb8));
                        Object obj3 = msg.obj;
                        if (obj3 != null) {
                            int iIntValue = ((Integer) obj3).intValue();
                            if (iIntValue <= 0) {
                                iIntValue = c1dhc.h;
                            }
                            if (size2 > iIntValue) {
                                size2 = iIntValue;
                            }
                            ArrayList arrayList = new ArrayList(((ArrayList) c1dhc.a).subList(0, size2));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C1DHG it2 = (C1DHG) it.next();
                                Intrinsics.checkNotNullExpressionValue(it2, "it");
                                C1DHR c1dhr9 = c1dhc.f4689m;
                                it2.LIZ();
                                Long l = it2.LIZ.msg_id;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                String.valueOf(jLongValue);
                                c1dhr9.getClass();
                                ALambdaS520S0200000_48 aLambdaS520S0200000_48 = new ALambdaS520S0200000_48(c1dhc, it2, 126);
                                WeakContainer<InterfaceC944980aab> weakContainer = c1dhc.d.get(it2.LIZ());
                                if (weakContainer != null && !weakContainer.isEmpty()) {
                                    Iterator<InterfaceC944980aab> it3 = weakContainer.iterator();
                                    while (it3.hasNext()) {
                                        InterfaceC944980aab listener = it3.next();
                                        Intrinsics.checkNotNullExpressionValue(listener, "listener");
                                        aLambdaS520S0200000_48.invoke$0(listener);
                                    }
                                }
                            }
                            int iMin = Math.min(arrayList.size(), arrayList.size());
                            ((ArrayList) c1dhc.a).subList(0, iMin).clear();
                            C1DHR c1dhr10 = c1dhc.f4689m;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("expect dispatch size: ");
                            sb9.append(arrayList.size());
                            sb9.append(", actual dispatch size: ");
                            sb9.append(iMin);
                            c1dhr10.LIZ(StringBuilderCache.release(sb9));
                            int size3 = arrayList.size() - iMin;
                            if (size3 > 0) {
                                c1dhc.f4689m.LIZ("schedule next dispatch immediately due to dispatch not enough");
                                c1dhc.LIZ(size3, false);
                                return;
                            }
                            C1DHR c1dhr11 = c1dhc.f4689m;
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("after dispatch, message queue size is ");
                            sb10.append(((ArrayList) c1dhc.a).size());
                            c1dhr11.LIZ(StringBuilderCache.release(sb10));
                            if (((ArrayList) c1dhc.a).size() <= 0) {
                                return;
                            }
                            c1dhc.LIZ(0, true);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                    case 5203:
                        if (!c1dhc.f4689m.isRunning()) {
                            return;
                        }
                        Object obj4 = msg.obj;
                        if (obj4 != null) {
                            C1DHG c1dhg2 = (C1DHG) obj4;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            Object obj5 = c1dhg2.LIZIZ;
                            if (obj5 instanceof IMessage) {
                                ((IMessage) obj5).setEnqueueDispatchTime(jCurrentTimeMillis3);
                            }
                            ((ArrayList) c1dhc.a).add(c1dhg2);
                            if (((ArrayList) c1dhc.a).size() <= 0) {
                                return;
                            }
                            c1dhc.LIZ(0, true);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.platform.bytelink.data.ByteLinkDecodePacket");
                    default:
                        return;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ByteLinkDispatcher_<init>");
        this.l = (C1DHF) transmitHandler;
        copyOnWriteArrayList.add(c1611620rvp);
    }
}
