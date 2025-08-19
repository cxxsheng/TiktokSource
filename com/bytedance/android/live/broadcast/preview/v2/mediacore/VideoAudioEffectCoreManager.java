package com.bytedance.android.live.broadcast.preview.v2.mediacore;

import X.C062K;
import X.C068T;
import X.C0PM4;
import X.C0QC3;
import X.C0QC5;
import X.C0QC6;
import X.C0QC8;
import X.C0QCN;
import X.C0QCP;
import X.C0QCS;
import X.C1435400nLb;
import X.C1437490nOy;
import X.C1439740nSb;
import X.C1444860nar;
import X.C1446110ncs;
import X.C1454900nr3;
import X.C1566205xx;
import X.C289910BHu;
import X.C629380Ofd;
import X.C638990Ov8;
import X.C639040OvD;
import X.C639440Ovr;
import X.C645200PCh;
import X.C659710PnS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1433380nIL;
import X.InterfaceC1444400na7;
import X.InterfaceC1445130nbI;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1447900nfl;
import X.InterfaceC1616790s4A;
import X.InterfaceC639050OvE;
import X.InterfaceC639670OwE;
import X.InterfaceC672850QKq;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS72S0200000_15;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.broadcast.preview.v2.scene.OthersComponentViewModel;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_PREVIEW_ENABLE_LIVECORE_RENDER;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS93S0400000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class VideoAudioEffectCoreManager implements InterfaceC1444400na7 {
    public final StartLiveScene a;
    public final CompositeDisposable b;
    public InterfaceC1447900nfl c;
    public C0QCN d;
    public InterfaceC672850QKq e;
    public InterfaceC639670OwE f;
    public InterfaceC639670OwE g;
    public C0QC5 h;
    public C0QC3 i;
    public C0QC8 j;
    public final Lazy k;
    public InterfaceC639050OvE l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1445140nbJ f5630m;
    public C0QCS n;
    public boolean o;

    public static boolean LJIILL() {
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        return NewStartLiveFragmentConfig.LIZ(null);
    }

    public final EffectLivePreviewActivityProxy LIZJ() {
        return (EffectLivePreviewActivityProxy) this.k.getValue();
    }

    public final boolean LJFF() {
        return this.a.LJ().LJI;
    }

    public final void LJI() {
        EffectLivePreviewActivityProxy effectLivePreviewActivityProxyLIZJ;
        if (!LJIILL() && (effectLivePreviewActivityProxyLIZJ = LIZJ()) != null) {
            effectLivePreviewActivityProxyLIZJ.LIZLLL();
        }
    }

    public final boolean LJ() {
        Pair<Integer, Integer> value = this.a.e.LJ().rl1().getValue();
        if (value == null || value.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        LifecycleOwner lifecycleOwner;
        StartLiveViewModel startLiveViewModelLJ = this.a.e.LJ();
        StartLiveScene startLiveScene = this.a;
        startLiveScene.getClass();
        C1444860nar c1444860nar = startLiveScene.h;
        c1444860nar.getClass();
        WeakReference<Widget> weakReference = c1444860nar.LJ.get("PreviewStartZoomWidget");
        if (weakReference != null && (lifecycleOwner = (Widget) weakReference.get()) != null && (lifecycleOwner instanceof IPreviewWidget)) {
            ((IPreviewWidget) lifecycleOwner).dc();
        }
        C062K value = startLiveViewModelLJ.jl1().getValue();
        value.LIZ = 1.0f;
        value.LIZIZ = 1.0f;
        value.LIZJ = 1.0f;
        C068T.LJIIIZ = 1.0f;
    }

    public final void LJIIIZ() {
        C639440Ovr c639440Ovr;
        Disposable disposableLJI;
        C645200PCh liveEffectAbHelper;
        PreviewWidgetContext previewWidgetContextLIZLLL = this.a.e.LIZLLL();
        StartLiveViewModel startLiveViewModelLJ = this.a.e.LJ();
        OthersComponentViewModel othersComponentViewModel = this.a.e.f;
        if (othersComponentViewModel != null) {
            c639440Ovr = (C639440Ovr) othersComponentViewModel.LJ.getValue();
        } else {
            c639440Ovr = null;
        }
        C951570alE c951570alE = previewWidgetContextLIZLLL.f5612t;
        KProperty<?>[] kPropertyArr = PreviewWidgetContext.I;
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) c951570alE.LIZ(previewWidgetContextLIZLLL, kPropertyArr[17])).onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 40), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
        C0QCN c0qcn = this.d;
        if (c0qcn != null && (liveEffectAbHelper = c0qcn.getLiveEffectAbHelper()) != null) {
            liveEffectAbHelper.LIZJ();
        }
        if (LJIILL()) {
            InterfaceC639050OvE interfaceC639050OvE = this.l;
            if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS93S0400000_15(this, previewWidgetContextLIZLLL, c639440Ovr, startLiveViewModelLJ, 0))) != null) {
                LIZ(disposableLJI);
            }
        } else {
            LJIIJ(previewWidgetContextLIZLLL, c639440Ovr, startLiveViewModelLJ);
        }
        Disposable disposableSubscribe2 = ((InterfaceC1162204Zt) previewWidgetContextLIZLLL.v.LIZ(previewWidgetContextLIZLLL, kPropertyArr[19])).onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 41), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LIZ(disposableSubscribe2);
        Disposable disposableSubscribe3 = RxBus.LIZJ().LIZIZ(ReleaseSensitivePermissionEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 42), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LIZ(disposableSubscribe3);
    }

    public final void LJII() {
        InterfaceC1433380nIL interfaceC1433380nILLJII;
        if (LJIILL()) {
            if (C638990Ov8.LIZ.getValue().booleanValue()) {
                PluginProperty<Long> pluginProperty = LivePluginProperties.LJIIIZ;
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, lValueOf);
            }
            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
            if (C639040OvD.LIZ.getValue().booleanValue()) {
                LIZ(this.a.e.LIZLLL().bl1(new ALambdaS899S0100000_15(this, 34)));
            } else {
                HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
                BroadcastLiveStreamPool.LIZJ("PreviewPage", null, this.a.c.requireContext(), true);
            }
            BroadcastLiveStreamPool.LJI = true;
            InterfaceC639050OvE interfaceC639050OvELJ = BroadcastLiveStreamPool.LJ();
            this.l = interfaceC639050OvELJ;
            Disposable disposableLJI = interfaceC639050OvELJ.LJI(new ALambdaS899S0100000_15(this, 38));
            if (disposableLJI == null) {
                ALogger.i("NewStartLiveFragmentTag", "livestream is ready.");
            } else {
                ALogger.i("NewStartLiveFragmentTag", "livestream is not ready.");
                this.b.add(disposableLJI);
            }
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(OpenStickerEventKt.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 35), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
        if (this.c == null || this.d == null) {
            ALogger.e("VideoAudioEffectCoreManager", "Error: service is null.");
        }
        InterfaceC1447900nfl interfaceC1447900nfl = this.c;
        if (interfaceC1447900nfl != null && (interfaceC1433380nILLJII = interfaceC1447900nfl.LJII()) != null) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJIIIIZZ(interfaceC1433380nILLJII);
        }
        C0QCN c0qcn = this.d;
        if (c0qcn != null) {
            c0qcn.LLILLJJLI("live_take_page");
        }
        C0QCN c0qcn2 = this.d;
        if (c0qcn2 != null) {
            c0qcn2.LLIILZL(0L);
        }
        LivePluginProperties.CURRENT_PREVIEW_START_TIME_V2.LIZJ(Long.valueOf(System.currentTimeMillis()));
        if (LIVE_ANCHOR_PREVIEW_ENABLE_LIVECORE_RENDER.INSTANCE.getValue().booleanValue()) {
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1446110ncs.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 36), 21));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            LIZ(disposableSubscribe2);
        }
        ((LinkedHashMap) C1437490nOy.LJFF).clear();
        C629380Ofd.LIZ = false;
    }

    public final boolean LIZ(Disposable disposable) {
        return this.b.add(disposable);
    }

    public final Disposable LJIIIIZZ(Function1<? super InterfaceC1445140nbJ, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        InterfaceC639050OvE interfaceC639050OvE = this.l;
        if (interfaceC639050OvE != null) {
            return interfaceC639050OvE.LJI(new ALambdaS899S0100000_15(function, (Function1<? super InterfaceC1445140nbJ, Unit>) 39));
        }
        return null;
    }

    public final void LJIILJJIL(String str) {
        Disposable disposableLJI;
        InterfaceC639050OvE interfaceC639050OvE = this.l;
        if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(AFLambdaS369S0000000_15.get$arr$(26))) != null) {
            LIZ(disposableLJI);
        }
    }

    public static void LJIIJJI(VideoAudioEffectCoreManager videoAudioEffectCoreManager) {
        Disposable disposableLJI;
        videoAudioEffectCoreManager.getClass();
        if (LJIILL()) {
            InterfaceC639050OvE interfaceC639050OvE = videoAudioEffectCoreManager.l;
            if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS66S1000000_15("", 1))) != null) {
                videoAudioEffectCoreManager.LIZ(disposableLJI);
                return;
            }
            return;
        }
        InterfaceC639670OwE interfaceC639670OwE = videoAudioEffectCoreManager.g;
        if (interfaceC639670OwE == null) {
            return;
        }
        interfaceC639670OwE.closeCamera();
    }

    public final boolean LJIILIIL(Function0<Unit> finishCallback) {
        Disposable disposableLJI;
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        if (!LJIILL()) {
            return true;
        }
        LiveMode liveModeLIZLLL = this.a.LIZLLL();
        if (liveModeLIZLLL != LiveMode.VIDEO && liveModeLIZLLL != LiveMode.MEDIA) {
            return true;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InterfaceC639050OvE interfaceC639050OvE = this.l;
        if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS238S0300000_15(this, (VideoAudioEffectCoreManager) booleanRef, (Ref.BooleanRef) finishCallback, (Function0<Unit>) 2))) != null) {
            LIZ(disposableLJI);
        }
        return booleanRef.element;
    }

    public VideoAudioEffectCoreManager(StartLiveScene startLiveScene) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        this.a = startLiveScene;
        this.b = new CompositeDisposable();
        BroadcastService.Companion.getClass();
        C1439740nSb c1439740nSbLIZJ = ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        this.c = c1439740nSbLIZJ.LIZ.LIZIZ.get();
        this.d = c1439740nSbLIZJ.LIZ.LJIIJ.get();
        this.e = c1439740nSbLIZJ.LIZ.LJIIJJI.get();
        this.k = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 33));
    }

    public static void LJIIL(VideoAudioEffectCoreManager videoAudioEffectCoreManager) {
        Disposable disposableLJI;
        LiveMode liveModeLIZLLL;
        videoAudioEffectCoreManager.getClass();
        if (new SSettingKey<Boolean>() { // from class: X.0Oq1
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (liveModeLIZLLL = videoAudioEffectCoreManager.a.LIZLLL()) != LiveMode.VIDEO && liveModeLIZLLL != LiveMode.MEDIA) {
            ALogger.i("VideoAudioEffectCoreManager", "not resume without video.");
            return;
        }
        if (LJIILL()) {
            InterfaceC639050OvE interfaceC639050OvE = videoAudioEffectCoreManager.l;
            if (interfaceC639050OvE == null || (disposableLJI = interfaceC639050OvE.LJI(AFLambdaS369S0000000_15.get$arr$(25))) == null) {
                return;
            }
            videoAudioEffectCoreManager.LIZ(disposableLJI);
            return;
        }
        InterfaceC639670OwE interfaceC639670OwE = videoAudioEffectCoreManager.g;
        if (interfaceC639670OwE == null) {
            return;
        }
        interfaceC639670OwE.openCamera();
    }

    public final void LIZIZ(LiveMode liveMode) {
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
            if (LJIILL()) {
                LJIILJJIL("LiveModeChange");
                InterfaceC639670OwE interfaceC639670OwE = this.f;
                if (interfaceC639670OwE != null) {
                    interfaceC639670OwE.closeCamera();
                }
                View viewFindViewById = this.a.findViewById(R.id.yyx);
                if (viewFindViewById != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(viewFindViewById);
                    return;
                }
                return;
            }
            InterfaceC639670OwE interfaceC639670OwE2 = this.g;
            if (interfaceC639670OwE2 == null) {
                return;
            }
            interfaceC639670OwE2.closeCamera();
            return;
        }
        if (LJIILL()) {
            LJIILIIL(AFLambdaS312S0000000_15.get$arr$(21));
            return;
        }
        InterfaceC639670OwE interfaceC639670OwE3 = this.g;
        if (interfaceC639670OwE3 == null) {
            return;
        }
        interfaceC639670OwE3.openCamera();
    }

    @Override // X.InterfaceC1444400na7
    public final void G2(LiveMode liveMode, LiveMode mode) {
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        ILiveCamera iLiveCameraLIZ;
        Intrinsics.checkNotNullParameter(mode, "mode");
        InterfaceC672850QKq interfaceC672850QKq = this.e;
        if (interfaceC672850QKq != null && (iLiveCameraLIZ = interfaceC672850QKq.LIZ()) != null) {
            iLiveCameraLIZ.G2(liveMode, mode);
        }
        InterfaceC1445130nbI interfaceC1445130nbI = this.a.f5631m;
        boolean z = true;
        if (interfaceC1445130nbI != null && interfaceC1445130nbI.Te()) {
            LIZIZ(mode);
        }
        LiveMode liveMode2 = LiveMode.VIDEO;
        if (mode == liveMode2) {
            if (LJIILL()) {
                C0QCS c0qcs = this.n;
                if (c0qcs != null) {
                    c0qcs.T();
                }
            } else {
                InterfaceC1445130nbI interfaceC1445130nbI2 = this.a.f5631m;
                if (interfaceC1445130nbI2 != null) {
                    interfaceC1445130nbI2.T();
                }
            }
        }
        C659710PnS.LIZ = mode;
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
            anchorVideoResolutionImpl.LIZJ(mode);
        }
        C0QC8 c0qc8 = this.j;
        if (c0qc8 != null) {
            if (mode != liveMode2) {
                z = false;
            }
            c0qc8.LIZLLL(z);
        }
    }

    public final void LJIIJ(PreviewWidgetContext previewWidgetContext, C639440Ovr c639440Ovr, StartLiveViewModel startLiveViewModel) {
        ViewGroup viewGroup;
        C0QC3 c0qc3;
        Disposable disposableSubscribe = previewWidgetContext.cl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 43), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
        this.i = new C0QC3(this.g, this.e, c639440Ovr, this.a.getMRootView(), LJFF());
        C0QC3.LJIJI = false;
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        Pair<Integer, Integer> value = null;
        if (NewStartLiveFragmentConfig.LIZ(null)) {
            viewGroup = (ViewGroup) this.a.findViewById(R.id.z05);
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
            }
        } else {
            View mRootView = this.a.getMRootView();
            Intrinsics.checkNotNull(mRootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) mRootView;
        }
        this.j = new C0QC8(this.i, viewGroup);
        if (C0QCP.LIZ.getValue().booleanValue()) {
            value = startLiveViewModel.rl1().getValue();
        }
        DataContextExtensionKt.LIZ(startLiveViewModel.gm1(), new ALambdaS238S0300000_15(this, (VideoAudioEffectCoreManager) startLiveViewModel, (StartLiveViewModel) value, (Pair<Integer, Integer>) 0));
        DataContextExtensionKt.LIZ(startLiveViewModel.im1(), new ALambdaS238S0300000_15(this, (VideoAudioEffectCoreManager) startLiveViewModel, (StartLiveViewModel) value, (Pair<Integer, Integer>) 1));
        if (C0QC6.LIZ.getValue().intValue() > 0 && (c0qc3 = this.i) != null) {
            this.h = new C0QC5(c0qc3);
        }
        C0QC5 c0qc5 = this.h;
        if (c0qc5 != null) {
            LJ();
            c0qc5.LIZIZ();
        }
        C0QC5 c0qc52 = this.h;
        if (c0qc52 != null) {
            c0qc52.LIZ(LJ());
        }
        DataContextExtensionKt.LIZIZ(startLiveViewModel.rl1(), new ALambdaS488S0200000_15(this, startLiveViewModel, 12));
        if (C0PM4.LIZ.getValue().getLive_anchor_guide_clarity_open()) {
            AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NewStartLiveFragment observer resolution change event ");
            anchorVideoResolutionManager.getClass();
            sb.append(AnchorVideoResolutionManager.LJII);
            AnchorVideoResolutionManager.LJIIZILJ(StringBuilderCache.release(sb));
            startLiveViewModel.Ol1().setValue(AnchorVideoResolutionManager.LJII);
            ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII().observe(this.a.c, new AObjectS72S0200000_15(startLiveViewModel, this, 0));
            return;
        }
        AnchorVideoResolutionManager.LIZ.getClass();
        AnchorVideoResolutionManager.LJIIZILJ("live_anchor_guide_clarity_open switch not open");
    }
}
