package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchParams;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchRequest;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.msg.MessageState;
import com.ss.ugc.live.sdk.msg.dispatch.Dispatcher;
import com.ss.ugc.live.sdk.msg.network.IWSBridge2;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import com.ss.ugc.live.sdk.msg.network.WSState;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import com.ss.ugc.live.sdk.msg.replay.ReplayBufferConfig;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DHJ, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DHJ implements IMessageManagerV2, C1DHU, IWRDSMessageManager, IReplayMessageManager, IMessageWSDelegate {
    public final ILogger a;
    public final IMonitor b;
    public final C1DHU c;
    public final C1DKW d;
    public final InterfaceC2257451DHg e;
    public final MessageState f;
    public final C1DHQ g;
    public final IWSClient h;
    public final WSState i;
    public final C1DI4 j;
    public final C2257641DHz k;
    public final ArrayList<C1DHP<?>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Dispatcher f4690m;
    public final C2257881DIx n;
    public final C1DHL o;
    public final List<C1DHV> p;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final C1DHL getMessageConfig() {
        return this.o;
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJIIIIZZ() {
        this.f4690m.s.LJIIIIZZ();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isRunning() {
        return this.f.isRunning();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        return this.i.isWSConnected();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isPaused() {
        return Intrinsics.areEqual(this.f.a.LIZIZ(), C2258161DJz.LIZ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isReleased() {
        return Intrinsics.areEqual(this.f.a.LIZIZ(), C1DK0.LIZ);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void release() {
        this.f.a.LIZLLL(C2257501DHl.LIZ);
    }

    @Override // X.C1DHU
    public final void onInit() {
        C1DHU c1dhu = this.c;
        if (c1dhu != null) {
            c1dhu.onInit();
        }
        Iterator<C1DHP<?>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onInit();
        }
    }

    @Override // X.C1DHU
    public final void onResume() {
        C1DHU c1dhu = this.c;
        if (c1dhu != null) {
            c1dhu.onResume();
        }
        Iterator<C1DHP<?>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
        obtainMessage(2101).sendToTarget();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void startMessage() {
        if (Intrinsics.areEqual(this.f.a.LIZIZ(), C2258161DJz.LIZ)) {
            this.f.a.LIZLLL(C2257511DHm.LIZ);
        } else {
            this.f.a.LIZLLL(C2257521DHn.LIZ);
        }
    }

    @Override // X.C1DHU
    public final void onStart() {
        C1DHU c1dhu = this.c;
        if (c1dhu != null) {
            c1dhu.onStart();
        }
        Iterator<C1DHP<?>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
        obtainMessage(2101).sendToTarget();
        C2257881DIx c2257881DIx = this.n;
        if (c2257881DIx != null) {
            C1618190s6Q.LIZJ(c2257881DIx.l, "uplink client start");
            c2257881DIx.i.LJFF(c2257881DIx);
            C1DJE c1dje = new C1DJE(c2257881DIx);
            ThreadMethodProxy.start(c1dje);
            c2257881DIx.b = c1dje;
        }
    }

    @Override // X.C1DHU
    public final void onRelease() throws JSONException {
        boolean z;
        HandlerC1234290i7E handlerC1234290i7E;
        C1DHU c1dhu = this.c;
        if (c1dhu != null) {
            c1dhu.onRelease();
        }
        Iterator<C1DHP<?>> it = this.l.iterator();
        while (it.hasNext()) {
            C1DHP<?> next = it.next();
            next.a = null;
            next.onRelease();
        }
        this.d.LIZ();
        C1DI4 c1di4 = this.j;
        QmiHandler.removeCallbacksAndMessages2(c1di4.g, null);
        QmiHandler.removeCallbacksAndMessages2(c1di4.h, null);
        c1di4.g.sendMessage(c1di4.g.obtainMessage(2106, BuildConfig.BUILD_TYPE));
        QmiHandler.removeCallbacksAndMessages2(this.k.g, null);
        C2257881DIx c2257881DIx = this.n;
        if (c2257881DIx != null) {
            C1618190s6Q.LIZJ(c2257881DIx.l, "uplink release");
            c2257881DIx.i.LIZJ();
            HandlerC1234290i7E handlerC1234290i7E2 = c2257881DIx.c;
            if (handlerC1234290i7E2 != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1234290i7E2, null);
            }
            HandlerC1234290i7E handlerC1234290i7E3 = c2257881DIx.d;
            if (handlerC1234290i7E3 != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1234290i7E3, null);
            }
            HandlerC1234290i7E handlerC1234290i7E4 = c2257881DIx.e;
            if (handlerC1234290i7E4 != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1234290i7E4, null);
            }
            C1DJE c1dje = c2257881DIx.b;
            if (c1dje != null && c1dje.getLooper() != null && (handlerC1234290i7E = c2257881DIx.e) != null) {
                handlerC1234290i7E.sendEmptyMessage(C2257881DIx.p);
            }
        }
        if (this.o.LJ().LIZLLL()) {
            Dispatcher dispatcher = this.f4690m;
            C1DHY c1dhy = dispatcher.q;
            C1DHQ monitor = dispatcher.z;
            c1dhy.getClass();
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            if (c1dhy.LIZ != 0) {
                JSONObject jSONObject = new JSONObject();
                if (c1dhy.LIZIZ >= c1dhy.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("all_dispatched", z);
                jSONObject.put("use_dispatch_delegate", c1dhy.LIZJ);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("dispatch_rate", Float.valueOf(c1dhy.LIZIZ / c1dhy.LIZ));
                jSONObject2.put("receive_count", c1dhy.LIZ);
                jSONObject2.put("dispatch_count", c1dhy.LIZIZ);
                jSONObject2.put("remain_count", c1dhy.LIZ - c1dhy.LIZIZ);
                monitor.monitor("msg_dispatch_status_all", jSONObject, jSONObject2, new JSONObject());
            }
            dispatcher.e.clear();
            dispatcher.f.clear();
            ((ArrayList) dispatcher.y).clear();
            dispatcher.x.clear();
            ((CopyOnWriteArrayList) dispatcher.c).clear();
            ((CopyOnWriteArrayList) dispatcher.d).clear();
            ((CopyOnWriteArrayList) dispatcher.b).clear();
            ((ArrayList) dispatcher.a).clear();
            ((HashMap) dispatcher.r.b).clear();
            C1615880s2h c1615880s2h = dispatcher.s;
            c1615880s2h.LJIIIIZZ();
            C1605260rlZ c1605260rlZ = c1615880s2h.b;
            if (c1605260rlZ != null) {
                c1605260rlZ.LIZ.clear();
            }
            c1615880s2h.c.clear();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.f4690m.LJIIJ(onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
        this.j.f = onWSPayloadListener;
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJ(ReplayBufferConfig replayBufferConfig) {
        Intrinsics.checkNotNullParameter(replayBufferConfig, "replayBufferConfig");
        Dispatcher dispatcher = this.f4690m;
        dispatcher.getClass();
        dispatcher.s.LJ(replayBufferConfig);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        if (onFirstRequestMessageListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.c).add(onFirstRequestMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.b).add(iInterceptor);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addOnInterceptListener(OnInterceptListener onInterceptListener) {
        if (onInterceptListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.d).add(onInterceptListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage) {
        if (iMessage != null) {
            this.f4690m.LJIIIIZZ(iMessage, false);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        if (onFirstRequestMessageListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.c).remove(onFirstRequestMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.b).remove(iInterceptor);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeOnInterceptListener(OnInterceptListener onInterceptListener) {
        if (onInterceptListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            ((CopyOnWriteArrayList) dispatcher.d).remove(onInterceptListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void removeReplayMessageListener(AnonymousClass0638 anonymousClass0638) {
        if (anonymousClass0638 != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            dispatcher.LJIIJ(anonymousClass0638);
            dispatcher.s.getClass();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void stopMessage(boolean z) {
        this.f.a.LIZLLL(new C2257481DHj(z));
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i) {
        return this.f4690m.r.LIZJ(i, null);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (isWSConnected()) {
            this.i.LJIIJ(payloadItem);
            return true;
        }
        return false;
    }

    @Override // X.C1DHU
    public final void LIZ(boolean z) {
        C1DHU c1dhu = this.c;
        if (c1dhu != null) {
            c1dhu.LIZ(z);
        }
        Iterator<C1DHP<?>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LIZ(z);
        }
        obtainMessage(2102, Boolean.valueOf(z)).sendToTarget();
        Dispatcher dispatcher = this.f4690m;
        QmiHandler.removeCallbacksAndMessages2(dispatcher.f14181t, null);
        if (z) {
            dispatcher.g.clear();
            ((HashMap) dispatcher.r.b).clear();
        }
    }

    @Override // com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager
    public final void LJI(AnonymousClass0638 anonymousClass0638) {
        C1605260rlZ c1605260rlZ;
        if (anonymousClass0638 != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            Iterator<T> it = anonymousClass0638.a.iterator();
            while (it.hasNext()) {
                dispatcher.LIZJ(((Number) it.next()).intValue(), anonymousClass0638, false, null);
            }
            Iterator<T> it2 = anonymousClass0638.b.iterator();
            while (it2.hasNext()) {
                dispatcher.LJ((String) it2.next(), anonymousClass0638);
            }
            dispatcher.s.LJI(anonymousClass0638);
            C1615880s2h c1615880s2h = dispatcher.s;
            if (c1615880s2h.a && (c1605260rlZ = c1615880s2h.b) != null && c1605260rlZ.LIZ.size() > 0) {
                dispatcher.LJIIJJI(0, true);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str) {
        C1611610rvo c1611610rvo = this.f4690m.r;
        Object obj = null;
        if (str != null) {
            Object obj2 = ((HashMap) c1611610rvo.b).get(C1611610rvo.LIZIZ(str, null));
            if (obj2 instanceof IMessage) {
                obj = obj2;
            }
            return (IMessage) obj;
        }
        c1611610rvo.getClass();
        return null;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage, boolean z) {
        if (iMessage != null) {
            this.f4690m.LJIIIIZZ(iMessage, z);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(String str, OnMessageListener onMessageListener) {
        if (str != null && onMessageListener != null) {
            this.f4690m.LJ(str, onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i, String str) {
        return this.f4690m.r.LIZJ(i, str);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.f4690m.LIZJ(i, onMessageListener, false, null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(String str, OnMessageListener onMessageListener) {
        if (str != null && onMessageListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            Set<OnMessageListener> set = dispatcher.f.get(str);
            if (set != null && !set.isEmpty()) {
                set.remove(onMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.f4690m.LJFF(str, onMessageListener, true, null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str, String str2) {
        C1611610rvo c1611610rvo = this.f4690m.r;
        Object obj = null;
        if (str != null) {
            Object obj2 = ((HashMap) c1611610rvo.b).get(C1611610rvo.LIZIZ(str, str2));
            if (obj2 instanceof IMessage) {
                obj = obj2;
            }
            return (IMessage) obj;
        }
        c1611610rvo.getClass();
        return null;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            Dispatcher dispatcher = this.f4690m;
            dispatcher.getClass();
            Set<OnMessageListener> set = dispatcher.e.get(i);
            if (set != null && !set.isEmpty()) {
                set.remove(onMessageListener);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.f4690m.LIZJ(i, onMessageListener, true, null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final void fetchHistoryMessage(HistoryMessageFetchParams fetchParams, OnHistoryMessageListener onHistoryMessageListener) {
        Intrinsics.checkNotNullParameter(fetchParams, "fetchParams");
        if (onHistoryMessageListener != null) {
            HistoryMessageFetchRequest historyMessageFetchRequest = new HistoryMessageFetchRequest(fetchParams, onHistoryMessageListener);
            if (this.e.LIZIZ()) {
                C2257641DHz c2257641DHz = this.k;
                c2257641DHz.getClass();
                c2257641DHz.g.obtainMessage(10001, historyMessageFetchRequest).sendToTarget();
                return;
            }
            C1DHQ c1dhq = this.g;
            if (c1dhq.e && Intrinsics.areEqual(c1dhq.a, c1dhq.c)) {
                return;
            }
            C2257641DHz c2257641DHz2 = this.k;
            c2257641DHz2.getClass();
            c2257641DHz2.g.obtainMessage(10001, historyMessageFetchRequest).sendToTarget();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1DHJ(C1DHL config, List<? extends C1DHV> plugins) {
        C1DHL c1dhl;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.o = config;
        this.p = plugins;
        ILogger logger = config.getLogger();
        this.a = logger;
        IMonitor monitor = config.getMonitor();
        this.b = monitor;
        this.c = config.LJFF();
        C1DKW c1dkw = new C1DKW(config.LIZJ().get());
        this.d = c1dkw;
        if (!(config instanceof InterfaceC2257451DHg)) {
            c1dhl = null;
        } else {
            c1dhl = config;
        }
        InterfaceC2257451DHg interfaceC2257451DHg = (InterfaceC2257451DHg) c1dhl;
        interfaceC2257451DHg = interfaceC2257451DHg == null ? new InterfaceC2257451DHg() { // from class: X.1DHd
            @Override // X.InterfaceC2257451DHg
            public final boolean LIZIZ() {
                return false;
            }
        } : interfaceC2257451DHg;
        this.e = interfaceC2257451DHg;
        MessageState messageState = new MessageState(this, logger);
        this.f = messageState;
        C1DHQ c1dhq = new C1DHQ(logger, monitor, messageState, c1dkw, interfaceC2257451DHg);
        this.g = c1dhq;
        IWSClient iWSClientLIZLLL = config.LIZ().LIZLLL();
        iWSClientLIZLLL = iWSClientLIZLLL == null ? new IWSClient() { // from class: X.1DFj
            @Override // com.ss.ugc.live.sdk.msg.network.IWSClient
            public final C1DIP connect(String url, Map<String, String> params, C1DFY onWSListener, String str) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
                IWSBridge2 iWSBridge2 = new IWSBridge2() { // from class: X.1DFk
                    @Override // X.C1DIP
                    public final void LIZIZ(PayloadItem payloadItem) {
                        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                    }

                    @Override // X.C1DIP
                    public final void LIZJ(PayloadItem payloadItem) {
                        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                    }

                    @Override // X.C1DIP
                    public final void disconnect() {
                    }

                    @Override // X.C1DIP
                    public final boolean isWsConnected() {
                        return false;
                    }

                    @Override // com.ss.ugc.live.sdk.msg.network.IWSBridge2
                    public final void send(PayloadItem payloadItem) {
                        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
                    }
                };
                onWSListener.onWSDisconnected("empty");
                return iWSBridge2;
            }
        } : iWSClientLIZLLL;
        this.h = iWSClientLIZLLL;
        WSState wSState = new WSState(iWSClientLIZLLL);
        this.i = wSState;
        C1DI4 c1di4 = new C1DI4(this.g, this.i, config.LIZ(), this.p);
        this.j = c1di4;
        this.k = new C2257641DHz(this.g, config.LIZ());
        ArrayList<C1DHP<?>> arrayList = new ArrayList<>();
        List<C1DHP<?>> listLJII = config.LJII();
        arrayList.addAll(listLJII == null ? CollectionsKt__CollectionsKt.emptyList() : listLJII);
        this.l = arrayList;
        Dispatcher dispatcher = new Dispatcher(config.getRoomId(), c1dhq, config.LJ(), c1di4, plugins);
        this.f4690m = dispatcher;
        C1DHX c1dhxLIZIZ = config.LJI().LIZIZ();
        this.n = config.LJI().enable() ? new C2257881DIx(config.LJI(), c1dhxLIZIZ == null ? wSState : c1dhxLIZIZ, config.LIZ().LIZ(), monitor, logger) : null;
        messageState.a.LIZLLL(C2257491DHk.LIZ);
        c1dhq.b = dispatcher;
        Iterator<C1DHP<?>> it = arrayList.iterator();
        while (it.hasNext()) {
            C1DHP<?> next = it.next();
            C1DHQ messageContext = this.g;
            next.getClass();
            Intrinsics.checkNotNullParameter(messageContext, "messageContext");
            next.a = messageContext;
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
        if (onMessageListener != null) {
            this.f4690m.LJFF(str, onMessageListener, true, str2);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final void sendRequest(long j, C12Z6 c12z6, InterfaceC1626610sK0 interfaceC1626610sK0) {
        C2257881DIx c2257881DIx;
        if (c12z6 != null && interfaceC1626610sK0 != null && (c2257881DIx = this.n) != null) {
            c2257881DIx.LIZLLL(j, c12z6, interfaceC1626610sK0);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
        if (onMessageListener != null) {
            this.f4690m.LIZJ(i, onMessageListener, true, str);
        }
    }
}
