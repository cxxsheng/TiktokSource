package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1129860fOn extends C1130750fQE implements InterfaceC1130730fQC, View.OnClickListener {
    public Map<Integer, View> C;
    public View D;
    public boolean E;
    public View.OnClickListener F;
    public FloatStaySide G;
    public boolean H;
    public AnimatorSet I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2942J;

    public final AnimatorSet getAnimatorSet() {
        return this.I;
    }

    @Override // X.C1130750fQE
    public boolean getCanDrag() {
        return this.E;
    }

    @Override // X.C1130750fQE
    public boolean getEnableDragX() {
        return this.H;
    }

    @Override // X.C1130750fQE
    public FloatStaySide getStaySide() {
        return this.G;
    }

    @Override // X.C1130750fQE
    public float getBottomMargin() {
        SafeZoneArea safeZoneAreaLLLLLLLLLL;
        Float f;
        SafeZoneArea safeZoneAreaLLLLLLLLLL2;
        Float f2;
        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
        if (getStayOnRight()) {
            if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL2 = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f2 = safeZoneAreaLLLLLLLLLL2.LIZLLL) == null) {
                return 0.0f;
            }
            return f2.floatValue();
        }
        if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f = safeZoneAreaLLLLLLLLLL.LIZJ) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    @Override // X.C1130750fQE
    public float getTopMargin() {
        SafeZoneArea safeZoneAreaLLLLLLLLLL;
        Float f;
        SafeZoneArea safeZoneAreaLLLLLLLLLL2;
        Float f2;
        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
        if (getStayOnRight()) {
            if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL2 = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f2 = safeZoneAreaLLLLLLLLLL2.LIZIZ) == null) {
                return 0.0f;
            }
            return f2.floatValue();
        }
        if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f = safeZoneAreaLLLLLLLLLL.LIZ) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setCanDrag(boolean z) {
        this.E = z;
    }

    @Override // X.C1130750fQE
    public void setEnableDragX(boolean z) {
        this.H = z;
    }

    public final void setAnimatorSet(AnimatorSet animatorSet) {
        Intrinsics.checkNotNullParameter(animatorSet, "<set-?>");
        this.I = animatorSet;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.F = listener;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setStaySide(FloatStaySide floatStaySide) {
        Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
        this.G = floatStaySide;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1129860fOn(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C = new LinkedHashMap();
        this.E = true;
        this.G = FloatStaySide.SideAuto;
        this.I = new AnimatorSet();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            b(view, this);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1129860fOn.class.getName());
            b(view, this);
        }
    }

    @Override // X.C1130750fQE
    public final void LLZ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LLZ(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1fa8, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.km__res_0x7f0a482e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mrg);
    }

    public final View a(int i) {
        if (this.C == null) {
            this.C = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.C).get(Integer.valueOf(R.id.mrg));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mrg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.C.put(Integer.valueOf(R.id.mrg), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1130750fQE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ba.HideStatePendantView", "com_ss_android_ugc_pendant_base_view_base_HideStatePendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LLLILZLLLI(final boolean z) {
        if (this.p) {
            ALog.i("HideStatePendantView", "isUserDrag, return");
            return;
        }
        if (this.f2942J) {
            ALog.i("HideStatePendantView", "tryAdjustPendantPosition delay");
            return;
        }
        boolean zLIZIZ = C1131490fRQ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAdjustPendantPosition is called. fold=");
        sb.append(zLIZIZ);
        ALog.i("HideStatePendantView", StringBuilderCache.release(sb));
        if (zLIZIZ) {
            if (getX() == 0.0f && getY() == 0.0f) {
                this.f2942J = true;
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0fOp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn = this.a;
                        viewOnClickListenerC1129860fOn.f2942J = false;
                        viewOnClickListenerC1129860fOn.LLLILZLLLI(z);
                    }
                }, 100L);
            } else {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0fOo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.getMeasuredWidth() == 0) {
                            UIExtKt.LJ(this.a);
                        }
                        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn = this.a;
                        viewOnClickListenerC1129860fOn.LLLLLIL(!z, viewOnClickListenerC1129860fOn, null);
                    }
                });
            }
        }
    }

    @Override // X.C1130750fQE
    public final boolean LLZZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getX() >= a(R.id.mrg).getX() && event.getX() <= a(R.id.mrg).getX() + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 28.0f) && event.getY() >= a(R.id.mrg).getY() && event.getY() <= a(R.id.mrg).getY() + a(R.id.mrg).getHeight()) {
            return false;
        }
        return true;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public final void LIZLLL(float f, float f2) {
        LLZZZZ(f, f2);
    }

    public static void b(View view, ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn) {
        String simpleName;
        View.OnClickListener onClickListener = viewOnClickListenerC1129860fOn.F;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1129860fOn.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ba.HideStatePendantView", "com_ss_android_ugc_pendant_base_view_base_HideStatePendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1130730fQC
    public final void LJJIJL(boolean z, boolean z2, Animator.AnimatorListener animatorListener, float f) {
        int iLIZIZ = C303490BoG.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        if (z) {
            this.I.cancel();
            if (z2) {
                setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(350L);
                objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZIZ());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "x", 0.0f, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                objectAnimatorOfFloat2.setDuration(350L);
                objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZIZ());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                if (animatorListener != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
                }
                animatorSet.start();
                return;
            }
            setVisibility(8);
            return;
        }
        if (z2) {
            float f2 = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            LLZZZZ(f2, VideoPendantPosition.LIZIZ);
            setVisibility(0);
            setAlpha(1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(350L);
            objectAnimatorOfFloat3.setInterpolator(C1127020fKD.LIZ());
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "x", f2, 0.0f);
            objectAnimatorOfFloat4.setDuration(350L);
            objectAnimatorOfFloat4.setInterpolator(C1127020fKD.LIZ());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            if (animatorListener != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, animatorListener);
            }
            animatorSet2.start();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parentWidth=");
            sb.append(iLIZIZ);
            sb.append(", right=");
            sb.append(false);
            sb.append(", aim=true, x=");
            sb.append(getX());
            StringBuilderCache.release(sb);
            return;
        }
        LLZZZZ(0.0f, VideoPendantPosition.LIZIZ);
        setVisibility(0);
        setAlpha(1.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parentWidth=");
        sb2.append(iLIZIZ);
        sb2.append(", right=");
        sb2.append(false);
        sb2.append(", aim=false, x=");
        sb2.append(getX());
        StringBuilderCache.release(sb2);
    }
}
