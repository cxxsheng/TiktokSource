package com.bytedance.android.live.broadcastgame.xplay.servermergecast;

import X.C04YG;
import X.C07VH;
import X.C0PA0;
import X.C1464610o6i;
import X.C643430P5m;
import X.C644570P9w;
import X.C644590P9y;
import X.InterfaceC1702406ep;
import X.InterfaceC639360Ovj;
import X.InterfaceC639380Ovl;
import X.InterfaceC639450Ovs;
import X.RunnableC644580P9x;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.xplay.XplayException;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class XplayRTCManager implements C07VH, C0PA0 {
    public final C1464610o6i a;
    public final XplayMonitorSession b;
    public final InterfaceC639360Ovj c;
    public final InterfaceC639380Ovl d;
    public C644570P9w e;
    public C644590P9y f;
    public C643430P5m g;
    public boolean h;
    public boolean i;
    public Pair<Integer, Integer> j;
    public final PublishSubject<XplayException> k;
    public Client l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5734m;
    public final long n;
    public final TransmitHandler o;
    public final RunnableC644580P9x p;
    public final Lazy q;

    @Override // X.C07VH
    public final void onStop() {
        C643430P5m c643430P5m = this.g;
        if (c643430P5m != null) {
            c643430P5m.LJIIJ.clear();
        }
        this.f5734m.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
            value.O();
        }
    }

    public final void LIZIZ() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        this.o.postDelayed(this.p, 1000L);
        if (this.h) {
            XplayLog.LIZJ("XplayRTCManager", "destroy rtc engine");
            this.h = false;
            Client client = this.l;
            if (client != null) {
                client.stop();
            }
            Client client2 = this.l;
            if (client2 != null) {
                client2.dispose();
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.O();
            }
            C643430P5m c643430P5m = this.g;
            if (c643430P5m != null) {
                c643430P5m.LJFF = false;
                c643430P5m.LJIIJ.clear();
            }
            this.g = null;
            this.d.LIZ();
        }
        this.f5734m.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(kotlin.Pair<java.lang.Integer, java.lang.Integer> r15, X.C0PAZ r16) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.servermergecast.XplayRTCManager.LIZ(kotlin.Pair, X.0PAZ):void");
    }

    public XplayRTCManager(C1464610o6i newEnv, XplayMonitorSession monitorSession, InterfaceC639360Ovj littleWindowService, InterfaceC639380Ovl xplayLittleWindowCastManager) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        Intrinsics.checkNotNullParameter(littleWindowService, "littleWindowService");
        Intrinsics.checkNotNullParameter(xplayLittleWindowCastManager, "xplayLittleWindowCastManager");
        this.a = newEnv;
        this.b = monitorSession;
        this.c = littleWindowService;
        this.d = xplayLittleWindowCastManager;
        PublishSubject<XplayException> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.k = publishSubjectCreate;
        this.f5734m = new CompositeDisposable();
        this.n = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XplayRTCManager_<init>_handler");
        this.o = transmitHandler;
        this.p = RunnableC644580P9x.a;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 51));
    }
}
