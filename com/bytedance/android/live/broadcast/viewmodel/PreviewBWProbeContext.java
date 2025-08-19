package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC1443570nYm;
import X.C0HI1;
import X.C0QJ1;
import X.C1447420nez;
import X.C1463560o51;
import X.C1566205xx;
import X.C1949407dZ;
import X.C279740Ar3;
import X.C302980BnR;
import X.CountDownTimerC1447440nf1;
import X.InterfaceC1162704Zy;
import X.InterfaceC1447470nf4;
import X.RunnableC1447500nf7;
import Y.AConsumerS117S0100000_30;
import android.os.CountDownTimer;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.viewmodel.PreviewBWProbeContext;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.chatroom.ui.ProbeResult;
import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.android.livesdk.config.PreviewBWProbeConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe;
import com.ss.avframework.transport.RTMPUploadBWProbe;
import com.ss.avframework.utils.LibraryLoader;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS4S1102100_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PreviewBWProbeContext extends PreviewDataContext {
    public static final PreviewBWProbeConfig y = C1949407dZ.LIZ.getValue();
    public FragmentActivity e;
    public boolean f;
    public LiveNetworkBroadcastReceiver h;
    public C0QJ1 i;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5665m;
    public Disposable n;
    public LiveCoreUploadBWProbe o;
    public C1463560o51 p;
    public Observer<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final long f5666t;
    public boolean u;
    public final RunnableC1447500nf7 v;
    public final Lazy w;
    public final CountDownTimerC1447440nf1 x;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(181));
    public LiveMode j = LiveMode.UNDEFINED;
    public ProbeState k = ProbeState.NONE;
    public ReProbeFlag l = ReProbeFlag.FIRST_START;
    public String q = "";
    public String r = "";

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0nf7] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0nf1] */
    public PreviewBWProbeContext() {
        final long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(y.getTimeOutSec() * 1000, 1000L);
        this.f5666t = jCoerceAtLeast;
        this.v = new Runnable() { // from class: X.0nf7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.start();
            }
        };
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 243));
        this.x = new CountDownTimer(jCoerceAtLeast) { // from class: X.0nf1
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    PreviewBWProbeContext previewBWProbeContext = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("count down timer finish，max time ");
                    sb.append(this.LIZ.f5666t);
                    previewBWProbeContext.el1(StringBuilderCache.release(sb));
                    this.LIZ.dl1(true);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }

    public final void cl1() {
        boolean z;
        boolean zLoadLibrary;
        LiveCoreUploadBWProbe liveCoreUploadBWProbe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start live core probe ");
        if (this.o != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        el1(StringBuilderCache.release(sb));
        try {
            zLoadLibrary = LibraryLoader.loadLibrary("ttquic");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre38", "trloso", "java/lang/Throwable", ProfileManager.VERSION);
            zLoadLibrary = false;
        }
        if (PluginType.PullSo.isInstalled() && !zLoadLibrary) {
            MediaEngineFactory.getVersion();
        }
        LiveCoreUploadBWProbe liveCoreUploadBWProbe2 = this.o;
        if (liveCoreUploadBWProbe2 == null) {
            liveCoreUploadBWProbe2 = new LiveCoreUploadBWProbe(new RTMPUploadBWProbe.Listener() { // from class: X.0nf2
                @Override // com.ss.avframework.transport.RTMPUploadBWProbe.Listener
                public final void onMessage(int i, int i2, long j, String str) {
                    PreviewBWProbeContext previewBWProbeContext = this.LIZ;
                    Intrinsics.checkNotNull(str);
                    previewBWProbeContext.getClass();
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS4S1102100_30(previewBWProbeContext, i, i2, j, str, 0));
                }
            });
        }
        this.o = liveCoreUploadBWProbe2;
        liveCoreUploadBWProbe2.setContext(this.e);
        LiveCoreUploadBWProbe liveCoreUploadBWProbe3 = this.o;
        if (liveCoreUploadBWProbe3 != null) {
            liveCoreUploadBWProbe3.setLogMonitor(new LiveCoreUploadBWProbe.ILogMonitor() { // from class: X.0OsK
                @Override // com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe.ILogMonitor
                public final void onLogMonitor(String str, JSONObject jSONObject) {
                    if (str == null || jSONObject == null) {
                        return;
                    }
                    ((InterfaceC936960aNf) ServiceManager.LJIIJ(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
                }
            });
        }
        LiveCoreUploadBWProbe liveCoreUploadBWProbe4 = this.o;
        if (liveCoreUploadBWProbe4 != null) {
            liveCoreUploadBWProbe4.setProjectKey("douyin_game_live");
        }
        C0QJ1 c0qj1 = this.i;
        if (c0qj1 != null && (liveCoreUploadBWProbe = this.o) != null) {
            liveCoreUploadBWProbe.setDns(c0qj1.LIZ());
        }
        C1463560o51 c1463560o51 = this.p;
        if (c1463560o51 != null) {
            LiveCoreUploadBWProbe liveCoreUploadBWProbe5 = this.o;
            if (liveCoreUploadBWProbe5 != null) {
                liveCoreUploadBWProbe5.setupSdkParams(c1463560o51.c);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startBWTest: url");
            sb2.append(c1463560o51.g);
            el1(StringBuilderCache.release(sb2));
            LiveCoreUploadBWProbe liveCoreUploadBWProbe6 = this.o;
            if (liveCoreUploadBWProbe6 != null) {
                liveCoreUploadBWProbe6.startBWTest(c1463560o51.g, false);
            }
            CountDownTimerC1447440nf1 countDownTimerC1447440nf1 = this.x;
            if (countDownTimerC1447440nf1 != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC1447440nf1);
            }
            countDownTimerC1447440nf1.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.PreviewBWProbeContext.start():void");
    }

    public final void el1(String str) {
        C1447420nez.LIZ.LJFF(str);
    }

    public final void gl1(ReProbeFlag reProbeFlag) {
        this.l = reProbeFlag;
        el1(reProbeFlag.toString());
    }

    public final boolean bl1(C1463560o51 c1463560o51) {
        boolean z;
        boolean z2 = true;
        if (c1463560o51.a.length() != 0 && c1463560o51.g.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream info key:");
            sb.append(c1463560o51.a);
            el1(StringBuilderCache.release(sb));
            this.p = c1463560o51;
            this.q = c1463560o51.a;
            return true;
        }
        el1("preview stream info is null");
        fl1(ProbeState.ERROR);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key is empty ");
        if (c1463560o51.a.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(" , url is empty ");
        if (c1463560o51.g.length() != 0) {
            z2 = false;
        }
        sb2.append(z2);
        C1447420nez.LIZ.LIZLLL(-101, -1, "", "", StringBuilderCache.release(sb2), true);
        return false;
    }

    public final void dl1(boolean z) {
        LiveCoreUploadBWProbe liveCoreUploadBWProbe;
        ProbeState probeState = this.k;
        ProbeState probeState2 = ProbeState.STOP;
        if (C279740Ar3.LIZ(probeState, probeState2, ProbeState.SUCCESS, ProbeState.NONE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur state is ");
            sb.append(this.k);
            sb.append(" , not need to stop");
            el1(StringBuilderCache.release(sb));
            return;
        }
        fl1(probeState2);
        Disposable disposable = this.f5665m;
        if (disposable != null) {
            disposable.dispose();
        }
        if (z && (liveCoreUploadBWProbe = this.o) != null) {
            liveCoreUploadBWProbe.stopBWTest();
        }
        cancel();
    }

    public final void fl1(ProbeState probeState) {
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        this.k = probeState;
        ProbeResult probeResult = new ProbeResult(probeState, this.r);
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
            anchorVideoResolutionImpl.g = probeResult;
        }
        RxBus.LIZJ().LIZ(probeResult);
        C1447420nez c1447420nez = C1447420nez.LIZ;
        ProbeState state = this.k;
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state:");
        sb.append(state);
        sb.append(",result:");
        sb.append(probeResult.getProbeRecommendResolution());
        BaseMonitor.LJIILJJIL(jSONObject, "msg", StringBuilderCache.release(sb));
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIIL(jSONObject2, "status_code", 1);
        C1447420nez.LIZJ(c1447420nez, jSONObject2, jSONObject, 2);
    }

    public final void al1(FragmentActivity ctx, InterfaceC1447470nf4 interfaceC1447470nf4) {
        InterfaceC1162704Zy<C1463560o51> interfaceC1162704ZyMl1;
        Observable<AbstractC1443570nYm<C1463560o51>> observableOnValueChanged;
        C0HI1 c0hi1LIZ;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (this.f) {
            return;
        }
        this.f = true;
        this.e = ctx;
        FragmentActivity fragmentActivity = this.e;
        Disposable disposableSubscribe = null;
        if (fragmentActivity != null) {
            this.h = new LiveNetworkBroadcastReceiver();
            LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver = this.h;
            if (liveNetworkBroadcastReceiver != null) {
                liveNetworkBroadcastReceiver.bind(fragmentActivity, (Cert) this.g.getValue());
            }
            LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver2 = this.h;
            if (liveNetworkBroadcastReceiver2 != null) {
                liveNetworkBroadcastReceiver2.addChangeListener((LiveNetworkBroadcastReceiver.OnNetworkChangeListener) this.w.getValue(), (Cert) this.g.getValue());
            }
            if (interfaceC1447470nf4 != null) {
                c0hi1LIZ = interfaceC1447470nf4.LIZ();
            } else {
                c0hi1LIZ = null;
            }
            this.i = c0hi1LIZ;
            if (c0hi1LIZ != null) {
                c0hi1LIZ.start();
            }
        }
        fl1(ProbeState.NONE);
        ((IPullStreamService) ServiceManager.LJIIJ(IPullStreamService.class)).tryInstallPullStreamPlugin();
        MediaEngineFactory.getVersion();
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (startLiveViewModel != null && (interfaceC1162704ZyMl1 = startLiveViewModel.Ml1()) != null && (observableOnValueChanged = interfaceC1162704ZyMl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, startLiveViewModel, 37), 166));
        }
        this.n = disposableSubscribe;
    }
}
