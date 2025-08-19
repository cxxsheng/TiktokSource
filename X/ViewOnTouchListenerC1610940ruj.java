package X;

import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0ruj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class ViewOnTouchListenerC1610940ruj implements View.OnTouchListener {
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public boolean f;
    public VelocityTracker g;
    public boolean h;
    public final int[] i = new int[2];
    public int j;
    public int k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f3496m;
    public final /* synthetic */ C1610840ruZ n;

    public ViewOnTouchListenerC1610940ruj(C1610840ruZ c1610840ruZ) {
        this.n = c1610840ruZ;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float scaledTouchSlop;
        boolean z;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        View view2 = this.n.n;
                        if (view2 != null) {
                            view2.setEnabled(true);
                        }
                    }
                } else {
                    int i = rawX - this.c;
                    int i2 = rawY - this.d;
                    ViewGroup.LayoutParams layoutParams = this.n.containerView.getLayoutParams();
                    if (layoutParams instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        int i3 = layoutParams2.topMargin + i2;
                        C1610840ruZ c1610840ruZ = this.n;
                        int i4 = c1610840ruZ.f3494m;
                        if (i3 > i4) {
                            i3 = i4;
                        }
                        layoutParams2.topMargin = i3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1610840ruZ.containerView, layoutParams2);
                    }
                    int iAbs = Math.abs(i);
                    int iAbs2 = Math.abs(i2);
                    float f = iAbs;
                    float f2 = this.e;
                    if (f > f2 || iAbs2 > f2) {
                        this.f = false;
                    }
                    this.c = rawX;
                    this.d = rawY;
                    return true;
                }
            }
            if (this.g == null) {
                this.g = VelocityTracker.obtain();
            }
            this.g.addMovement(motionEvent);
            VelocityTracker velocityTracker = this.g;
            velocityTracker.computeCurrentVelocity(1000);
            float yVelocity = velocityTracker.getYVelocity();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.n.containerView, this.i);
            if (yVelocity <= 1000.0f && this.j <= this.i[1]) {
                z = false;
            } else {
                z = true;
            }
            this.h = z;
            if (!z && this.f && Math.abs(rawX - this.a) < this.e && Math.abs(rawY - this.b) < this.e) {
                this.n.a.performClick();
            }
            View view3 = this.n.n;
            if (view3 != null) {
                view3.setEnabled(true);
            }
            if (this.h) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.n.containerView.getLayoutParams();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginLayoutParams.topMargin, this.k);
                this.l = valueAnimatorOfInt;
                valueAnimatorOfInt.setDuration(400L);
                this.l.setInterpolator(new DecelerateInterpolator());
                TimonTransmit.android_animation_Animator_addListener(this.l, new AnimatorListenerAdapter() { // from class: X.0rub
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        UIUtils.setViewVisibility(this.a.n.a, 8);
                        C1610840ruZ c1610840ruZ2 = this.a.n;
                        UIUtils.updateLayoutMargin(c1610840ruZ2.containerView, -3, c1610840ruZ2.f3494m, -3, -3);
                        PlatformMessageHelper.INSTANCE.onMessageFinish();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        AnimatorSet animatorSet = this.a.n.g;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = this.a.n.h;
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        AnimatorSet animatorSet3 = this.a.n.i;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                    }
                });
                this.l.addUpdateListener(new AUListenerS225S0200000_32(marginLayoutParams, this, 27));
                this.l.start();
                return true;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.n.containerView.getLayoutParams();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(marginLayoutParams2.topMargin, this.n.f3494m);
            this.f3496m = valueAnimatorOfInt2;
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS225S0200000_32(marginLayoutParams2, this, 28));
            this.f3496m.setInterpolator(new DecelerateInterpolator());
            this.f3496m.setDuration(400L);
            this.f3496m.start();
            return true;
        }
        View view4 = this.n.n;
        if (view4 != null) {
            view4.setEnabled(false);
        }
        this.h = false;
        this.a = rawX;
        this.b = rawY;
        this.c = rawX;
        this.d = rawY;
        if (this.n.getContext() != null) {
            scaledTouchSlop = ViewConfiguration.get(this.n.getContext()).getScaledTouchSlop();
        } else {
            scaledTouchSlop = 0.0f;
        }
        this.e = scaledTouchSlop;
        this.f = true;
        if (this.j <= 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.n.containerView, iArr);
            this.j = iArr[1] >> 1;
            C1610840ruZ c1610840ruZ2 = this.n;
            this.k = ((c1610840ruZ2.f3494m - r2) - c1610840ruZ2.containerView.getHeight()) - 5;
            return true;
        }
        return true;
    }
}
