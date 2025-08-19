package com.bytedance.android.livesdk.ktvimpl.mv;

import X.AbstractC650910PYg;
import X.AbstractSurfaceHolderCallbackC657340Pjd;
import X.C657430Pjm;
import X.C657660Pk9;
import X.C657820PkP;
import X.C658190Pl0;
import X.C668970Q5s;
import X.InterfaceC650650PXg;
import X.InterfaceC657450Pjo;
import X.InterfaceC657690PkC;
import X.InterfaceC658790Ply;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvMvWidget extends AbstractC650910PYg<KtvMvViewModel> implements InterfaceC658790Ply {
    public InterfaceC657690PkC h;
    public Integer i;
    public final Drawable j;
    public final C658190Pl0 k;
    public final C657430Pjm l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6780m;
    public View n;
    public final View o;
    public final C657820PkP p;

    @Override // X.AbstractC650900PYf
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.AbstractC650910PYg, X.AbstractC650900PYf, X.AbstractC650920PYh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.AbstractC650920PYh, X.C0PX8
    public final ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.Factory() { // from class: X.0PYe
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                InterfaceC650650PXg interfaceC650650PXg = this.a.c;
                Intrinsics.checkNotNull(interfaceC650650PXg, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.mv.IMvRunContext");
                return new KtvMvViewModel((InterfaceC657690PkC) interfaceC650650PXg);
            }
        };
    }

    @Override // X.AbstractC650910PYg
    public final boolean LJIIIZ() {
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel == null || !ktvMvViewModel.g) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC658790Ply
    public void ZA0() {
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            ktvMvViewModel.ZA0();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C657430Pjm c657430Pjm = this.l;
        if (c657430Pjm.a) {
            c657430Pjm.attachFromWindow("widget resume");
        }
    }

    @Override // X.InterfaceC658790Ply
    public final void p20() {
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            ktvMvViewModel.p20();
        }
        LJIILIIL(0);
    }

    @Override // X.AbstractC650900PYf
    public final View LJ() {
        Context context = this.b.getContext();
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackground(this.j);
        return frameLayout;
    }

    @Override // X.AbstractC650900PYf
    public final void LIZJ() {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null && (nextLiveData2 = ktvMvViewModel.i) != null) {
            LIZIZ(nextLiveData2, new ALambdaS899S0100000_15(this, 642));
        }
        KtvMvViewModel ktvMvViewModel2 = (KtvMvViewModel) this.f;
        if (ktvMvViewModel2 != null) {
            ktvMvViewModel2.o.LJIIIIZZ = new ALambdaS899S0100000_15(this, 643);
        }
        KtvMvViewModel ktvMvViewModel3 = (KtvMvViewModel) this.f;
        if (ktvMvViewModel3 != null && (nextLiveData = ktvMvViewModel3.j) != null) {
            LIZIZ(nextLiveData, new ALambdaS899S0100000_15(this, 644));
        }
    }

    public final void LJIIL() {
        boolean z;
        C658190Pl0 c658190Pl0 = this.k;
        if (c658190Pl0 != null && c658190Pl0.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        View view = null;
        if (!z) {
            View view2 = this.n;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("edgetView");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        View view3 = this.n;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("edgetView");
        } else {
            view = view3;
        }
        view.setVisibility(0);
    }

    @Override // X.AbstractC650900PYf
    public final void LJFF() {
        Context context = this.b.getContext();
        if (context == null) {
            return;
        }
        View view = new View(context);
        C657820PkP c657820PkP = this.p;
        if (!(c657820PkP instanceof C657820PkP)) {
            c657820PkP = null;
        }
        view.setBackground(c657820PkP);
        view.setVisibility(8);
        this.n = view;
        this.k.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0PkD
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                KtvMvWidget ktvMvWidget = this.a;
                ktvMvWidget.getClass();
                KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) ktvMvWidget.f;
                if (ktvMvViewModel != null) {
                    Surface surface2 = new Surface(surface);
                    MvPlayController mvPlayController = ktvMvViewModel.o;
                    mvPlayController.getClass();
                    mvPlayController.LIZ.setSurface(surface2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.a.f;
                if (ktvMvViewModel != null) {
                    Surface surface2 = new Surface(surface);
                    MvPlayController mvPlayController = ktvMvViewModel.o;
                    mvPlayController.getClass();
                    mvPlayController.LIZ.setSurface(surface2);
                }
            }
        });
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            ktvMvViewModel.l = new ALambdaS899S0100000_15(this, 645);
        }
        KtvMvViewModel ktvMvViewModel2 = (KtvMvViewModel) this.f;
        if (ktvMvViewModel2 != null) {
            ktvMvViewModel2.f = null;
        }
        final ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.addView(this.k, new ViewGroup.LayoutParams(-1, -1));
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.KtvMvWidget$initView$4$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width = this.a.b.getWidth() / 12;
                    if (width <= 0) {
                        width = 80;
                    }
                    if (!KtvSettingHelper.LJIJJLI()) {
                        ViewGroup viewGroup2 = viewGroup;
                        View view2 = this.a.n;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("edgetView");
                            view2 = null;
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, width);
                        layoutParams.gravity = 80;
                        viewGroup2.addView(view2, layoutParams);
                    }
                    viewGroup.addView(this.a.o, new ViewGroup.LayoutParams(-1, -1));
                }
            });
        }
        LJIIJ(this.h);
        LJIILIIL(0);
    }

    public final void LJIILIIL(int i) {
        ViewGroup viewGroup;
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        Integer num = this.i;
        if (num == null || num.intValue() != i) {
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(i);
            }
            KeyEvent.Callback callback = this.k;
            if ((callback instanceof C657430Pjm) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) callback) != null) {
                abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(i);
            }
            C658190Pl0 c658190Pl0 = this.k;
            if (c658190Pl0 != null) {
                c658190Pl0.setVisibility(i);
            }
            if (i != 0 && (viewGroup = this.e) != null) {
                viewGroup.setBackground(null);
            }
            LJIIL();
        }
        this.i = Integer.valueOf(i);
    }

    @Override // X.AbstractC650910PYg
    public final void LJIIJ(InterfaceC650650PXg outFuncProvider) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(outFuncProvider, "outFuncProvider");
        InterfaceC657690PkC interfaceC657690PkC = (InterfaceC657690PkC) outFuncProvider;
        this.h = interfaceC657690PkC;
        KtvContext ktvContextLIZ = interfaceC657690PkC.LIZ();
        if (ktvContextLIZ != null && (mutableLiveData = ktvContextLIZ.o) != null) {
            mutableLiveData.observe(this.a, new AObjectS153S0100000_15(this, CameraPositionSearchWaitTime.DEFAULT));
        }
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            InterfaceC657690PkC mvRunContext = this.h;
            Intrinsics.checkNotNullParameter(mvRunContext, "mvRunContext");
            ktvMvViewModel.d = mvRunContext;
            mvRunContext.LJIIIIZZ(ktvMvViewModel);
            ktvMvViewModel.o.LJIILL = new ALambdaS899S0100000_15(ktvMvViewModel, 640);
            ktvMvViewModel.o.LJIIJ = new ALambdaS899S0100000_15(ktvMvViewModel, 641);
            ktvMvViewModel.o.LJIILIIL = new ALambdaS488S0200000_15(ktvMvViewModel, mvRunContext, 112);
            ktvMvViewModel.n.LJIIIIZZ(ktvMvViewModel.d.getDataCenter());
        }
    }

    @Override // X.InterfaceC658790Ply
    public final void s91(int i, int i2) {
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            ktvMvViewModel.s91(i, i2);
        }
        LJIILIIL(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMvWidget(KtvStageWidget owner, ViewGroup containerView, InterfaceC657690PkC mvRunContext) {
        super(owner, containerView, mvRunContext);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(mvRunContext, "mvRunContext");
        this.h = mvRunContext;
        this.j = containerView.getContext().getDrawable(R.drawable.__res_0x7f086e0a);
        Context context = containerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C658190Pl0 c658190Pl0 = new C658190Pl0(context);
        c658190Pl0.setBgInfock(new ALambdaS899S0100000_15(this, 646));
        this.k = c658190Pl0;
        Context context2 = containerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C657430Pjm c657430Pjm = new C657430Pjm(context2);
        c657430Pjm.setZOrderOnTop(true);
        c657430Pjm.setZOrderMediaOverlay(true);
        c657430Pjm.getHolder().setFormat(-2);
        c657430Pjm.setSmoothEnterCallback(new InterfaceC657450Pjo() { // from class: X.0Pk7
            @Override // X.InterfaceC657450Pjo
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC657450Pjo
            public final void LIZ() {
                KtvMvWidget ktvMvWidget;
                ViewGroup viewGroup;
                if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && (viewGroup = (ktvMvWidget = this.LIZ).e) != null) {
                    viewGroup.setBackground(ktvMvWidget.j);
                }
            }
        });
        this.l = c657430Pjm;
        this.f6780m = ((Boolean) C668970Q5s.I.getValue(null, C668970Q5s.LIZ[267])).booleanValue();
        View view = new View(containerView.getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#81000000"));
        this.o = view;
        C657820PkP c657820PkP = new C657820PkP();
        c657820PkP.c = null;
        c657820PkP.d = null;
        this.p = c657820PkP;
    }

    @Override // X.AbstractC650910PYg
    public final void LJIIJJI(LifecycleOwner lifecycleOwner, ViewGroup newContainer, InterfaceC650650PXg interfaceC650650PXg, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(newContainer, "newContainer");
        super.LJIIJJI(lifecycleOwner, newContainer, interfaceC650650PXg, function1);
        KtvMvViewModel ktvMvViewModel = (KtvMvViewModel) this.f;
        if (ktvMvViewModel != null) {
            Integer num = this.g;
            if (num != null && num.intValue() == 2) {
                ktvMvViewModel.o.LIZLLL();
            } else if (ktvMvViewModel.o.LJFF) {
                MvPlayController mvPlayController = ktvMvViewModel.o;
                if (mvPlayController.LJFF) {
                    mvPlayController.LIZ.LJIJI();
                    mvPlayController.LJI = 1;
                }
            }
            MvPlayController mvPlayController2 = ktvMvViewModel.o;
            C657820PkP d = ktvMvViewModel.d.LIZJ();
            mvPlayController2.getClass();
            Intrinsics.checkNotNullParameter(d, "d");
            C657660Pk9 c657660Pk9 = mvPlayController2.LIZJ;
            c657660Pk9.getClass();
            int i = c657660Pk9.LIZIZ;
            if (i > 0) {
                d.c = Integer.valueOf(i);
            }
            if (c657660Pk9.LIZIZ > 0) {
                d.d = Integer.valueOf(c657660Pk9.LIZJ);
            }
            c657660Pk9.LIZ = d;
        }
    }
}
