package com.bytedance.android.format.live.rips.interaction;

import X.C0XNL;
import X.C1285804tp;
import X.InterpolatorC300840Bjz;
import Y.ATListenerS628S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class FormatLiveInteractGestureDetectView extends ConstraintLayout {
    public ConstraintLayout a;
    public ConstraintLayout b;
    public float c;
    public float d;
    public long e;
    public float f;
    public float g;

    @Subscribe
    public final void onClearScreenEvent(C1285804tp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        D1(-1.0f, 0.0f);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.FormatLiveInteractGestureDetectView", "com_bytedance_android_format_live_rips_interaction_FormatLiveInteractGestureDetectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormatLiveInteractGestureDetectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean D1(float f, float f2) {
        boolean z;
        boolean z2;
        ConstraintLayout constraintLayout = this.a;
        if (constraintLayout == null) {
            return false;
        }
        float width = constraintLayout.getWidth();
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudienceFling, isFromActionUp: ");
        sb.append(true);
        sb.append(", flingRight: ");
        sb.append(z);
        ALogger.d("FormatLiveInteractGestureDetectView", StringBuilderCache.release(sb));
        if (!z) {
            if (constraintLayout.getTranslationX() > 0.0f) {
                z2 = true;
            }
            return false;
        }
        z2 = false;
        if (z && constraintLayout.getX() != width) {
            constraintLayout.animate().x(width).setDuration(200L).setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.07nL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            }).start();
            ConstraintLayout constraintLayout2 = this.b;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            return true;
        }
        if (z2 && constraintLayout.getX() != 0.0f) {
            constraintLayout.animate().x(0.0f).setDuration(200L).setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f)).setListener(new AnimatorListenerAdapter() { // from class: X.07nM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            }).start();
            ConstraintLayout constraintLayout3 = this.b;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveInteractGestureDetectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!new SSettingKey<Boolean>() { // from class: X.0OqJ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS628S0100000_22(this, 0));
        }
    }
}
