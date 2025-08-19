package X;

import Y.ACListenerS42S0100000_4;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0i1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230620i1J extends AbstractC1230380i0v implements ByteXGenericLifecycleObserver {
    public View A;
    public ViewPager2 B;
    public ViewGroup C;
    public ViewGroup D;
    public ViewGroup E;
    public ViewGroup F;
    public DuxImageView G;
    public DuxImageView H;
    public final Fragment q;
    public LayerMaskNestedScrollView r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f3098t;
    public int u;
    public final double v;
    public final ILargeFontModeService w;
    public final double x;
    public int y;
    public boolean z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LJJIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(9));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(this, 133));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03fF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ViewGroup viewGroup = this.a.D;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.a.F;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                DuxImageView duxImageView = this.a.G;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03fD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ViewGroup viewGroup = this.a.E;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = this.a.C;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                final C1230620i1J c1230620i1J = this.a;
                ViewGroup viewGroup3 = c1230620i1J.D;
                if (viewGroup3 != null) {
                    TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.03fC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final int top;
                            final int height;
                            ViewGroup viewGroup4 = c1230620i1J.D;
                            if (viewGroup4 != null) {
                                top = viewGroup4.getTop();
                            } else {
                                top = 0;
                            }
                            LayerMaskNestedScrollView layerMaskNestedScrollView = c1230620i1J.r;
                            if (layerMaskNestedScrollView != null) {
                                height = layerMaskNestedScrollView.getHeight();
                            } else {
                                height = 0;
                            }
                            DuxImageView duxImageView = c1230620i1J.G;
                            if (duxImageView != null) {
                                duxImageView.setVisibility(0);
                            }
                            final C1230620i1J c1230620i1J2 = c1230620i1J;
                            DuxImageView duxImageView2 = c1230620i1J2.G;
                            if (duxImageView2 != null) {
                                TimonTransmit.android_view_View_post(duxImageView2, new Runnable() { // from class: X.03d5
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ViewGroup.LayoutParams layoutParams;
                                        FrameLayout.LayoutParams layoutParams2;
                                        DuxImageView duxImageView3 = c1230620i1J2.G;
                                        Integer numValueOf = null;
                                        if (duxImageView3 != null) {
                                            layoutParams = duxImageView3.getLayoutParams();
                                        } else {
                                            layoutParams = null;
                                        }
                                        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                                            int i = height - top;
                                            DuxImageView duxImageView4 = c1230620i1J2.G;
                                            if (duxImageView4 != null) {
                                                numValueOf = Integer.valueOf(duxImageView4.getMeasuredHeight());
                                            }
                                            int iMax = Math.max((i - C0G0D.LJI(numValueOf)) / 2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                            layoutParams2.topMargin = iMax;
                                            layoutParams2.bottomMargin = iMax;
                                        }
                                        DuxImageView duxImageView5 = c1230620i1J2.G;
                                        if (duxImageView5 != null) {
                                            duxImageView5.requestLayout();
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230620i1J(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.v = 0.86d;
        this.w = LargeFontModeService.LIZ();
        this.x = 0.14d;
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewPager2 viewPager2;
        DuxImageView duxImageView;
        String aid;
        String authorUid;
        QLiveData<String> qLiveData;
        String value;
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, K>.a aVar2;
        MutableLiveData<Boolean> mutableLiveData;
        DialogFragment dialogFragment;
        Dialog dialog;
        Window window;
        LinearLayout linearLayout;
        View view;
        View view2;
        View view3;
        int screenHeight;
        LayerMaskNestedScrollView layerMaskNestedScrollView = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
        Long lValueOf = null;
        if (layerMaskNestedScrollView != null) {
            if (layerMaskNestedScrollView.getMeasuredHeight() > 0) {
                screenHeight = layerMaskNestedScrollView.getMeasuredHeight();
            } else {
                screenHeight = ScreenUtil.INSTANCE.getScreenHeight();
            }
            this.u = screenHeight;
        } else {
            layerMaskNestedScrollView = null;
        }
        this.r = layerMaskNestedScrollView;
        this.f3098t = (LinearLayout) getQuery().LJIIJ(R.id.content_layout).LJJIJL();
        Fragment fragment = this.q;
        if (fragment.isAdded() && !fragment.isDetached() && (view3 = fragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.apg);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Fragment fragment2 = this.q;
        if (fragment2.isAdded() && !fragment2.isDetached() && (view2 = fragment2.getView()) != null) {
            viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.znt);
        } else {
            viewPager2 = null;
        }
        this.B = viewPager2;
        ImageView imageView = (ImageView) getQuery().LJIIJ(R.id.h1r).LJJIJL();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) getQuery().LJIIJ(R.id._0k7_res_0x7f0aad27).LJJIJL();
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        } else {
            viewGroup = null;
        }
        this.C = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) getQuery().LJIIJ(R.id.vvc).LJJIJL();
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        } else {
            viewGroup2 = null;
        }
        this.D = viewGroup2;
        this.G = (DuxImageView) getQuery().LJIIJ(R.id.c_x_res_0x7f0a19ab).LJJIJL();
        Fragment fragment3 = this.q;
        if (fragment3.isAdded() && !fragment3.isDetached() && (view = fragment3.getView()) != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dw__res_0x7f0a1d7d);
        } else {
            duxImageView = null;
        }
        this.H = duxImageView;
        ViewGroup viewGroup3 = (ViewGroup) getQuery().LJIIJ(R.id.vvb).LJJIJL();
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        } else {
            viewGroup3 = null;
        }
        this.E = viewGroup3;
        ViewGroup viewGroup4 = (ViewGroup) getQuery().LJIIJ(R.id.vqu).LJJIJL();
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        } else {
            viewGroup4 = null;
        }
        this.F = viewGroup4;
        LinearLayout linearLayout2 = this.f3098t;
        if (linearLayout2 != null) {
            TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0i1L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    LinearLayout linearLayout3 = this.a.f3098t;
                    if (linearLayout3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout3, iArr);
                    }
                    C1230620i1J c1230620i1J = this.a;
                    int i = c1230620i1J.u;
                    int i2 = iArr[1];
                    double d = i;
                    c1230620i1J.y = (int) (i2 - (c1230620i1J.x * d));
                    c1230620i1J.s = (((int) (d * c1230620i1J.v)) - i) + i2;
                }
            });
        }
        Fragment fragment4 = this.q;
        if ((fragment4 instanceof ClickDescLayerMaskPopViewFragment) && (dialogFragment = (DialogFragment) fragment4) != null && (dialog = dialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null && (linearLayout = this.f3098t) != null) {
            UtilsKt.LIZLLL(linearLayout, new ALambdaS910S0100000_26(window, 185));
        }
        this.z = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
        ViewPager2 viewPager22 = this.B;
        if (viewPager22 != null) {
            viewPager22.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0i1K
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrolled(int i, float f, int i2) {
                    int i3;
                    int iLJI;
                    Integer numValueOf;
                    QLiveData<Boolean> qLiveData2;
                    QLiveData<Boolean> qLiveData3;
                    Float fValueOf;
                    DuxImageView duxImageView2;
                    View view4;
                    super.onPageScrolled(i, f, i2);
                    if (i != 0 || (i3 = this.a.y) == 0 || (iLJI = C0G0D.LJI(Integer.valueOf(i3))) == 0) {
                        return;
                    }
                    LayerMaskNestedScrollView layerMaskNestedScrollView2 = this.a.r;
                    Float fValueOf2 = null;
                    if (layerMaskNestedScrollView2 != null) {
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView2));
                    } else {
                        numValueOf = null;
                    }
                    int iLJI2 = i2 + C0G0D.LJI(numValueOf);
                    if (iLJI2 > iLJI) {
                        View view5 = this.a.A;
                        if (view5 != null) {
                            fValueOf = Float.valueOf(view5.getAlpha());
                        } else {
                            fValueOf = null;
                        }
                        if (!Intrinsics.areEqual(fValueOf, 1.0f) && (view4 = this.a.A) != null) {
                            view4.setAlpha(1.0f);
                        }
                        DuxImageView duxImageView3 = this.a.H;
                        if (duxImageView3 != null) {
                            fValueOf2 = Float.valueOf(duxImageView3.getAlpha());
                        }
                        if (!Intrinsics.areEqual(fValueOf2, 0.0f) && (duxImageView2 = this.a.H) != null) {
                            duxImageView2.setAlpha(0.0f);
                        }
                    } else {
                        float f2 = iLJI2 / iLJI;
                        View view6 = this.a.A;
                        if (view6 != null) {
                            view6.setAlpha(f2);
                        }
                        DuxImageView duxImageView4 = this.a.H;
                        if (duxImageView4 != null) {
                            duxImageView4.setAlpha(1 - f2);
                        }
                    }
                    C1230620i1J c1230620i1J = this.a;
                    if (c1230620i1J.z) {
                        boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                        int i4 = c1230620i1J.s;
                        if (iLJI2 > i4 && zIsPlaying) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                            C1230400i0x c1230400i0x = c1230620i1J.f3093m;
                            if (c1230400i0x != null && (qLiveData3 = c1230400i0x.b) != null) {
                                qLiveData3.setValue(Boolean.FALSE);
                                return;
                            }
                            return;
                        }
                        if (iLJI2 > i4 || zIsPlaying) {
                            return;
                        }
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        C1230400i0x c1230400i0x2 = c1230620i1J.f3093m;
                        if (c1230400i0x2 == null || (qLiveData2 = c1230400i0x2.b) == null) {
                            return;
                        }
                        qLiveData2.setValue(Boolean.TRUE);
                    }
                }
            });
        }
        ViewGroup viewGroup5 = this.D;
        if (viewGroup5 != null) {
            TimonTransmit.android_view_View_post(viewGroup5, new Runnable() { // from class: X.03fE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int top;
                    ViewGroup.LayoutParams layoutParams;
                    LinearLayout.LayoutParams layoutParams2;
                    ViewGroup viewGroup6 = this.a.D;
                    int height = 0;
                    if (viewGroup6 != null) {
                        top = viewGroup6.getTop();
                    } else {
                        top = 0;
                    }
                    LayerMaskNestedScrollView layerMaskNestedScrollView2 = this.a.r;
                    if (layerMaskNestedScrollView2 != null) {
                        height = layerMaskNestedScrollView2.getHeight();
                    }
                    ViewGroup viewGroup7 = this.a.C;
                    Integer numValueOf = null;
                    if (viewGroup7 != null) {
                        layoutParams = viewGroup7.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                        int i = height - top;
                        ViewGroup viewGroup8 = this.a.C;
                        if (viewGroup8 != null) {
                            numValueOf = Integer.valueOf(viewGroup8.getMeasuredHeight());
                        }
                        int iMax = Math.max((i - C0G0D.LJI(numValueOf)) / 2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        layoutParams2.topMargin = iMax;
                        layoutParams2.bottomMargin = iMax;
                    }
                    ViewGroup viewGroup9 = this.a.C;
                    if (viewGroup9 != null) {
                        viewGroup9.requestLayout();
                    }
                }
            });
        }
        DetailPagePanelFlow detailPagePanelFlow = this.j;
        if (detailPagePanelFlow != null && (aVar2 = detailPagePanelFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.g) != null) {
            mutableLiveData.observe(this.q, new C927303d6(new ALambdaS910S0100000_26(this, 186)));
        }
        DetailPagePanelFlow detailPagePanelFlow2 = this.j;
        if (detailPagePanelFlow2 != null && (aVar = detailPagePanelFlow2.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.i) != null) {
            nextLiveData.observe(this.q, new C927303d6(new ALambdaS910S0100000_26(this, 187)));
        }
        ViewGroup viewGroup6 = this.C;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup6, new ACListenerS42S0100000_4(this, 273));
        }
        String eventType = LJJIJIIJIL().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        Aweme aweme = LJJIJIIJIL().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = LJJIJIIJIL().getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        C1229530hzY c1229530hzY = this.l;
        if (c1229530hzY != null && (qLiveData = c1229530hzY.g) != null && (value = qLiveData.getValue()) != null) {
            str = value;
        }
        Aweme aweme3 = LJJIJIIJIL().getAweme();
        if (aweme3 != null) {
            lValueOf = Long.valueOf(C1667410tNo.LIZJ(aweme3));
        }
        C1230410i0y.LIZIZ(C0G0D.LJII(lValueOf), eventType, aid, authorUid, str, new ALambdaS910S0100000_26(this, 188));
    }
}
