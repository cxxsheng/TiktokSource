package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre;

import X.C0B64;
import X.C1137104Qc;
import X.C1437940nPh;
import X.C1445270nbW;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445130nbI;
import X.InterfaceC1485280oe3;
import X.ViewOnTouchListenerC1449290ni0;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class StartLiveGestureWidget extends AbsPreviewWidget implements C0B64 {
    public static final /* synthetic */ KProperty<Object>[] x;
    public ViewOnTouchListenerC1449290ni0 q;
    public GestureDetectLayout r;
    public ViewGroup v;
    public ConstraintLayout w;
    public final String p = "StartLiveGestureWidget";
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 194));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5627t = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(19));
    public final Lazy u = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // X.C0B64
    public final void vV0() {
        Ah(PreviewExitMode.CLICK);
    }

    public final StartLiveViewModel Bh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.u, this, x[1]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Disposable disposable;
        Disposable disposable2;
        super.onDestroy();
        ViewOnTouchListenerC1449290ni0 viewOnTouchListenerC1449290ni0 = this.q;
        if (viewOnTouchListenerC1449290ni0 != null && (disposable = viewOnTouchListenerC1449290ni0.g) != null && !disposable.isDisposed() && (disposable2 = viewOnTouchListenerC1449290ni0.g) != null) {
            disposable2.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StartLiveGestureWidget.class, "focusContext", "getFocusContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewFocusContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StartLiveGestureWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void zh() {
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162304Zu interfaceC1162304Zu;
        StartLiveScene startLiveScene;
        InterfaceC1445130nbI interfaceC1445130nbI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNm1;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewGroup viewGroup = this.v;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            ViewGroup viewGroup2 = this.v;
            if (viewGroup2 != null && (viewPropertyAnimatorAnimate = viewGroup2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.0nen
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                    ViewPropertyAnimator duration2;
                    ViewPropertyAnimator viewPropertyAnimatorWithEndAction2;
                    ViewGroup viewGroup3 = this.a.v;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout = this.a.w;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout2 = this.a.w;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setAlpha(0.0f);
                    }
                    ConstraintLayout constraintLayout3 = this.a.w;
                    if (constraintLayout3 != null && (viewPropertyAnimatorAnimate2 = constraintLayout3.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction2 = duration2.withEndAction(new Runnable() { // from class: X.0nPp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RxBus.LIZJ().LIZ(new C1437970nPk(false));
                        }
                    })) != null) {
                        viewPropertyAnimatorWithEndAction2.start();
                    }
                }
            })) != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
            StartLiveViewModel startLiveViewModelBh = Bh();
            if (startLiveViewModelBh != null && (interfaceC1162204ZtNm1 = startLiveViewModelBh.nm1()) != null) {
                interfaceC1162204ZtNm1.setValue(Boolean.TRUE);
            }
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            String str = null;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (interfaceC1445130nbI = startLiveScene.f5631m) != null) {
                interfaceC1445130nbI.LJJJLIIL(false);
            }
            StartLiveViewModel startLiveViewModelBh2 = Bh();
            if (startLiveViewModelBh2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelBh2.s.LIZ(startLiveViewModelBh2, StartLiveViewModel.B4[14])) != null) {
                interfaceC1162304Zu.setValue(Long.valueOf(System.currentTimeMillis()));
            }
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("event_page", "live_take_preview");
            pairArr[1] = TuplesKt.to("shoot_way", C1445270nbW.LIZ);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            String str2 = "";
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            pairArr[2] = TuplesKt.to("anchor_id", currentUserIdStr);
            StartLiveViewModel startLiveViewModelBh3 = Bh();
            if (startLiveViewModelBh3 != null && (interfaceC1162204ZtVl1 = startLiveViewModelBh3.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
                str = value.sceneName;
            }
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                str2 = "video_live";
            } else if (Intrinsics.areEqual(str, "audio")) {
                str2 = "voice_live";
            }
            pairArr[3] = TuplesKt.to("live_type", str2);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_takepage_preview_show", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0101  */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre.StartLiveGestureWidget.onCreate():void");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        GestureDetectLayout gestureDetectLayout;
        if (liveMode != null) {
            int i = C1137104Qc.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Integer value = C1437940nPh.LIZ.getValue();
                    if ((value == null || value.intValue() != 0) && (gestureDetectLayout = this.r) != null) {
                        gestureDetectLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
            } else {
                GestureDetectLayout gestureDetectLayout2 = this.r;
                if (gestureDetectLayout2 == null) {
                    return;
                }
                gestureDetectLayout2.setVisibility(0);
                return;
            }
        }
        GestureDetectLayout gestureDetectLayout3 = this.r;
        if (gestureDetectLayout3 == null) {
            return;
        }
        gestureDetectLayout3.setVisibility(8);
    }

    public final void Ah(PreviewExitMode previewExitMode) {
        long jCurrentTimeMillis;
        String currentUserIdStr;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNm1;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ConstraintLayout constraintLayout = this.w;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            ConstraintLayout constraintLayout2 = this.w;
            if (constraintLayout2 != null && (viewPropertyAnimatorAnimate = constraintLayout2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.0nem
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StartLiveScene startLiveScene;
                    InterfaceC1445130nbI interfaceC1445130nbI;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                    ViewPropertyAnimator duration2;
                    ConstraintLayout constraintLayout3 = this.a.w;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(8);
                    }
                    ViewGroup viewGroup = this.a.v;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    ViewGroup viewGroup2 = this.a.v;
                    if (viewGroup2 != null) {
                        viewGroup2.setAlpha(0.0f);
                    }
                    ViewGroup viewGroup3 = this.a.v;
                    if (viewGroup3 != null && (viewPropertyAnimatorAnimate2 = viewGroup3.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null) {
                        duration2.start();
                    }
                    InterfaceC1445080nbD interfaceC1445080nbD = this.a.f;
                    if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (interfaceC1445130nbI = startLiveScene.f5631m) != null) {
                        interfaceC1445130nbI.LJJJLIIL(true);
                    }
                }
            })) != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
            StartLiveViewModel startLiveViewModelBh = Bh();
            if (startLiveViewModelBh != null && (interfaceC1162204ZtNm1 = startLiveViewModelBh.nm1()) != null) {
                interfaceC1162204ZtNm1.setValue(Boolean.FALSE);
            }
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("exit_mode", previewExitMode.getValue());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StartLiveViewModel startLiveViewModelBh2 = Bh();
        if (startLiveViewModelBh2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelBh2.s.LIZ(startLiveViewModelBh2, StartLiveViewModel.B4[14])) != null) {
            jCurrentTimeMillis = ((Number) interfaceC1162304Zu.getValue()).longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        pairArr[1] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        pairArr[2] = TuplesKt.to("event_page", "live_take_preview");
        pairArr[3] = TuplesKt.to("shoot_way", C1445270nbW.LIZ);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str2 = "";
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        pairArr[4] = TuplesKt.to("anchor_id", currentUserIdStr);
        StartLiveViewModel startLiveViewModelBh3 = Bh();
        if (startLiveViewModelBh3 != null && (interfaceC1162204ZtVl1 = startLiveViewModelBh3.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str = value.sceneName;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            str2 = "video_live";
        } else if (Intrinsics.areEqual(str, "audio")) {
            str2 = "voice_live";
        }
        pairArr[5] = TuplesKt.to("live_type", str2);
        C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_takepage_preview_exit", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }
}
