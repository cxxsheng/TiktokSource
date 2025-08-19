package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1126940fK5 extends C1126500fJN implements View.OnClickListener, InterfaceC1132550fT8, InterfaceC1128660fMr {
    public final PendantType a;
    public Map<Integer, View> b;
    public final C1126410fJE c;
    public final ArrayList<InterfaceC1130010fP2> d;
    public final View e;
    public final View f;

    private final int getDragFoldLayoutId() {
        return R.layout.__res_0x7f0d1fa8;
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d2793;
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

    public final ArrayList<InterfaceC1130010fP2> getBlockList() {
        return this.d;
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
            LJJIJL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1126940fK5.class.getName());
            LJJIJL(this, view);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.ShoppingAllowancePendant", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_ShoppingAllowancePendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        ((SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.progress)).setProgress(f);
        if (!GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateProgress ");
            sb.append(f);
            sb.append("  ");
            ALog.i("ShoppingAllowancePendant", StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.progress).setVisibility(0);
    }

    @Override // X.InterfaceC1132550fT8
    public void setProgressColor(String str) {
        if (str == null || str.length() == 0) {
            str = "#ffdb73";
        }
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(R.id.progress));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(R.id.progress), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        ((SimpleRoundProgress) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setProgressColor(C1127030fKE.LIZ(str));
    }

    @Override // X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        ALog.i("ShoppingAllowancePendant", "playOpenRedPacketAnimation ");
    }

    public static void LJJIJL(ViewOnClickListenerC1126940fK5 viewOnClickListenerC1126940fK5, View view) {
        String simpleName;
        viewOnClickListenerC1126940fK5.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1126940fK5.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.ShoppingAllowancePendant", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_ShoppingAllowancePendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1126940fK5(Context context, PendantType key) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = new LinkedHashMap();
        C1138090fc4 c1138090fc4 = new C1138090fc4(this);
        C1126410fJE c1126410fJE = new C1126410fJE(context);
        this.c = c1126410fJE;
        this.d = new ArrayList<>();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getDragFoldLayoutId(), this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setVisibility(8);
        EventBusWrapper.register(this);
        c1138090fc4.b = c1126410fJE;
        c1126410fJE.LIZIZ(InterfaceC1134030fVW.class, c1138090fc4);
        c1126410fJE.LIZIZ(InterfaceC1132550fT8.class, this);
        c1126410fJE.LIZIZ(InterfaceC1128760fN1.class, new InterfaceC1128760fN1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0fKC
            public final View a;
            public final View b;

            @Override // X.InterfaceC1128720fMx
            public final void LIZLLL(C1128110fLy c1128110fLy) {
                ViewParent parent;
                ViewParent parent2 = this.a.getParent();
                View view = null;
                if (parent2 != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
                if (view == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("playLeftBottomHideAnimation, container=null, pendantView=");
                    sb.append(this.a);
                    C779860Ubl.LIZIZ("DragFoldBlock", StringBuilderCache.release(sb));
                    c1128110fLy.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
                    return;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "x", view.getX(), -view.getWidth());
                objectAnimatorOfFloat.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "y", view.getY(), C303490BoG.LIZ(view.getContext()));
                objectAnimatorOfFloat2.setDuration(200L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, c1128110fLy);
                animatorSet.start();
            }

            {
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "pendantView");
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "dragFoldView");
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            }

            public static void LJJLIIJ(Animator.AnimatorListener animatorListener, View view, View view2) {
                view2.setVisibility(0);
                view.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "x", -view.getMeasuredWidth(), 0.0f);
                objectAnimatorOfFloat.setDuration(350L);
                objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZ());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(350L);
                objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZ());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                if (animatorListener != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
                }
                animatorSet.start();
            }

            public static void LJJLJ(final Animator.AnimatorListener animatorListener, final View view, final View view2) {
                view2.setVisibility(0);
                view.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "x", view.getX(), -view.getMeasuredWidth());
                objectAnimatorOfFloat.setDuration(350L);
                objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZIZ());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(350L);
                objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZIZ());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03rK
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationRepeat(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationStart(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view2.setVisibility(8);
                        view.setAlpha(1.0f);
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationEnd(animation);
                        }
                    }
                });
                animatorSet.start();
            }

            @Override // X.InterfaceC1128720fMx
            public final void LJJIJL(boolean z, boolean z2, Animator.AnimatorListener animatorListener) {
                ViewParent parent;
                int i;
                ViewParent parent2 = this.a.getParent();
                View view = null;
                if (parent2 != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
                if (view == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changeDragFoldViewHideStatus, container=null, pendantView=");
                    sb.append(this.a);
                    C779860Ubl.LIZIZ("DragFoldBlock", StringBuilderCache.release(sb));
                    if (animatorListener != null) {
                        animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
                        return;
                    }
                    return;
                }
                if (z2) {
                    if (z) {
                        LJJLJ(animatorListener, view, this.b);
                        return;
                    } else {
                        LJJLIIJ(animatorListener, view, this.b);
                        return;
                    }
                }
                View view2 = this.b;
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view2.setVisibility(i);
                if (animatorListener == null) {
                    return;
                }
                animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            }

            @Override // X.InterfaceC1128720fMx
            public final void LJJJZ(boolean z, boolean z2, Animator.AnimatorListener animatorListener) {
                ViewParent parent;
                int i;
                ViewParent parent2 = this.a.getParent();
                View view = null;
                if (parent2 != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
                if (view == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changePendantViewHideStatus, container=null, pendantView=");
                    sb.append(this.a);
                    C779860Ubl.LIZIZ("DragFoldBlock", StringBuilderCache.release(sb));
                    if (animatorListener != null) {
                        animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
                        return;
                    }
                    return;
                }
                if (z2) {
                    if (z) {
                        LJJLJ(animatorListener, view, this.a);
                        return;
                    } else {
                        LJJLIIJ(animatorListener, view, this.a);
                        return;
                    }
                }
                View view2 = this.a;
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view2.setVisibility(i);
                if (animatorListener == null) {
                    return;
                }
                animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            }
        });
        c1126410fJE.LIZIZ(InterfaceC1128290fMG.class, new C1127000fKB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate));
        c1126410fJE.LIZIZ(InterfaceC1126340fJ7.class, new InterfaceC1126340fJ7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.06Rw
            public final View a;
            public boolean b;

            @Override // X.InterfaceC1126330fJ6
            public final void activate() {
                if (!this.b) {
                    this.b = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2d).setVisibility(0);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n_s)).setVisibility(8);
                }
            }

            @Override // X.InterfaceC1126330fJ6
            public final void deactivate() {
                if (this.b) {
                    this.b = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2d).setVisibility(8);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n_s)).setVisibility(0);
                }
            }

            {
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "pendantView");
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.b = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n_s), new View.OnClickListener() { // from class: X.06Rv
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1651206Rv.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1651206Rv viewOnClickListenerC1651206Rv, View view) {
                        String simpleName;
                        viewOnClickListenerC1651206Rv.getClass();
                        View.OnClickListener onClickListener = (View.OnClickListener) C1128380fMP.LIZ(InterfaceViewOnClickListenerC1126320fJ5.class);
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1651206Rv.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.blo.ActivateBlock$1", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_block_ActivateBlock$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.08RT
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08RT.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08RT c08rt, View view) {
                String simpleName;
                c08rt.getClass();
                ALog.i("ShoppingAllowancePendant", "pendantView onClick");
                C08RV c08rv = (C08RV) C1128380fMP.LIZ(C08RV.class);
                if (c08rv != null) {
                    c08rv.LJJJJJ();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08rt.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.ShoppingAllowancePendant$initView$1", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_ShoppingAllowancePendant$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new View.OnClickListener() { // from class: X.08RU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08RU.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08RU c08ru, View view) {
                String simpleName;
                c08ru.getClass();
                ALog.i("ShoppingAllowancePendant", "dragFoldView onClick");
                C08RV c08rv = (C08RV) C1128380fMP.LIZ(C08RV.class);
                if (c08rv != null) {
                    c08rv.LLLZLZ();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08ru.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.all7.ShoppingAllowancePendant$initView$2", "com_ss_android_ugc_pendant_base_new_pendant_frame_allowance_ShoppingAllowancePendant$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
