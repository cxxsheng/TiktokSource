package com.bytedance.android.livesdk.feed.widget;

import X.C0XNL;
import X.C2284211EMe;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class LiveFeedFloatTabView extends LiveTabIndicator {
    public boolean g;
    public Animator h;
    public Animator i;
    public boolean j;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = true;
    }

    public final void LIZJ() {
        if (this.g && this.j) {
            Animator animator = this.h;
            if (animator != null && animator.isRunning()) {
                this.h.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", getTranslationY(), -getHeight());
            this.i = objectAnimatorOfFloat;
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1CVj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    this.a.j = false;
                }
            });
            this.i.start();
        }
    }

    public final void LIZLLL() {
        if (!this.g) {
            return;
        }
        Animator animator = this.h;
        if (animator != null && animator.isRunning()) {
            this.h.cancel();
        }
        setTranslationY(-getHeight());
        this.j = false;
    }

    public final void LJ() {
        if (this.g && !this.j) {
            Animator animator = this.i;
            if (animator != null && animator.isRunning()) {
                this.i.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", getTranslationY(), 0.0f);
            this.h = objectAnimatorOfFloat;
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1CVi
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    this.a.j = true;
                }
            });
            this.h.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.g = false;
        Animator animator = this.h;
        if (animator != null && animator.isRunning()) {
            this.h.cancel();
        }
        Animator animator2 = this.i;
        if (animator2 != null && animator2.isRunning()) {
            this.i.cancel();
        }
        super.onDetachedFromWindow();
    }

    public void setTabList(List<C2284211EMe> list) {
        setTitles(list);
    }

    @Override // com.bytedance.android.livesdk.feed.widget.LiveTabIndicator, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.w.LiveFeedFloatTabView", "com_bytedance_android_livesdk_feed_widget_LiveFeedFloatTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveFeedFloatTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
