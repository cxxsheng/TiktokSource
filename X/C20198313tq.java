package X;

import X.C0YTW;
import X.C20198313tq;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.listen.v2.api.ListenAwemeSkylightApi;
import com.ss.android.ugc.aweme.listen.v2.widget.GraduallyRevealFrameLayout;
import com.ss.android.ugc.aweme.listen.v2.widget.SkylightBGDrawable;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.13tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20198313tq extends C20193613t5 {
    public final C20198613tt b;
    public final MutableLiveData<Boolean> c;
    public boolean d;
    public View e;
    public ViewPager2 f;
    public GraduallyRevealFrameLayout g;
    public RecyclerView h;
    public View i;
    public View j;
    public final Lazy k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f4116m;
    public final Lazy n;
    public final Lazy o;

    public final void LJI() {
        if (LIZIZ().isAdded()) {
            this.a.LIZ().l = false;
            ArrayList arrayList = (ArrayList) this.a.LIZ().f10995m;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                arrayList.clear();
            }
        }
    }

    public final int LJII() {
        int measuredHeight;
        int measuredHeight2;
        SkylightBGDrawable skylightBGDrawable;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Fragment fragmentLIZIZ = LIZIZ();
        Drawable background = null;
        if (!fragmentLIZIZ.isAdded()) {
            fragmentLIZIZ = null;
        }
        int i = 0;
        if (fragmentLIZIZ != null && (view = fragmentLIZIZ.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5x)) != null) {
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        GraduallyRevealFrameLayout graduallyRevealFrameLayout = this.g;
        if (graduallyRevealFrameLayout != null) {
            measuredHeight2 = graduallyRevealFrameLayout.getMeasuredHeight();
        } else {
            measuredHeight2 = 0;
        }
        GraduallyRevealFrameLayout graduallyRevealFrameLayout2 = this.g;
        if (graduallyRevealFrameLayout2 != null) {
            background = graduallyRevealFrameLayout2.getBackground();
        }
        if ((background instanceof SkylightBGDrawable) && (skylightBGDrawable = (SkylightBGDrawable) background) != null) {
            i = skylightBGDrawable.b;
        }
        return ((measuredHeight2 - measuredHeight) - i) - C853520XTn.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20198313tq(C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C20198613tt c20198613tt = new C20198613tt(LIZIZ());
        this.b = c20198613tt;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.c = mutableLiveData;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 355));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(611));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(612));
        feedContext.LIZ().j = mutableLiveData;
        c20198613tt.h.LIZ.observe(LIZIZ(), new C1310904xs(new ALambdaS924S0100000_40(this, 161)));
        mutableLiveData.observe(LIZIZ(), new C1310904xs(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.listen.v2.components.SkylightComponent$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                ViewPager2 viewPager2;
                RecyclerView recyclerViewLIZJ;
                float f;
                float f2;
                final int measuredHeight;
                boolean z;
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                ViewPropertyAnimator duration;
                ViewPropertyAnimator interpolator;
                ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                ViewPropertyAnimator viewPropertyAnimatorRotation;
                ViewPropertyAnimator duration2;
                ViewPropertyAnimator interpolator2;
                GraduallyRevealFrameLayout graduallyRevealFrameLayout;
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Boolean bool2 = bool;
                if (bool2 != null) {
                    final C20198313tq c20198313tq = this.this$0;
                    final boolean zBooleanValue = bool2.booleanValue();
                    GraduallyRevealFrameLayout graduallyRevealFrameLayout2 = c20198313tq.g;
                    if (graduallyRevealFrameLayout2 != null && c20198313tq.d && (viewPager2 = c20198313tq.f) != null && (recyclerViewLIZJ = C0YTW.LIZJ(viewPager2)) != null && recyclerViewLIZJ.getScrollState() == 0) {
                        if (zBooleanValue) {
                            f = 180.0f;
                        } else {
                            f = 360.0f;
                        }
                        float f3 = 0.0f;
                        if (zBooleanValue) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                            f3 = -TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        }
                        Fragment fragmentLIZIZ = c20198313tq.LIZIZ();
                        if (fragmentLIZIZ.isAdded() && (view = fragmentLIZIZ.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5x)) != null) {
                            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        RecyclerView recyclerView = c20198313tq.h;
                        if (recyclerView != null && recyclerView.getMeasuredHeight() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        booleanRef.element = !z;
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = c20198313tq.LJII();
                        if (zBooleanValue && (graduallyRevealFrameLayout = c20198313tq.g) != null) {
                            graduallyRevealFrameLayout.setVisibility(0);
                        }
                        c20198313tq.a.LIZ().l = true;
                        ValueAnimator valueAnimator = c20198313tq.f4116m;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        View view2 = c20198313tq.e;
                        if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate2.rotation(f)) != null && (duration2 = viewPropertyAnimatorRotation.setDuration(300L)) != null && (interpolator2 = duration2.setInterpolator((InterpolatorC699100RNp) c20198313tq.n.getValue())) != null) {
                            interpolator2.start();
                        }
                        RecyclerView recyclerView2 = c20198313tq.h;
                        if (recyclerView2 != null && (viewPropertyAnimatorAnimate = recyclerView2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f2)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(f3)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (interpolator = duration.setInterpolator((InterpolatorC699100RNp) c20198313tq.o.getValue())) != null) {
                            interpolator.start();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c20198313tq.l, f2);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.setInterpolator((InterpolatorC699100RNp) c20198313tq.o.getValue());
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.13tk
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator v) {
                                RecyclerView recyclerView3;
                                Intrinsics.checkNotNullParameter(v, "v");
                                Object animatedValue = v.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                if (!booleanRef.element && ((recyclerView3 = c20198313tq.h) == null || recyclerView3.getMeasuredHeight() != 0)) {
                                    booleanRef.element = true;
                                    intRef.element = c20198313tq.LJII();
                                }
                                C20198313tq c20198313tq2 = c20198313tq;
                                c20198313tq2.l = fFloatValue;
                                GraduallyRevealFrameLayout graduallyRevealFrameLayout3 = c20198313tq2.g;
                                if (graduallyRevealFrameLayout3 != null) {
                                    graduallyRevealFrameLayout3.setDrawPercent(fFloatValue);
                                }
                                c20198313tq.a.LIZ().n.setValue(Float.valueOf(fFloatValue));
                                c20198313tq.a.LIZ().o.setValue(Integer.valueOf(measuredHeight + ((int) (fFloatValue * intRef.element))));
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.13tr
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c20198313tq.LJI();
                                c20198313tq.f4116m = null;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                GraduallyRevealFrameLayout graduallyRevealFrameLayout3;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (!zBooleanValue && Intrinsics.areEqual(c20198313tq.c.getValue(), Boolean.FALSE) && (graduallyRevealFrameLayout3 = c20198313tq.g) != null) {
                                    graduallyRevealFrameLayout3.setVisibility(8);
                                }
                                c20198313tq.LJI();
                                c20198313tq.f4116m = null;
                            }
                        });
                        valueAnimatorOfFloat.start();
                        c20198313tq.f4116m = valueAnimatorOfFloat;
                        if (zBooleanValue) {
                            View view3 = c20198313tq.e;
                            if (view3 != null) {
                                view3.setContentDescription("按钮，已展开");
                            }
                            View view4 = c20198313tq.i;
                            if (view4 != null) {
                                view4.setVisibility(0);
                            }
                        } else {
                            View view5 = c20198313tq.e;
                            if (view5 != null) {
                                view5.setContentDescription("按钮，已收起");
                            }
                            View view6 = c20198313tq.i;
                            if (view6 != null) {
                                view6.setVisibility(8);
                            }
                        }
                        String str = "已展开";
                        if (Build.VERSION.SDK_INT >= 28) {
                            if (!zBooleanValue) {
                                str = "已收起";
                            }
                            graduallyRevealFrameLayout2.setAccessibilityPaneTitle(str);
                        } else {
                            if (!zBooleanValue) {
                                str = "已收起";
                            }
                            graduallyRevealFrameLayout2.announceForAccessibility(str);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    @Override // X.C20193613t5
    public final void LJFF(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        Drawable background;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SkylightBGDrawable skylightBGDrawable;
        Context context;
        ViewGroup viewGroup2;
        int i;
        GraduallyRevealFrameLayout graduallyRevealFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        final C20198613tt c20198613tt = this.b;
        Boolean value = c20198613tt.e.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            c20198613tt.e.postValue(bool);
            ((ListenAwemeSkylightApi) c20198613tt.g.getValue()).getSkylightItems().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C084J>() { // from class: X.13tu
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c20198613tt.f.add(d);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ALog.e("LASkylightSource", "getSkylightItems error", e);
                    c20198613tt.LIZ(null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C084J c084j) {
                    C084J t2 = c084j;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.LIZIZ() == 0) {
                        c20198613tt.e.setValue(Boolean.FALSE);
                        c20198613tt.d.setValue(t2.LIZ());
                        c20198613tt.b.setValue(Boolean.TRUE);
                        return;
                    }
                    c20198613tt.LIZ(t2);
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5u);
        int i2 = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3023));
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n5w);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.n4__res_0x7f0a5e63);
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Integer numValueOf = Integer.valueOf(viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
            if (numValueOf.intValue() >= 0) {
                int iIntValue = numValueOf.intValue();
                View view2 = LIZIZ().getView();
                if (view2 != null && (context = view2.getContext()) != null) {
                    View view3 = new View(context);
                    view3.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3022));
                    view3.setContentDescription("收起面板");
                    this.i = view3;
                    Fragment fragmentLIZIZ = LIZIZ();
                    if (fragmentLIZIZ.isAdded()) {
                        View view4 = fragmentLIZIZ.getView();
                        if ((view4 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view4) != null) {
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup2.getContext());
                            if (C565650M0i.LIZIZ()) {
                                i = R.layout.__res_0x7f0d21d3;
                            } else {
                                i = R.layout.__res_0x7f0d21d4;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup2, false);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof GraduallyRevealFrameLayout) && (graduallyRevealFrameLayout = (GraduallyRevealFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                                this.g = graduallyRevealFrameLayout;
                                this.f = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.n50);
                                viewGroup.addView(view3, iIntValue + 1, new ViewGroup.LayoutParams(-1, -1));
                                viewGroup.addView(graduallyRevealFrameLayout, iIntValue + 2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(graduallyRevealFrameLayout, new View.OnClickListener() { // from class: X.04gu
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view5) {
                                        ViewEventTracker.onViewClick(view5);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view5);
                                        } else {
                                            OperateMonitor.onClick(view5, ViewOnClickListenerC1205704gu.class.getName());
                                            LIZ(this, view5);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1205704gu viewOnClickListenerC1205704gu, View view5) {
                                        String simpleName;
                                        viewOnClickListenerC1205704gu.getClass();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1205704gu.toString());
                                                sb.append(',');
                                                if (view5 == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view5.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.com7.SkylightComponent$onViewCreated$1$2", "com_ss_android_ugc_aweme_listen_v2_components_SkylightComponent$onViewCreated$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(graduallyRevealFrameLayout, R.id.n5h);
                                if (recyclerView != null) {
                                    recyclerView.setAdapter((RecyclerView.Adapter) this.k.getValue());
                                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                                    C853520XTn.LIZ(recyclerView);
                                } else {
                                    recyclerView = null;
                                }
                                this.h = recyclerView;
                            }
                        }
                    }
                }
            }
        }
        GraduallyRevealFrameLayout graduallyRevealFrameLayout2 = this.g;
        if (graduallyRevealFrameLayout2 != null) {
            background = graduallyRevealFrameLayout2.getBackground();
        } else {
            background = null;
        }
        if ((background instanceof SkylightBGDrawable) && (skylightBGDrawable = (SkylightBGDrawable) background) != null) {
            i2 = skylightBGDrawable.b;
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = -2;
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i2;
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams2);
        }
    }
}
