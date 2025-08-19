package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.floatview.BroadcastVideoFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.VideoFloatWindowService;
import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadCastVideoFloatWindowCallback;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457610nvQ implements InterfaceC1450430njq {
    public final Room LIZ;
    public final InterfaceC639450Ovs LIZIZ;
    public final Context LIZJ;
    public final IBroadCastVideoFloatWindowCallback LIZLLL;
    public final DataCenter LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public Disposable LJIIIZ;
    public final Lazy LJIIJ;
    public IMessageManager LJIIJJI;
    public View LJIIL;
    public CompositeDisposable LJIILIIL;
    public final TransmitHandler LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;

    @Override // X.InterfaceC1450430njq
    public final void LIZ() {
        this.LIZLLL.onFloatWindowError();
        onEnterForeground();
    }

    @Override // X.InterfaceC1450430njq
    public final void LIZIZ() {
        this.LJIILL = true;
        C1422740n1B.LIZJ("直播被暂停，请返回直播间查看详情");
    }

    public final void LJFF() {
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        Lazy<BroadcastVideoFloatWindowManager> lazy = BroadcastVideoFloatWindowManager.LIZLLL;
        BroadcastVideoFloatWindowManager.Companion.LIZ().getClass();
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.INIT);
        }
        View view = (View) this.LJI.getValue();
        if (view != null) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0O5a
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view2, Outline outline) {
                    Rect rect = new Rect(0, 0, C1621630sBy.LIZJ(125.0f), C1621630sBy.LIZJ(230.0f));
                    if (outline != null) {
                        outline.setRoundRect(rect, C1621630sBy.LIZJ(14.0f));
                    }
                }
            });
            view.setClipToOutline(true);
        }
    }

    public final void LJII() {
        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_FLOAT_WINDOW_CHANGE, "error_stop_capture");
        synchronized (this.LJIILLIIL.getValue()) {
            if (this.LJIJ) {
                this.LIZLLL.onFloatWindowError();
            }
        }
        this.LJIILJJIL.post(new Runnable() { // from class: X.0nvT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1457610nvQ c1457610nvQ = this.a;
                if (!c1457610nvQ.LJIJ || c1457610nvQ.LJIILL) {
                    return;
                }
                ALogger.i("BroadcastVideoFloatWindowWidget", "stopCapture");
                this.a.LJ();
                C1422740n1B.LIZJ("悬浮窗遇到问题，请返回直播间查看");
            }
        });
    }

    @Override // X.InterfaceC1450430njq
    public final void onEnterForeground() {
        ALogger.i("BroadcastVideoFloatWindowWidget", "onBackToDesktop");
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_live_return", new HashMap(), C274780Aj3.class, Room.class);
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1450430njq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() {
        /*
            r5 = this;
            java.lang.String r4 = "c.b.a.l.bro.flo2.bro8"
            java.lang.String r3 = "1"
            r2 = 0
            android.app.Application r1 = X.C442650HHg.LIZ()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = "power"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L3a
            android.os.PowerManager r1 = (android.os.PowerManager) r1     // Catch: java.lang.Throwable -> L3a
            boolean r0 = r1.isInteractive()     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L22
            boolean r0 = r1.isScreenOn()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L53
        L22:
            android.app.Application r1 = X.C442650HHg.LIZ()     // Catch: java.lang.Exception -> L46
            java.lang.String r0 = "keyguard"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L46
            java.lang.String r0 = "null cannot be cast to non-null type android.app.KeyguardManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L46
            android.app.KeyguardManager r1 = (android.app.KeyguardManager) r1     // Catch: java.lang.Exception -> L46
            boolean r0 = r1.inKeyguardRestrictedInputMode()     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L54
            goto L53
        L3a:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "isscrint9"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            goto L53
        L46:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "isscrloc4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            java.lang.String r0 = "BroadcastVideoFloatWindowWidget"
            com.bytedance.android.live.core.log.ALogger.e(r0, r2)
        L53:
            r2 = 1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457610nvQ.LIZLLL():boolean");
    }

    @Override // X.InterfaceC1450430njq
    public final void onDestroy() {
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        LJ();
        Lazy<BroadcastVideoFloatWindowManager> lazy = BroadcastVideoFloatWindowManager.LIZLLL;
        BroadcastVideoFloatWindowManager.Companion.LIZ().getClass();
        for (BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig : BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.values()) {
            LiveFloatWindow liveFloatWindowLJI = BroadcastVideoFloatWindowManager.LJI(broadcastAudioFloatViewConfig);
            if (liveFloatWindowLJI != null) {
                liveFloatWindowLJI.dismiss();
            }
        }
        Lazy<BroadcastVideoFloatWindowManager> lazy2 = BroadcastVideoFloatWindowManager.LIZLLL;
        BroadcastVideoFloatWindowManager.Companion.LIZ().getClass();
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.DESTROY);
        }
        try {
            ALogger.d("VideoFloatWindowService", "VideoFloatWindowService stop");
            C442650HHg.LIZ().stopService(new Intent(C442650HHg.LIZ(), (Class<?>) VideoFloatWindowService.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.flo2.vid245", "stoser", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("VideoFloatWindowService", e);
        }
    }

    public final void LJ() {
        ViewParent parent;
        LiveFloatWindow liveFloatWindowLJI;
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        if (!this.LJIJ) {
            return;
        }
        synchronized (this.LJIILLIIL.getValue()) {
            this.LJIJ = false;
        }
        this.LJIILIIL.dispose();
        Disposable disposable = this.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Lazy<BroadcastVideoFloatWindowManager> lazy = BroadcastVideoFloatWindowManager.LIZLLL;
        BroadcastVideoFloatWindowManager broadcastVideoFloatWindowManagerLIZ = BroadcastVideoFloatWindowManager.Companion.LIZ();
        broadcastVideoFloatWindowManagerLIZ.getClass();
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(BroadcastFloatContext.FloatStatus.HIDDEN);
        }
        BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig = BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_VIDEO_FLOAT_VIEW;
        LiveFloatWindow liveFloatWindowLJI2 = BroadcastVideoFloatWindowManager.LJI(broadcastAudioFloatViewConfig);
        if (liveFloatWindowLJI2 != null && liveFloatWindowLJI2.isShowing() && (liveFloatWindowLJI = BroadcastVideoFloatWindowManager.LJI(broadcastAudioFloatViewConfig)) != null) {
            liveFloatWindowLJI.dismiss();
        }
        NotificationManagerCompat notificationManagerCompat = broadcastVideoFloatWindowManagerLIZ.LIZ;
        if (notificationManagerCompat != null) {
            notificationManagerCompat.cancel(R.id.o2l);
        }
        Intent intent = new Intent(this.LIZJ, (Class<?>) VideoFloatWindowService.class);
        intent.setAction("com.bytedance.android.live.broadcast.floatview.video_action.CANCEL");
        LJI(this.LIZJ, intent);
        if (this.LIZIZ.p0().LIZIZ != 1) {
            this.LIZIZ.pause("float window live pause");
        }
        View view = this.LJIIL;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIIL);
            this.LIZIZ.C(this.LJIIL);
            viewGroup.addView(this.LJIIL);
        }
        IMessageManager iMessageManager = this.LJIIJJI;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this.LJIIJ.getValue());
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(System.currentTimeMillis() - this.LJIIZILJ));
        iLiveLoggerLIZLLL.sendLog("livesdk_mini_window_live_take_duration", map, C274780Aj3.class, Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x030f A[PHI: r2
      0x030f: PHI (r2v6 android.app.Notification) = (r2v5 android.app.Notification), (r2v10 android.app.Notification) binds: [B:73:0x02a0, B:83:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1450430njq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEnterBackground() {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457610nvQ.onEnterBackground():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    @Override // X.InterfaceC1450430njq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r16) {
        /*
            r15 = this;
            java.lang.String r0 = "state"
            r6 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r15.LJIJ
            if (r0 != 0) goto Lc
            return
        Lc:
            boolean r0 = r15.LJIILL
            if (r0 == 0) goto L11
            return
        L11:
            java.lang.String r0 = android.telephony.TelephonyManager.EXTRA_STATE_IDLE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r4 = 0
            java.lang.String r3 = "float window"
            java.lang.String r2 = "status_msg"
            java.lang.String r1 = "phone"
            java.lang.String r5 = "phone state change"
            if (r0 == 0) goto L78
            X.0Ovs r11 = r15.LIZIZ
            r7 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11)
            if (r0 != 0) goto L74
            r0 = 1
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r6 = 0
            r12[r6] = r5
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11, r12)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r14.<init>(r6, r0)
            r0 = 1449505294(0x5665b20e, float:6.3138225E13)
            r14.setHashTokenValue(r0)
            r14.psm = r6
            r8 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r9 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r10 = "resume"
            java.lang.String r13 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L74
        L60:
            java.lang.String r0 = "ttlive_resume_live"
            X.0aa5 r0 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r0, r4, r4, r4)
            r0.LIZJ(r1)
            r0.LJIIIIZZ(r3, r2)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r0.LIZ()
            r0.LIZ()
        L73:
            return
        L74:
            r11.resume(r5)
            goto L60
        L78:
            java.lang.String r0 = android.telephony.TelephonyManager.EXTRA_STATE_OFFHOOK
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L73
            X.0Ovs r0 = r15.LIZIZ
            r0.pause(r5)
            java.lang.String r0 = "ttlive_pause_live"
            X.0aa5 r0 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r0, r4, r4, r4)
            r0.LIZJ(r1)
            r0.LJIIIIZZ(r3, r2)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r0.LIZ()
            r0.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457610nvQ.LIZJ(java.lang.String):void");
    }

    public static void LJI(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 34) {
                if (i >= 26) {
                    context.startForegroundService(intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.flo2.bro8", "stsersaf1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C1457610nvQ(Room room, InterfaceC639450Ovs liveStream, Context context, C1450410njo liveBroadcastCallback, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveBroadcastCallback, "liveBroadcastCallback");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = room;
        this.LIZIZ = liveStream;
        this.LIZJ = context;
        this.LIZLLL = liveBroadcastCallback;
        this.LJ = dataCenter;
        this.LJFF = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 152));
        this.LJI = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 150));
        this.LJII = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 151));
        this.LJIIIIZZ = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 149));
        this.LJIIJ = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 153));
        this.LJIILIIL = new CompositeDisposable();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BroadcastVideoFloatWindowWidget_<init>_mainHandler");
        this.LJIILJJIL = transmitHandler;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(135));
    }
}
