package X;

import android.animation.Animator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1130280fPT extends C1126500fJN implements View.OnClickListener, InterfaceC1132550fT8, InterfaceC1128660fMr {
    public final PendantType a;
    public Map<Integer, View> b;
    public final C1126410fJE c;
    public final View d;
    public final C1130300fPV e;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d279e;
    }

    @Override // X.InterfaceC1132550fT8
    public final void LLLILZLLLI(boolean z) {
    }

    @Override // X.InterfaceC1132550fT8
    public boolean getRealStayOnRight() {
        return false;
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public ViewGroup getView() {
        return this;
    }

    public void setStayOnRightFlag(boolean z) {
    }

    public final PendantType getKey() {
        return this.a;
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    @Override // X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.c.query(clazz);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLIIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1130280fPT.class.getName());
            LLLIIL(this, view);
        }
    }

    @Override // X.InterfaceC1132550fT8
    public void setProgressColor(String str) {
        if (str == null || str.length() == 0) {
            str = "#ffdb73";
        }
        ((SimpleRoundProgress) LJJIJL(R.id.progress)).setProgressColor(C1127030fKE.LIZ(str));
    }

    @Override // X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        ((SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.progress)).setProgress(f);
        UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.progress), 0);
    }

    public final View LJJIJL(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1126500fJN, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.ShoppingInnerPendant", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_ShoppingInnerPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LLLIIL(ViewOnClickListenerC1130280fPT viewOnClickListenerC1130280fPT, View view) {
        String simpleName;
        viewOnClickListenerC1130280fPT.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1130280fPT.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.ShoppingInnerPendant", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_ShoppingInnerPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        TextView textView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        C1132930fTk c1132930fTkLJI;
        C1133000fTr c1133000fTrLJ;
        Intrinsics.checkNotNullParameter(config, "config");
        C1130300fPV c1130300fPV = this.e;
        c1130300fPV.getClass();
        C846240X1n c846240X1n = c1130300fPV.h;
        if (c846240X1n != null) {
            c846240X1n.LIZ(config, new C846250X1o(c1130300fPV, animatorListener));
        }
        final C1130320fPX c1130320fPX = c1130300fPV.g;
        if (c1130320fPX != null && c1130320fPX.LIZIZ != null && (textView = c1130320fPX.LIZJ) != null) {
            ViewPropertyAnimator listener = null;
            if (config.LJIIIIZZ) {
                C1132990fTq c1132990fTq = config.LJIIIZ;
                if (c1132990fTq != null && (c1133000fTrLJ = c1132990fTq.LJ()) != null) {
                    c1132930fTkLJI = c1133000fTrLJ.LJI();
                } else {
                    c1132930fTkLJI = null;
                }
                C1132920fTj.LIZ(textView, c1132930fTkLJI);
            }
            c1130320fPX.LIZJ.setText(config.LJFF);
            ViewPropertyAnimator viewPropertyAnimator = c1130320fPX.LIZLLL;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator2 = c1130320fPX.LJ;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator3 = c1130320fPX.LJFF;
            if (viewPropertyAnimator3 != null) {
                viewPropertyAnimator3.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator4 = c1130320fPX.LJI;
            if (viewPropertyAnimator4 != null) {
                viewPropertyAnimator4.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator5 = c1130320fPX.LJII;
            if (viewPropertyAnimator5 != null) {
                viewPropertyAnimator5.cancel();
            }
            c1130320fPX.LIZLLL = null;
            c1130320fPX.LJ = null;
            c1130320fPX.LJFF = null;
            c1130320fPX.LJI = null;
            c1130320fPX.LJII = null;
            View view = c1130320fPX.LIZIZ;
            if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.06f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.06f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(100L)) != null && (interpolator = duration.setInterpolator(new C1138540fcn())) != null) {
                listener = interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fPU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1130320fPX.LIZLLL = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1130320fPX.LIZIZ.setScaleX(1.0f);
                        c1130320fPX.LIZIZ.setScaleY(1.0f);
                        UIUtils.setViewVisibility(c1130320fPX.LIZIZ, 0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                        ViewPropertyAnimator interpolator2;
                        ViewPropertyAnimator duration2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1130320fPX c1130320fPX2 = c1130320fPX;
                        ViewPropertyAnimator listener2 = null;
                        c1130320fPX2.LIZLLL = null;
                        c1130320fPX2.LIZIZ.setScaleX(1.06f);
                        c1130320fPX.LIZIZ.setScaleY(1.06f);
                        UIUtils.setViewVisibility(c1130320fPX.LIZIZ, 0);
                        final C1130320fPX c1130320fPX3 = c1130320fPX;
                        View view2 = c1130320fPX3.LIZIZ;
                        if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(0.0f)) != null && (interpolator2 = viewPropertyAnimatorScaleY2.setInterpolator(new C1138540fcn())) != null && (duration2 = interpolator2.setDuration(200L)) != null) {
                            listener2 = duration2.setListener(new Animator.AnimatorListener() { // from class: X.0fPW
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    C1130320fPX c1130320fPX4 = c1130320fPX3;
                                    c1130320fPX4.LJ = null;
                                    c1130320fPX4.LIZIZ.setScaleX(1.0f);
                                    c1130320fPX3.LIZIZ.setScaleY(1.0f);
                                    UIUtils.setViewVisibility(c1130320fPX3.LIZIZ, 8);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    C1130320fPX c1130320fPX4 = c1130320fPX3;
                                    c1130320fPX4.LJ = null;
                                    c1130320fPX4.LIZIZ.setScaleX(1.0f);
                                    c1130320fPX3.LIZIZ.setScaleY(1.0f);
                                    UIUtils.setViewVisibility(c1130320fPX3.LIZIZ, 8);
                                }
                            });
                        }
                        c1130320fPX3.LJ = listener2;
                        if (listener2 != null) {
                            listener2.start();
                        }
                    }
                });
            }
            c1130320fPX.LIZLLL = listener;
            if (listener != null) {
                listener.start();
            }
            View view2 = c1130320fPX.LIZ;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, c1130320fPX.LJIIIIZZ, 1200L);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1130280fPT(Context context, PendantType key) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = new LinkedHashMap();
        C1126410fJE c1126410fJE = new C1126410fJE(context);
        this.c = c1126410fJE;
        C1130300fPV c1130300fPV = new C1130300fPV(this);
        this.e = c1130300fPV;
        C1130110fPC c1130110fPC = new C1130110fPC(this);
        C1127160fKR c1127160fKR = new C1127160fKR("ShoppingInner", this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c1130300fPV.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.k26);
        c1130300fPV.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.k27);
        c1130300fPV.d = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.k28);
        c1130300fPV.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.k24);
        c1130300fPV.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.progress);
        c1130300fPV.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.wak);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id.wal);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id._1qw_res_0x7f0ab469);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1130300fPV.a, R.id._1qz_res_0x7f0ab46c);
        c1130300fPV.g = new C1130320fPX(c1130300fPV.a, c1130300fPV.f, c1130300fPV.e);
        c1130300fPV.h = new C846240X1n(c1130300fPV.d);
        View view = c1130300fPV.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.06Rr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1650806Rr.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1650806Rr viewOnClickListenerC1650806Rr, View view2) {
                    String simpleName;
                    viewOnClickListenerC1650806Rr.getClass();
                    View.OnClickListener onClickListener = (View.OnClickListener) C1128390fMQ.LIZ(InterfaceViewOnClickListenerC1650906Rs.class);
                    if (onClickListener != null) {
                        onClickListener.onClick(view2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1650806Rr.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.blo.ShoppingInnerCenterBlock$initView$1", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_block_ShoppingInnerCenterBlock$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ViewGroup parentView = (ViewGroup) LJJIJL(R.id.k1__res_0x7f0a4adc);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        c1130110fPC.b = new FrameLayout(parentView.getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d27a0, c1130110fPC.b, false);
        c1130110fPC.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        ViewGroup viewGroup = c1130110fPC.b;
        if (viewGroup != null) {
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        parentView.addView(c1130110fPC.b, -2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        UIUtils.setViewVisibility(c1130110fPC.b, 8);
        View view2 = c1130110fPC.c;
        ViewGroup.LayoutParams layoutParams2 = view2 != null ? view2.getLayoutParams() : null;
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 5;
        }
        View view3 = c1130110fPC.c;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.06Rt
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1651006Rt.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1651006Rt viewOnClickListenerC1651006Rt, View view4) {
                    String simpleName;
                    viewOnClickListenerC1651006Rt.getClass();
                    View.OnClickListener onClickListener = (View.OnClickListener) C1128390fMQ.LIZ(InterfaceViewOnClickListenerC1651106Ru.class);
                    if (onClickListener != null) {
                        onClickListener.onClick(view4);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1651006Rt.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.blo.ShoppingInnerExtendBlock$onInitView$1", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_block_ShoppingInnerExtendBlock$onInitView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        c1127160fKR.LIZLLL();
        c1126410fJE.LIZIZ(InterfaceC1130380fPd.class, c1130300fPV);
        c1126410fJE.LIZIZ(InterfaceC1128910fNG.class, c1130110fPC);
        c1126410fJE.LIZIZ(InterfaceC1126280fJ1.class, c1127160fKR);
    }
}
