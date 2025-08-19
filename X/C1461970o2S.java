package X;

import Y.AConsumerS117S0100000_30;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.container.InteractPlayView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461970o2S implements C07VH, InterfaceC1467050oAe {
    public final C1464610o6i a;
    public final InterfaceC1461990o2U b;
    public final C1461840o2F c;
    public final C1464420o6P d;
    public final CompositeDisposable e;
    public InteractPlayView f;
    public FrameLayout g;
    public ViewGroup h;
    public boolean i;
    public final PublishSubject<Boolean> j;

    @Override // X.InterfaceC1467050oAe
    public final PublishSubject LJIIIZ() {
        return this.j;
    }

    @Override // X.InterfaceC1467050oAe
    public final boolean LJIIJJI() {
        return this.i;
    }

    @Override // X.InterfaceC1467050oAe
    public final ViewGroup LIZ() {
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatingWindowContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC1467050oAe
    public final void LIZLLL() {
        this.c.Zk1().setValue(XplayScene.Video);
        LIZIZ();
    }

    @Override // X.InterfaceC1467050oAe
    public final InteractPlayView LJFF() {
        InteractPlayView interactPlayView = this.f;
        if (interactPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
            return null;
        }
        return interactPlayView;
    }

    @Override // X.InterfaceC1467050oAe
    public final ViewGroup LJII() {
        InteractPlayView interactPlayView = this.f;
        if (interactPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
            interactPlayView = null;
        }
        return interactPlayView.getXplayContainer();
    }

    @Override // X.InterfaceC1467050oAe
    public final ViewGroup LJIIIIZZ() {
        InteractPlayView interactPlayView = this.f;
        if (interactPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
            interactPlayView = null;
        }
        return interactPlayView.getAnchorPreviewContainer();
    }

    @Override // X.C07VH
    public final void onStop() {
        RxBus.LIZJ().LIZ(new C060N(false));
        this.e.clear();
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.h = null;
    }

    public final void LIZIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        XplayLog.LIZJ("InteractPlayContainerService", "starting");
        ViewGroup viewGroup3 = this.h;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.height = C1621630sBy.LJIL() - C1621630sBy.LIZJ(52.0f);
        ViewGroup viewGroup4 = this.h;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams);
        }
        InteractPlayView interactPlayView = this.f;
        if (interactPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
            interactPlayView = null;
        }
        ViewParent parent = interactPlayView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, interactPlayView);
        }
        ViewGroup viewGroup5 = this.h;
        if (viewGroup5 != null) {
            viewGroup5.addView(interactPlayView);
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatingWindowContainer");
            frameLayout = null;
        }
        ViewParent parent2 = frameLayout.getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
        }
        ViewGroup viewGroup6 = this.h;
        if (viewGroup6 != null) {
            viewGroup6.addView(frameLayout);
        }
    }

    public final void LIZJ() {
        XplayLog.LIZJ("InteractPlayContainerService", "move to top");
        if (this.c.Zk1().getValue() == XplayScene.Video) {
            RxBus.LIZJ().LIZ(new C060N(true));
            DataCenter dataCenter = this.a.LJIIIIZZ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_notify_live_game_play_toolbar_show_bubble", Boolean.TRUE);
            }
        }
        InteractPlayView interactPlayView = null;
        if (this.c.Zk1().getValue() != XplayScene.RevenueLink) {
            InteractPlayView interactPlayView2 = this.f;
            if (interactPlayView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
                interactPlayView2 = null;
            }
            interactPlayView2.getClass();
            this.b.LIZ(true);
            if (true != this.i) {
                this.i = true;
                this.j.onNext(Boolean.TRUE);
            }
        }
        InteractPlayView interactPlayView3 = this.f;
        if (interactPlayView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInteractPlayView");
        } else {
            interactPlayView = interactPlayView3;
        }
        interactPlayView.setBlockTouchEvents(false);
    }

    @Override // X.C07VH
    public final void onStart() {
        ViewGroup value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl1;
        C1464610o6i c1464610o6i = this.a;
        this.f = new InteractPlayView(c1464610o6i.LIZ, this.b, this.d, this.c, c1464610o6i);
        this.g = new FrameLayout(this.a.LIZ);
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162704ZyAl1 = c0qfpLIZ.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.h = value;
        C0QFP c0qfpLIZ2 = C0QFO.LIZ();
        if (c0qfpLIZ2 != null && (interfaceC1162204ZtZk1 = c0qfpLIZ2.Zk1()) != null) {
            RxUtilKt.LIZIZ(this.j.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(interfaceC1162204ZtZk1, (InterfaceC1162204Zt<Boolean>) 42), 314)), this.e);
            RxUtilKt.LIZIZ(interfaceC1162204ZtZk1.onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 730), 314)), this.e);
        }
    }

    @Override // X.InterfaceC1467050oAe
    public final void LJIIJ(boolean z) {
        if (z != this.i) {
            this.i = z;
            this.j.onNext(Boolean.valueOf(z));
        }
    }

    public C1461970o2S(C1464610o6i newEnv, InterfaceC1461990o2U xplayToolbarService, C1461840o2F xplayInternalContext, C1464420o6P xplayLogService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayToolbarService, "xplayToolbarService");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = newEnv;
        this.b = xplayToolbarService;
        this.c = xplayInternalContext;
        this.d = xplayLogService;
        this.e = new CompositeDisposable();
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.j = publishSubjectCreate;
    }
}
