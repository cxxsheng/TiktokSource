package com.bytedance.android.live.broadcast.panel;

import X.AnonymousClass0569;
import X.C04YG;
import X.C061V;
import X.C067R;
import X.C06X9;
import X.C06XD;
import X.C07H7;
import X.C07Z7;
import X.C07Z9;
import X.C07ZB;
import X.C07ZC;
import X.C07ZE;
import X.C07ZH;
import X.C07ZJ;
import X.C07ZL;
import X.C07ZR;
import X.C07ZS;
import X.C07ZU;
import X.C1621630sBy;
import X.C1624506Ho;
import X.C1624606Hp;
import X.C1624706Hq;
import X.C1637570sbg;
import X.C1699506eM;
import X.C1798306uI;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateSource;
import com.bytedance.android.live.broadcast.panel.AnchorBizPanelTetris;
import com.bytedance.android.live.broadcast.viewmodel.AnchorBizPanelViewModel;
import com.bytedance.android.live.broadcast.widget.SuggestFlipper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class AnchorBizPanelTetris extends LiveTetris implements C07ZE<C07ZL>, AnonymousClass0569 {
    public Disposable B;
    public boolean F;
    public boolean H;
    public boolean I;
    public View o;
    public View p;
    public DataCenter q;
    public C07ZS s;

    /* renamed from: t, reason: collision with root package name */
    public C07ZR f5606t;
    public C07ZC u;
    public C07Z7 v;
    public Animation y;
    public Animation z;
    public final CompositeDisposable r = new CompositeDisposable();
    public final ArrayList<C07ZB<?>> w = new ArrayList<>(3);
    public final C1624606Hp x = C1624706Hq.LIZ.getValue();
    public long A = 30;
    public boolean C = true;
    public float D = Float.MIN_VALUE;
    public float E = Float.MIN_VALUE;
    public boolean G = true;

    /* renamed from: J, reason: collision with root package name */
    public final int f5605J = Math.min(ScreenUtils.getScreenHeight(), ScreenUtils.getPortraitWidth());
    public final C1624506Ho K = new C067R<C061V>() { // from class: X.06Ho
        @Override // X.C067R
        public final Class<? extends C067Q<C061V>> LIZIZ() {
            return C067N.class;
        }

        @Override // X.C067R
        public final boolean LIZ(C061V c061v) {
            C061V param = c061v;
            Intrinsics.checkNotNullParameter(param, "param");
            if (!this.LIZ.x.LIZ()) {
                return false;
            }
            return this.LIZ.LJJJJLL(param.LIZIZ);
        }
    };
    public final Lazy L = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(6));

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C07ZE
    public final void closePanel() {
        LJJJJI();
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsJVMKt.setOf(this.K);
    }

    @Override // X.C07ZE
    public final C07Z9 LJIIL() {
        return LJJJJIZL();
    }

    @Override // X.C07ZE
    public final boolean LJJII() {
        View viewLJJIJIIJIL = LJJIJIIJIL();
        if (viewLJJIJIIJIL != null && viewLJJIJIIJIL.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final C07Z9 LJJJJIZL() {
        return (C07Z9) this.L.getValue();
    }

    public final void LJJJIL() {
        Disposable disposable = this.B;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        LJ(C07ZH.LIZ);
    }

    public final boolean LJJJJJL() {
        InterfaceC1702406ep<IFocusContext> interfaceC1702406epGo1;
        IFocusContext value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.q, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epGo1 = roomContextLIZLLL.go1()) != null && (value = interfaceC1702406epGo1.getValue()) != null) {
            return value.isFocusWidgetShow();
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C07ZB<?>> it = this.w.iterator();
        while (it.hasNext()) {
            C07ZB<?> next = it.next();
            if (next != null) {
                next.destroy();
            }
        }
        this.w.clear();
        LJJJIL();
        this.r.clear();
    }

    public final void LJJJJI() {
        SuggestFlipper suggestFlipper;
        View view = null;
        if (this.x.LIZ()) {
            Animation animation = this.y;
            if (animation != null && !animation.hasEnded()) {
                return;
            }
            Animation animation2 = this.z;
            if ((animation2 != null && !animation2.hasEnded()) || !this.F) {
                return;
            }
            this.F = false;
            View view2 = this.p;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                view = view2;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07Z5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorBizPanelTetris anchorBizPanelTetris = this.a;
                    View view3 = this.a.p;
                    View view4 = null;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                        view3 = null;
                    }
                    float top = view3.getTop();
                    View view5 = this.a.p;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                        view5 = null;
                    }
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -(top + view5.getHeight()));
                    translateAnimation.setDuration(200L);
                    translateAnimation.setFillAfter(true);
                    anchorBizPanelTetris.z = translateAnimation;
                    final AnchorBizPanelTetris anchorBizPanelTetris2 = this.a;
                    Animation animation3 = anchorBizPanelTetris2.z;
                    if (animation3 != null) {
                        animation3.setAnimationListener(new Animation.AnimationListener() { // from class: X.07Z4
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation4) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation4) {
                                SuggestFlipper suggestFlipper2;
                                C07ZU.LIZJ("exit anim start!");
                                anchorBizPanelTetris2.LJJJIL();
                                AnchorBizPanelTetris anchorBizPanelTetris3 = anchorBizPanelTetris2;
                                anchorBizPanelTetris3.C = true;
                                C07ZR c07zr = anchorBizPanelTetris3.f5606t;
                                if ((c07zr instanceof C07ZR) && c07zr != null && (suggestFlipper2 = c07zr.LJFF) != null) {
                                    suggestFlipper2.LIZIZ();
                                }
                                RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(true));
                                C07Z9 c07z9LJJJJIZL = anchorBizPanelTetris2.LJJJJIZL();
                                if (c07z9LJJJJIZL != null) {
                                    c07z9LJJJJIZL.LIZJ();
                                }
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation4) {
                                C07ZU.LIZJ("exit anim end!");
                                UtilityKotlinExtentionsKt.LJIJI(anchorBizPanelTetris2.LJJIJIIJIL());
                                View view6 = anchorBizPanelTetris2.p;
                                View view7 = null;
                                if (view6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                    view6 = null;
                                }
                                view6.clearAnimation();
                                AnchorBizPanelTetris anchorBizPanelTetris3 = anchorBizPanelTetris2;
                                anchorBizPanelTetris3.G = false;
                                View view8 = anchorBizPanelTetris3.p;
                                if (view8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                    view8 = null;
                                }
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view8, null);
                                View view9 = anchorBizPanelTetris2.p;
                                if (view9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                } else {
                                    view7 = view9;
                                }
                                final AnchorBizPanelTetris anchorBizPanelTetris4 = anchorBizPanelTetris2;
                                TimonTransmit.android_view_View_postDelayed(view7, new Runnable() { // from class: X.07ZA
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        anchorBizPanelTetris4.G = true;
                                    }
                                }, 1000L);
                            }
                        });
                    }
                    View view6 = this.a.p;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    } else {
                        view4 = view6;
                    }
                    view4.startAnimation(this.a.z);
                }
            });
            return;
        }
        if (!this.F) {
            return;
        }
        this.F = false;
        LJJJIL();
        this.C = true;
        C07ZR c07zr = this.f5606t;
        if ((c07zr instanceof C07ZR) && c07zr != null && (suggestFlipper = c07zr.LJFF) != null) {
            suggestFlipper.LIZIZ();
        }
        RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(true));
        C07Z9 c07z9LJJJJIZL = LJJJJIZL();
        if (c07z9LJJJJIZL != null) {
            c07z9LJJJJIZL.LIZJ();
        }
        View viewLJJIJIIJIL = LJJIJIIJIL();
        if (viewLJJIJIIJIL != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewLJJIJIIJIL);
        }
        C07ZU.LIZJ("exit without anim succeed!");
    }

    public final void LJJJJ() {
        LiveAccessibilityHelper.LJIILL(LJJIJIIJI().LIZ, "已展开音浪面板双指上划可关闭");
        View view = null;
        if (this.x.LIZ()) {
            Animation animation = this.y;
            if (animation != null && !animation.hasEnded()) {
                return;
            }
            Animation animation2 = this.z;
            if ((animation2 != null && !animation2.hasEnded()) || this.F || !this.G) {
                return;
            }
            this.F = true;
            View view2 = this.p;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                view2 = null;
            }
            UtilityKotlinExtentionsKt.LJIJJ(view2);
            View viewLJJIJIIJIL = LJJIJIIJIL();
            if (viewLJJIJIIJIL != null) {
                UtilityKotlinExtentionsKt.LJIL(viewLJJIJIIJIL);
            }
            View view3 = this.p;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                view = view3;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07Z3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorBizPanelTetris anchorBizPanelTetris = this.a;
                    View view4 = this.a.p;
                    View view5 = null;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                        view4 = null;
                    }
                    float top = view4.getTop();
                    View view6 = this.a.p;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                        view6 = null;
                    }
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -(top + view6.getHeight()), 0.0f);
                    translateAnimation.setDuration(200L);
                    translateAnimation.setFillAfter(true);
                    anchorBizPanelTetris.y = translateAnimation;
                    final AnchorBizPanelTetris anchorBizPanelTetris2 = this.a;
                    Animation animation3 = anchorBizPanelTetris2.y;
                    if (animation3 != null) {
                        animation3.setAnimationListener(new Animation.AnimationListener() { // from class: X.07Z2
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation4) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation4) {
                                C07ZU.LIZJ("enter anim start!");
                                View view7 = anchorBizPanelTetris2.p;
                                if (view7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                    view7 = null;
                                }
                                UtilityKotlinExtentionsKt.LJIL(view7);
                                RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(false));
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation4) {
                                C07ZU.LIZJ("enter anim end!");
                                AnchorBizPanelTetris anchorBizPanelTetris3 = anchorBizPanelTetris2;
                                if (SharedPrefHelper.LIZIZ(anchorBizPanelTetris3.LJJIJIIJI().LIZ).LJFF("live.pref.ANCHOR_BIZ_PANEL_EXIT", 0) != 1) {
                                    C1798306uI c1798306uI = C1798306uI.LIZ;
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f112c6d);
                                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                    C06X9 c06x9 = new C06X9(c1798306uI, strLJJIII);
                                    c06x9.LJI = 5L;
                                    c06x9.LIZJ = "live.pref.ANCHOR_BIZ_PANEL_EXIT";
                                    c06x9.LIZLLL = 1;
                                    c06x9.LJII = UtilityKotlinExtentionsKt.LJIIJ(90);
                                    C06XD c06xd = new C06XD();
                                    c06xd.LIZIZ = true;
                                    c06xd.LIZ = "anchor_panel_swipe_up_json.zip";
                                    c06x9.LJ = c06xd;
                                    RxBus.LIZJ().LIZ(c06x9);
                                    C07Z9 c07z9LJJJJIZL = anchorBizPanelTetris3.LJJJJIZL();
                                    if (c07z9LJJJJIZL != null) {
                                        c07z9LJJJJIZL.LIZLLL("up");
                                    }
                                }
                                C07ZR c07zr = anchorBizPanelTetris2.f5606t;
                                View view7 = null;
                                if ((c07zr instanceof C07ZR) && c07zr != null) {
                                    c07zr.LIZ();
                                }
                                anchorBizPanelTetris2.LJJJJLI(true);
                                C07Z9 c07z9LJJJJIZL2 = anchorBizPanelTetris2.LJJJJIZL();
                                if (c07z9LJJJJIZL2 != null) {
                                    c07z9LJJJJIZL2.setStartTime(System.currentTimeMillis());
                                }
                                View view8 = anchorBizPanelTetris2.p;
                                if (view8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                    view8 = null;
                                }
                                view8.clearAnimation();
                                View view9 = anchorBizPanelTetris2.p;
                                if (view9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                                } else {
                                    view7 = view9;
                                }
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view7, new ATListenerS614S0100000_3(anchorBizPanelTetris2, 0));
                            }
                        });
                    }
                    View view7 = this.a.p;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    } else {
                        view5 = view7;
                    }
                    view5.startAnimation(this.a.y);
                }
            });
            return;
        }
        if (this.F) {
            return;
        }
        this.F = true;
        UtilityKotlinExtentionsKt.LJIL(LJJIJIIJIL());
        RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(false));
        C07ZR c07zr = this.f5606t;
        if ((c07zr instanceof C07ZR) && c07zr != null) {
            c07zr.LIZ();
        }
        LJJJJLI(true);
        C07Z9 c07z9LJJJJIZL = LJJJJIZL();
        if (c07z9LJJJJIZL != null) {
            c07z9LJJJJIZL.setStartTime(System.currentTimeMillis());
        }
        C07ZU.LIZJ("enter without anim succeed!");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        AnchorBizPanelViewModel anchorBizPanelViewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C07H7.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 6), 6)), this.r);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.q, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.e6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[179])) != null) {
            interfaceC1702506eq.LIZLLL(new AnchorBizPanelViewModel(LJJIJIIJI().LIZ, this.q));
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.q, 0L, 2);
        if (roomContextLIZLLL2 != null) {
            InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) roomContextLIZLLL2.e6.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[179]);
            ViewModel viewModel = null;
            if (interfaceC1702506eq2 != null) {
                viewModel = (ViewModel) interfaceC1702506eq2.getValue();
            }
            if ((viewModel instanceof AnchorBizPanelViewModel) && (anchorBizPanelViewModel = (AnchorBizPanelViewModel) viewModel) != null) {
                RxUtilKt.LIZIZ(anchorBizPanelViewModel.al1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 7), 6)), this.r);
                C951570alE c951570alE = anchorBizPanelViewModel.f;
                KProperty<?>[] kPropertyArr = AnchorBizPanelViewModel.f5652m;
                RxUtilKt.LIZIZ(((InterfaceC1162704Zy) c951570alE.LIZ(anchorBizPanelViewModel, kPropertyArr[1])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 8), 6)), this.r);
                RxUtilKt.LIZIZ(((InterfaceC1162704Zy) anchorBizPanelViewModel.g.LIZ(anchorBizPanelViewModel, kPropertyArr[2])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 9), 6)), this.r);
                RxUtilKt.LIZIZ(((InterfaceC1162704Zy) anchorBizPanelViewModel.h.LIZ(anchorBizPanelViewModel, kPropertyArr[3])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 10), 6)), this.r);
                ((InterfaceC1162704Zy) anchorBizPanelViewModel.i.LIZ(anchorBizPanelViewModel, kPropertyArr[4])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 11), 6));
            }
        }
        LJ(C07ZJ.LIZ);
        if (this.x.LIZ() && SharedPrefHelper.LIZIZ(LJJIJIIJI().LIZ).LJFF("live.pref.ANCHOR_BIZ_PANEL_ENTER", 0) != 1) {
            C1798306uI c1798306uI = C1798306uI.LIZ;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f112b66);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            C06X9 c06x9 = new C06X9(c1798306uI, strLJJIII);
            c06x9.LJI = 15L;
            c06x9.LIZJ = "live.pref.ANCHOR_BIZ_PANEL_ENTER";
            c06x9.LIZLLL = 1;
            c06x9.LJII = UtilityKotlinExtentionsKt.LJIIJ(74);
            C06XD c06xd = new C06XD();
            c06xd.LIZIZ = true;
            c06xd.LIZ = "anchor_panel_swipe_down_json.zip";
            c06x9.LJ = c06xd;
            Observable observableDelay = Observable.just("").delay(60L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableDelay.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c06x9, this, 1), 6)), this.r);
        }
        C07Z9 c07z9LJJJJIZL = LJJJJIZL();
        if (c07z9LJJJJIZL != null) {
            c07z9LJJJJIZL.setDataCenter(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        }
    }

    @Override // X.C07ZE
    public final void LJIILL(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C07Z9 c07z9LJJJJIZL = LJJJJIZL();
        if (c07z9LJJJJIZL != null) {
            c07z9LJJJJIZL.setTabName(tabName);
        }
    }

    public final boolean LJJJJJ(MotionEvent motionEvent) {
        Rect rect = new Rect(0, 0, this.f5605J, UtilityKotlinExtentionsKt.LJIIJ(360));
        if (!rect.contains((int) this.D, (int) this.E) || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return true;
    }

    @Override // X.C07ZE
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void LJ(C07ZL action) {
        AnchorBizPanelViewModel anchorBizPanelViewModel;
        Intrinsics.checkNotNullParameter(action, "action");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.q, 0L, 2);
        if (roomContextLIZLLL != null) {
            InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.e6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[179]);
            ViewModel viewModel = null;
            if (interfaceC1702506eq != null) {
                viewModel = (ViewModel) interfaceC1702506eq.getValue();
            }
            if ((viewModel instanceof AnchorBizPanelViewModel) && (anchorBizPanelViewModel = (AnchorBizPanelViewModel) viewModel) != null) {
                anchorBizPanelViewModel.bl1(action);
                return;
            }
        }
        C07ZU.LIZJ("send action failed! context is null.");
    }

    public final void LJJJJLI(boolean z) {
        if (z) {
            Single.create(new SingleOnSubscribe() { // from class: X.07Z6
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Integer> emiter) {
                    Intrinsics.checkNotNullParameter(emiter, "emiter");
                    this.LIZ.LJ(C07ZK.LIZ);
                    emiter.onSuccess(1);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
        } else {
            LJJJIL();
            this.B = Observable.just("").delay(this.A, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 12), 6));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d37a5);
        this.o = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewLIZJ = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        this.s = new C07ZS(view, LJJIJIIJI().LIZ, this);
        View view2 = this.o;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        this.f5606t = new C07ZR(view2, LJJIJIIJI().LIZ, this);
        View view3 = this.o;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        this.u = new C07ZC(view3, this);
        if (!this.x.LIZ()) {
            View view4 = this.o;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view4 = null;
            }
            this.v = new C07Z7(view4, this);
        }
        ArrayList<C07ZB<?>> arrayList = this.w;
        arrayList.clear();
        arrayList.add(this.s);
        arrayList.add(this.f5606t);
        arrayList.add(this.u);
        C07Z7 c07z7 = this.v;
        if (c07z7 != null) {
            arrayList.add(c07z7);
        }
        Iterator<C07ZB<?>> it = this.w.iterator();
        while (it.hasNext()) {
            C07ZB<?> next = it.next();
            if (next != null) {
                next.init();
            }
        }
        C07ZU.LIZJ("view holders inited!");
        this.q = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        C07ZU.LIZJ("anchor biz panel inited!");
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view5;
    }

    public final boolean LJJJJLL(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.H && !this.I) {
                    ALogger.i("AnchorBizPanelTetris", "action move processed");
                    if (this.D != Float.MIN_VALUE && this.E != Float.MIN_VALUE) {
                        if (motionEvent.getY() > this.E) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (motionEvent.getY() < this.E) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float fAbs = Math.abs(motionEvent.getX() - this.D);
                        float fAbs2 = Math.abs(motionEvent.getY() - this.E);
                        if (z && fAbs2 > fAbs && LJJJJJ(motionEvent) && !LJJJJJL()) {
                            LJJJJIZL().setEnterFrom(OperateSource.GESTURE.getValue());
                            C07ZU.LIZJ("try panel enter");
                            LJJJJ();
                        } else if (z2 && fAbs2 > fAbs && LJJJJJ(motionEvent) && !LJJJJJL()) {
                            C07ZU.LIZJ("try panel exit");
                            LJJJJIZL().LIZIZ("gesture");
                            LJJJJI();
                        }
                        z3 = true;
                    }
                    this.I = z3;
                }
            } else {
                C07ZU.LIZJ("action up");
                this.D = Float.MIN_VALUE;
                this.E = Float.MIN_VALUE;
                this.I = false;
                this.H = false;
                return false;
            }
        } else {
            C07ZU.LIZJ("action down");
            if (LJJJJJ(motionEvent) && !LJJJJJL()) {
                this.D = motionEvent.getX();
                this.E = motionEvent.getY();
                this.H = true;
                return true;
            }
        }
        return z3;
    }
}
