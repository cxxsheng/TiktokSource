package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C0HI1;
import X.C0PM0;
import X.C0QCN;
import X.C0QI6;
import X.C0QK2;
import X.C1439690nSW;
import X.C1454900nr3;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C442650HHg;
import X.C630620Ohd;
import X.C631010OiG;
import X.C657130PjI;
import X.C672110QHu;
import X.C672130QHw;
import X.C672420QIz;
import X.C917970Zt2;
import X.InterfaceC1439640nSR;
import X.InterfaceC1439650nSS;
import X.InterfaceC1447900nfl;
import X.InterfaceC1447920nfn;
import X.InterfaceC1450140njN;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1625206Hv;
import X.InterfaceC1702406ep;
import X.InterfaceC316240CLb;
import X.InterfaceC637850OtI;
import X.InterfaceC639450Ovs;
import X.InterfaceC672480QJf;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.monitor.AnchorPerformanceMonitor;
import com.bytedance.android.live.broadcast.stream.AuthUtils;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastSilentHelper;
import com.bytedance.android.live.broadcast.utils.LiveStreamCallbackImpl;
import com.bytedance.android.live.broadcast.widget.StreamWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.config.HEART_BEAT_ENABLE;
import com.bytedance.android.livesdk.config.HEART_BEAT_RATE;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS;
import com.bytedance.android.livesdk.config.LIVE_PUSH_STREAM_SIZE_OPT;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class StreamWidget extends LiveWidget implements InterfaceC672480QJf, InterfaceC1450140njN {
    public final StreamUrlExtra a;
    public final String b;
    public final LiveMode c;
    public final C0QK2 d;
    public final Pair<Integer, Integer> e;
    public InterfaceC1447920nfn f;
    public InterfaceC1447900nfl g;
    public C0QCN h;
    public InterfaceC639450Ovs i;
    public C0HI1 j;
    public Boolean k;
    public final LiveBroadcastSilentHelper l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5704m;
    public C0QI6 n;
    public AnchorPerformanceMonitor o;
    public final InterfaceC637850OtI p;
    public EffectLiveBroadcastActivityProxy q;
    public final C657130PjI r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5705t;
    public C631010OiG u;
    public final C672420QIz v;
    public final CompositeDisposable w;

    public C0PM0 Lg() {
        return null;
    }

    @Override // X.InterfaceC1450140njN
    public void R7() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3bd5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void p2() {
    }

    @Override // X.InterfaceC1453980npZ
    public void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
    }

    public void th(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
    }

    public abstract C630620Ohd uh(C630620Ohd c630620Ohd);

    @Override // X.InterfaceC1453980npZ
    public void v4(FrameLayout frameLayout, FragmentManager fragmentManager) {
    }

    public void vx() {
    }

    @Override // X.InterfaceC1453980npZ
    public void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
    }

    @Override // X.InterfaceC1450140njN
    public final EffectLiveBroadcastActivityProxy D9() {
        return this.q;
    }

    @Override // X.InterfaceC1450140njN
    public final InterfaceC316240CLb B3() {
        InterfaceC1625206Hv interfaceC1625206Hv = this.n;
        Intrinsics.checkNotNull(interfaceC1625206Hv, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory");
        return (InterfaceC316240CLb) interfaceC1625206Hv;
    }

    public final InterfaceC1447900nfl Ig() {
        InterfaceC1447900nfl interfaceC1447900nfl = this.g;
        if (interfaceC1447900nfl != null) {
            return interfaceC1447900nfl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
        return null;
    }

    @Override // X.InterfaceC1450140njN
    public final void LLIILII() {
        C631010OiG c631010OiG = this.u;
        if (c631010OiG != null) {
            c631010OiG.LIZIZ();
        }
        this.u = null;
        C0QI6 c0qi6 = this.n;
        if (c0qi6 != null) {
            c0qi6.LLIILII();
        }
    }

    @Override // X.InterfaceC1450140njN
    public final Map<String, View> zA() {
        HashMap map = new HashMap();
        View viewFindViewById = findViewById(R.id.ult);
        if (viewFindViewById != null) {
            map.put("PREVIEW_SURFACE_VIEW", viewFindViewById);
        }
        return map;
    }

    @Override // X.InterfaceC1450140njN
    public final List<View> xC() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(findViewById(R.id.uiy));
        arrayList.add(findViewById(R.id.ulv));
        arrayList.add(findViewById(R.id.ulu));
        return arrayList;
    }

    @Override // X.InterfaceC672480QJf
    public final void Uf() {
        InterfaceC1702406ep<ViewModel> interfaceC1702406epSl1;
        Object obj;
        if (!this.s) {
            this.f5705t = true;
            return;
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (roomContextLIZ != null && (interfaceC1702406epSl1 = roomContextLIZ.Sl1()) != null && (obj = (ViewModel) interfaceC1702406epSl1.getValue()) != null && (obj instanceof InterfaceC1583400rCJ)) {
            ((InterfaceC1583400rCJ) obj).getLiveStream().LIZLLL(this.i);
        }
        LiveBroadcastSilentHelper liveBroadcastSilentHelper = this.l;
        LiveMode liveMode = this.c;
        liveBroadcastSilentHelper.getClass();
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        liveBroadcastSilentHelper.LIZIZ = System.currentTimeMillis();
        liveBroadcastSilentHelper.LIZJ = liveMode;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        super.onDestroy();
        if (C917970Zt2.LJIIIZ.getValue().isAudioDecoderEnabled() && (interfaceC639450Ovs = this.i) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
            liveCore.setAudioDecodedDataListener(null);
        }
        C0HI1 c0hi1 = this.j;
        if (c0hi1 != null) {
            c0hi1.stop();
        }
        this.j = null;
        AnchorPerformanceMonitor anchorPerformanceMonitor = this.o;
        if (anchorPerformanceMonitor != null) {
            anchorPerformanceMonitor.LJ.clear();
        }
        this.o = null;
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.i;
        if (interfaceC639450Ovs2 != null) {
            interfaceC639450Ovs2.release();
        }
        this.l.LIZJ();
        this.w.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.optimizer.live.sdk.dns.DnsOptimizer Jg() {
        /*
            r4 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getIDns is start DNS_OPT_METHOD: "
            r2.append(r0)
            X.0QIj r1 = X.C672260QIj.LIZ
            java.lang.Object r0 = r1.getValue()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r2 = "StreamWidget"
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            java.lang.Object r0 = r1.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L92
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L92
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            X.0aTy r0 = r0.config()
            X.1HMV r0 = r0.LLIIJI()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L52
            X.0QJF r0 = X.C0QJF.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L52
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.ss.android.common.util.NetworkUtils.isWifi(r0)
            if (r0 == 0) goto L92
        L52:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getIDns is start mDnsOptimizerImpl: "
            r1.append(r0)
            X.0HI1 r0 = r4.j
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            X.0HI1 r0 = r4.j
            if (r0 == 0) goto L6e
            r0.stop()
        L6e:
            X.0HI1 r0 = new X.0HI1
            r0.<init>()
            r4.j = r0
            r0.start()
            X.0HI1 r0 = r4.j
            if (r0 == 0) goto L92
            com.ss.optimizer.live.sdk.dns.DnsOptimizer r3 = r0.LIZ
        L7e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getIDns is finish iDns: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            return r3
        L92:
            r3 = 0
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StreamWidget.Jg():com.ss.optimizer.live.sdk.dns.DnsOptimizer");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    @Override // X.InterfaceC672480QJf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y8() {
        /*
            r11 = this;
            X.0Ovs r7 = r11.i
            r2 = -689433975(0xffffffffd6e81289, float:-1.27583153E14)
            java.lang.String r1 = "()V"
            r0 = 0
            if (r7 == 0) goto L3d
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L89
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L89
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stop"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r3 = r3.isIntercept()
            if (r3 == 0) goto L89
        L3d:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r11.c
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r3 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.AUDIO
            if (r4 == r3) goto L51
            X.0QIt r3 = X.C672360QIt.LIZ
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L88
        L51:
            X.0Ovs r7 = r11.i
            if (r7 == 0) goto L88
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L8d
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L8d
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L8d
        L88:
            return
        L89:
            r7.stop()
            goto L3d
        L8d:
            r7.stopVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StreamWidget.y8():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(45:0|2|(1:53)(1:6)|7|(2:9|(1:11)(1:51))(1:52)|12|(1:14)(1:50)|15|(1:17)|18|(1:20)|21|(1:23)|24|(1:26)|27|(1:29)|30|(1:32)(1:49)|33|(1:35)(25:46|(1:48)|37|(1:39)(1:45)|40|(1:42)(1:44)|43|134|54|132|55|56|(1:58)|59|(1:61)(1:83)|62|(1:66)|67|(17:69|(1:82)|71|(1:73)|74|(1:80)|81|84|136|85|(1:89)|90|(1:94)|95|(1:97)|111|(2:113|(1:115)))(0)|116|(2:118|(1:120))|121|(2:123|(1:125))|126|(1:139)(2:130|131))|36|37|(0)(0)|40|(0)(0)|43|134|54|132|55|56|(0)|59|(0)(0)|62|(2:64|66)|67|(0)(0)|116|(0)|121|(0)|126|(2:128|139)(1:138)) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0449, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x044a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.l.bro.w.str13", "inlivstr1", "java/lang/NoClassDefFoundError", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("StreamWidget", "MediaEngineFactory init", r4);
        Ig().LJIIJJI(getContext(), "StreamWidget", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0460, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0462, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0463, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.l.bro.w.str13", "inlivstr1", "java/lang/UnsatisfiedLinkError", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("StreamWidget", "MediaEngineFactory init", r4);
        Ig().LJIIJJI(getContext(), "StreamWidget", r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03ac  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StreamWidget.onCreate():void");
    }

    public void J2(C672130QHw event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void T2(C672110QHu event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC672480QJf
    public final void Y2(boolean z) {
        this.l.LIZLLL(z);
    }

    public void onPkStateChanged(LinkCrossRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public LiveStreamCallbackImpl Kg(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        LiveMode liveMode = this.c;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new LiveStreamCallbackImpl(liveStream, liveMode, dataCenter, this.d, new StreamWidget$getLiveStreamCallbackImpl$1(this), this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS.INSTANCE.getValue().booleanValue()) {
            Object systemService = C442650HHg.LIZ().getSystemService("display");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            Display display = ((DisplayManager) systemService).getDisplay(0);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            if (displayMetrics.heightPixels >= displayMetrics.widthPixels) {
                GlobalHandler.LJFF(new Runnable() { // from class: X.0QIh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        View viewFindViewById = this.a.findViewById(R.id.ulv);
                        FrameLayout.LayoutParams layoutParams2 = null;
                        if (viewFindViewById != null) {
                            layoutParams = viewFindViewById.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof FrameLayout.LayoutParams) {
                            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        }
                        if (layoutParams2 != null && layoutParams2.leftMargin == 0 && layoutParams2.rightMargin == 0) {
                            return;
                        }
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams3.leftMargin = 0;
                        layoutParams3.rightMargin = 0;
                        View viewFindViewById2 = this.a.findViewById(R.id.ulv);
                        if (viewFindViewById2 == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById2, layoutParams3);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1450140njN
    public final void sp(int i) {
        findViewById(R.id.e87).setVisibility(i);
        findViewById(R.id.e8__res_0x7f0a25f3).setVisibility(i);
        findViewById(R.id.e86).setVisibility(i);
        findViewById(R.id.e89).setVisibility(i);
    }

    public void wC(Room room) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        IInputVideoStream originInputVideoStream;
        Intrinsics.checkNotNullParameter(room, "room");
        this.s = true;
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.i;
        if (interfaceC639450Ovs2 != null) {
            if (DouPlusUtil.LJIIIZ(room, this.dataCenter)) {
                interfaceC639450Ovs2.q0();
            }
            LiveCore.Builder builder = interfaceC639450Ovs2.getLiveCore().getBuilder();
            String idStr = room.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            builder.setLiveAuthString(AuthUtils.LIZ(idStr));
            if (HEART_BEAT_ENABLE.INSTANCE.getValue().booleanValue()) {
                Long value = HEART_BEAT_RATE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((InterfaceC918970Zue) C1631590sS2.LIZLLL(value.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS102S0100000_15((Function1) new ALambdaS503S0200000_30(room, this, 48), 33), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(32), 33));
            }
        }
        if (LIVE_PUSH_STREAM_SIZE_OPT.INSTANCE.getValue().booleanValue() && this.c == LiveMode.VIDEO && (((roomSpecificSceneTypeInfo = room.sceneTypeInfo) == null || roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() != 1) && (interfaceC639450Ovs = this.i) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null)) {
            VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
            videoMixerDescriptionFILL.setMode(2);
            originInputVideoStream.setMixerDescription(videoMixerDescriptionFILL);
        }
        if (this.f5705t) {
            Uf();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0PjI] */
    public StreamWidget(StreamUrlExtra streamUrlExtra, String str, LiveMode liveMode, C0QK2 mBroadcastShellFragment, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(mBroadcastShellFragment, "mBroadcastShellFragment");
        this.a = streamUrlExtra;
        this.b = str;
        this.c = liveMode;
        this.d = mBroadcastShellFragment;
        this.e = pair;
        BroadcastService.Companion.getClass();
        C1439690nSW c1439690nSWLIZ = ((C1454900nr3) BroadcastService.diComponent).LIZ();
        InterfaceC1447920nfn interfaceC1447920nfn = c1439690nSWLIZ.LIZ.LJ.get();
        Intrinsics.checkNotNullParameter(interfaceC1447920nfn, "<set-?>");
        this.f = interfaceC1447920nfn;
        InterfaceC1447900nfl interfaceC1447900nfl = c1439690nSWLIZ.LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1447900nfl, "<set-?>");
        this.g = interfaceC1447900nfl;
        this.h = c1439690nSWLIZ.LIZ.LJIIJ.get();
        this.l = new LiveBroadcastSilentHelper();
        this.p = new InterfaceC637850OtI() { // from class: X.0QIi
            @Override // X.InterfaceC637850OtI
            public final void LIZIZ(int i, int i2, int i3, int i4, long j, EGLContext eGLContext) {
                StreamWidget streamWidget = this.a;
                if (!streamWidget.f5704m) {
                    streamWidget.f5704m = true;
                }
                InterfaceC639450Ovs interfaceC639450Ovs = streamWidget.i;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.D(i, i3, i4, j);
                }
            }
        };
        this.r = new InterfaceC637850OtI(new WeakReference(this.p)) { // from class: X.0PjI
            public final WeakReference<InterfaceC637850OtI> a;

            {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                this.a = weakReference;
            }

            @Override // X.InterfaceC637850OtI
            public final void LIZIZ(int i, int i2, int i3, int i4, long j, EGLContext eGLContext) {
                InterfaceC637850OtI interfaceC637850OtI = this.a.get();
                if (interfaceC637850OtI != null) {
                    interfaceC637850OtI.LIZIZ(i, i2, i3, i4, j, eGLContext);
                }
            }
        };
        this.v = C672420QIz.LIZ;
        this.w = new CompositeDisposable();
    }
}
