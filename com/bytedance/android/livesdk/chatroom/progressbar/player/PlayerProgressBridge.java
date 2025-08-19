package com.bytedance.android.livesdk.chatroom.progressbar.player;

import X.AnonymousClass0701;
import X.C07JV;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1675206aR;
import X.InterfaceC1702406ep;
import X.InterfaceC1716106h2;
import X.InterfaceC1831706zg;
import X.InterfaceC1831906zi;
import X.RunnableC1831606zf;
import X.RunnableC1831806zh;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayerProgressBridge implements InterfaceC1716106h2 {
    public final C1718006hL LIZ;
    public final long LIZIZ;
    public final DataCenter LIZJ;
    public final LifecycleOwner LIZLLL;
    public final InterfaceC1831906zi LJ;
    public long LJFF;
    public long LJI;
    public final TransmitHandler LJII;
    public CompositeDisposable LJIIIIZZ;
    public final IRoom LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final List<InterfaceC1831706zg> LJIJ;
    public final RunnableC1831606zf LJIJI;
    public final RunnableC1831806zh LJIJJ;

    public static ILivePlayerClient LIZJ() {
        return AnonymousClass0701.LJIILL().currentClient();
    }

    public static IRoomEventHub LIZLLL() {
        ILivePlayerClient iLivePlayerClientLIZJ = LIZJ();
        if (iLivePlayerClientLIZJ != null) {
            return iLivePlayerClientLIZJ.getEventHub();
        }
        return null;
    }

    @Override // X.InterfaceC1716106h2
    public final void clear() {
        ((ArrayList) this.LJIJ).clear();
        this.LJIIIIZZ.dispose();
        QmiHandler.removeCallbacks2(this.LJII, this.LJIJI);
        QmiHandler.removeCallbacks2(this.LJII, this.LJIJJ);
    }

    @Override // X.InterfaceC1716106h2
    public final void start() {
        boolean zAreEqual;
        InterfaceC1616790s4A<Long> interfaceC1616790s4AJl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        MutableLiveData<String> seiUpdate;
        InterfaceC1702406ep<Long> interfaceC1702406epLIZLLL;
        Long value;
        ILivePlayerClient iLivePlayerClientLIZJ;
        MutableLiveData<Boolean> playing;
        if (LIZJ() == null) {
            return;
        }
        IRoomEventHub iRoomEventHubLIZLLL = LIZLLL();
        if (iRoomEventHubLIZLLL != null && (playing = iRoomEventHubLIZLLL.getPlaying()) != null) {
            zAreEqual = Intrinsics.areEqual(playing.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String value2 = null;
        if (zAreEqual) {
            LJFF();
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.LIZJ, null);
            if (c07jvLJIJI != null && (interfaceC1702406epLIZLLL = c07jvLJIJI.LIZLLL()) != null && (value = interfaceC1702406epLIZLLL.getValue()) != null && value.longValue() > 0 && (iLivePlayerClientLIZJ = LIZJ()) != null) {
                iLivePlayerClientLIZJ.setLiveRoomState(true);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init sei = ");
        IRoomEventHub iRoomEventHubLIZLLL2 = LIZLLL();
        if (iRoomEventHubLIZLLL2 != null && (seiUpdate = iRoomEventHubLIZLLL2.getSeiUpdate()) != null) {
            value2 = seiUpdate.getValue();
        }
        sb.append(value2);
        ALogger.i("PlayerProgressBridge", StringBuilderCache.release(sb));
        ILivePlayerClient iLivePlayerClientLIZJ2 = LIZJ();
        if (iLivePlayerClientLIZJ2 != null) {
            iLivePlayerClientLIZJ2.enableRTMPauseUseStop(false);
        }
        IRoomEventHub iRoomEventHubLIZLLL3 = LIZLLL();
        if (iRoomEventHubLIZLLL3 != null) {
            iRoomEventHubLIZLLL3.getPlaying().observe(this.LIZLLL, new AObjectS143S0100000_3(this, 29));
            iRoomEventHubLIZLLL3.getStopped().observe(this.LIZLLL, new AObjectS143S0100000_3(this, 30));
            iRoomEventHubLIZLLL3.getSeiUpdate().observe(this.LIZLLL, new AObjectS143S0100000_3(this, 31));
        }
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1675206aR.class);
        Intrinsics.checkNotNull(objProvideService);
        InterfaceC1675206aR interfaceC1675206aR = (InterfaceC1675206aR) objProvideService;
        NextLiveData<Boolean> nextLiveDataLIZIZ = interfaceC1675206aR.LIZIZ(this.LIZJ);
        if (nextLiveDataLIZIZ != null) {
            nextLiveDataLIZIZ.observe(this.LIZLLL, new AObjectS143S0100000_3(this, 28));
        }
        this.LJIIIIZZ = new CompositeDisposable();
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, interfaceC1675206aR, 34), 135))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJIIIIZZ);
        }
        C1718006hL c1718006hL2 = this.LIZ;
        if (c1718006hL2 != null && (interfaceC1616790s4AJl1 = c1718006hL2.jl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AJl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 228), 135))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIIIZZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0235 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0116 A[LOOP:0: B:36:0x0110->B:38:0x0116, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021f A[LOOP:4: B:70:0x0219->B:72:0x021f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge.LJFF():void");
    }

    @Override // X.InterfaceC1716106h2
    public final void LIZIZ(PlayerProgressBarWidget.PlayerProgressListener observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LJIJ).add(observer);
    }

    public final void LJ(boolean z) {
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis() - this.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last seek duration:");
        sb.append(jCurrentTimeMillis);
        sb.append(",isAtLatest:");
        sb.append(z);
        ALogger.i("PlayerProgressBridge", StringBuilderCache.release(sb));
        AnonymousClass0701.LJIIJJI().sendLog("livesdk_live_seek_duration", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis))), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r6 = "PlayerProgressBridge"
            if (r11 != 0) goto L5
            return
        L5:
            boolean r0 = r10.LJIIJ
            if (r0 != 0) goto Lc5
            boolean r0 = r10.LJIIL
            if (r0 != 0) goto Lc5
            com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE     // Catch: org.json.JSONException -> La6
            org.json.JSONObject r3 = r0.getRawSeiJsonObject(r11)     // Catch: org.json.JSONException -> La6
            java.lang.String r2 = "ts"
            r0 = -1
            long r4 = r3.optLong(r2, r0)     // Catch: org.json.JSONException -> La6
            X.06hL r3 = r10.LIZ     // Catch: org.json.JSONException -> La6
            r7 = 0
            if (r3 == 0) goto L3a
            boolean r2 = r3.isCleared()     // Catch: org.json.JSONException -> La6
            if (r2 != 0) goto L3a
            X.04Zt r2 = r3.Zk1()     // Catch: org.json.JSONException -> La6
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r2.getValue()     // Catch: org.json.JSONException -> La6
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: org.json.JSONException -> La6
            boolean r2 = r2.booleanValue()     // Catch: org.json.JSONException -> La6
            r8 = 1
            if (r2 != r8) goto L3a
            goto L3b
        L3a:
            r8 = 0
        L3b:
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L40
            return
        L40:
            long r2 = r10.LIZIZ     // Catch: org.json.JSONException -> La6
            long r0 = r4 - r2
            r10.LJFF = r0     // Catch: org.json.JSONException -> La6
            if (r8 == 0) goto L4a
            r10.LJI = r0     // Catch: org.json.JSONException -> La6
        L4a:
            java.util.List<X.06zg> r0 = r10.LJIJ     // Catch: org.json.JSONException -> La6
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: org.json.JSONException -> La6
            java.util.Iterator r9 = r0.iterator()     // Catch: org.json.JSONException -> La6
        L52:
            boolean r0 = r9.hasNext()     // Catch: org.json.JSONException -> La6
            if (r0 == 0) goto L66
            java.lang.Object r8 = r9.next()     // Catch: org.json.JSONException -> La6
            X.06zg r8 = (X.InterfaceC1831706zg) r8     // Catch: org.json.JSONException -> La6
            long r2 = r10.LJFF     // Catch: org.json.JSONException -> La6
            long r0 = r10.LJI     // Catch: org.json.JSONException -> La6
            r8.onProgressUpdate(r2, r0)     // Catch: org.json.JSONException -> La6
            goto L52
        L66:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r10.LIZJ     // Catch: org.json.JSONException -> La6
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r0, r7)     // Catch: org.json.JSONException -> La6
            if (r0 == 0) goto L80
            X.04Zt r3 = r0.LJJ()     // Catch: org.json.JSONException -> La6
            if (r3 == 0) goto L80
            X.04W4 r2 = new X.04W4     // Catch: org.json.JSONException -> La6
            long r0 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> La6
            r2.<init>(r4, r0)     // Catch: org.json.JSONException -> La6
            r3.setValue(r2)     // Catch: org.json.JSONException -> La6
        L80:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: org.json.JSONException -> La6
            java.lang.String r0 = "currentTime form sei "
            r2.append(r0)     // Catch: org.json.JSONException -> La6
            long r0 = r10.LJFF     // Catch: org.json.JSONException -> La6
            r2.append(r0)     // Catch: org.json.JSONException -> La6
            java.lang.String r0 = ", time str:"
            r2.append(r0)     // Catch: org.json.JSONException -> La6
            int r0 = X.C1828606zB.LIZ     // Catch: org.json.JSONException -> La6
            long r0 = r10.LJFF     // Catch: org.json.JSONException -> La6
            java.lang.String r0 = X.C1828606zB.LIZ(r0)     // Catch: org.json.JSONException -> La6
            r2.append(r0)     // Catch: org.json.JSONException -> La6
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: org.json.JSONException -> La6
            com.bytedance.android.live.core.log.ALogger.i(r6, r0)     // Catch: org.json.JSONException -> La6
            return
        La6:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.pro35.pl.pla38"
            java.lang.String r2 = "osei"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "jsonException for sei:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.w(r6, r0)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge.LJI(java.lang.String):void");
    }

    @Override // X.InterfaceC1716106h2
    public final void LIZ(long j, long j2, boolean z) {
        AnonymousClass0701.LJIILL().LIZLLL(j, j2, z);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.06zh] */
    public PlayerProgressBridge(C1718006hL c1718006hL, long j, DataCenter dataCenter, LifecycleOwner owner, InterfaceC1831906zi config) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = c1718006hL;
        this.LIZIZ = j;
        this.LIZJ = dataCenter;
        this.LIZLLL = owner;
        this.LJ = config;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerProgressBridge_<init>_handler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = new CompositeDisposable();
        this.LJIIIZ = DataCenterExtensionsKt.LJ(dataCenter);
        this.LJIILJJIL = "";
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 94));
        this.LJIJ = new ArrayList();
        this.LJIJI = new RunnableC1831606zf(this);
        this.LJIJJ = new Runnable() { // from class: X.06zh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJI.run();
            }
        };
    }
}
