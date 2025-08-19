package com.bytedance.android.livesdk.interactivity.comment.newinput.view;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioWaveViewV3;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class AudioWaveViewV3 extends LinearLayout {
    public final ArrayList<View> a;
    public final ArrayList<ValueAnimator> b;
    public volatile short[] c;
    public final Random d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public boolean l;

    public final void LIZ() {
        Iterator<ValueAnimator> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ValueAnimator next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.cancel();
        }
        this.l = true;
        this.c = null;
    }

    public final int getViewAnimatorHeight() {
        if (this.c != null) {
            short[] sArr = this.c;
            Intrinsics.checkNotNull(sArr);
            if (sArr.length != 0) {
                Intrinsics.checkNotNull(this.c);
                Random random = this.d;
                Intrinsics.checkNotNull(this.c);
                float fAbs = (3 * Math.abs(r2[random.nextInt(r0.length)])) / 32767;
                double d = fAbs;
                if (d > 0.6d) {
                    return this.e;
                }
                if (d < 0.1d) {
                    return this.f;
                }
                return RangesKt___RangesKt.coerceAtMost((int) (((r3 - r2) * fAbs) + this.f), this.e);
            }
        }
        return this.f;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.v.AudioWaveViewV3", "com_bytedance_android_livesdk_interactivity_comment_newinput_view_AudioWaveViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        if (i != 0 && isAttachedToWindow()) {
            LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioWaveViewV3(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.d = new Random();
        this.l = true;
        if (attributeSet != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040efc, R.attr.__res_0x7f040efd, R.attr.__res_0x7f040efe, R.attr.__res_0x7f040eff, R.attr.__res_0x7f040f00, R.attr.__res_0x7f040f01, R.attr.__res_0x7f040f02, R.attr.__res_0x7f040f06, R.attr.__res_0x7f040f07})) != null) {
            this.e = (int) typedArrayObtainStyledAttributes.getDimension(5, UIUtils.dip2Px(context, 24.0f));
            this.f = (int) typedArrayObtainStyledAttributes.getDimension(6, UIUtils.dip2Px(context, 4.0f));
            this.g = (int) typedArrayObtainStyledAttributes.getDimension(4, UIUtils.dip2Px(context, 4.0f));
            this.h = (int) typedArrayObtainStyledAttributes.getDimension(8, UIUtils.dip2Px(context, 2.0f));
            this.i = (int) typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 1.0f));
            this.j = typedArrayObtainStyledAttributes.getInt(2, 13);
            this.k = typedArrayObtainStyledAttributes.getInt(0, 300);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            final View view = new View(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.h, this.f);
            int i3 = this.g >> 1;
            layoutParams.setMargins(i3, 0, i3, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(this.i);
            gradientDrawable.setColor(-1);
            view.setBackground(gradientDrawable);
            this.a.add(view);
            addView(view);
            ArrayList<ValueAnimator> arrayList = this.b;
            final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 2);
            valueAnimatorOfInt.setRepeatCount(1);
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view) { // from class: X.07oV
                public final View a;

                {
                    Intrinsics.checkNotNullParameter(view, "animatorView");
                    this.a = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    layoutParams2.height = ((Integer) animatedValue).intValue();
                    view2.requestLayout();
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter(this, valueAnimatorOfInt) { // from class: X.08Ka
                public DelegateAnimatorListener _d_p;
                public final AudioWaveViewV3 a;
                public final ValueAnimator b;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AudioWaveViewV3 audioWaveViewV3 = this.a;
                    if (audioWaveViewV3.l) {
                        return;
                    }
                    ValueAnimator valueAnimator = this.b;
                    int viewAnimatorHeight = audioWaveViewV3.getViewAnimatorHeight();
                    valueAnimator.setIntValues(this.a.f, viewAnimatorHeight);
                    valueAnimator.setDuration((this.a.k * viewAnimatorHeight) / r4.e);
                    valueAnimator.start();
                }

                {
                    Intrinsics.checkNotNullParameter(this, "waveView");
                    Intrinsics.checkNotNullParameter(valueAnimatorOfInt, "animator");
                    this.a = this;
                    this.b = valueAnimatorOfInt;
                }
            });
            arrayList.add(valueAnimatorOfInt);
        }
    }
}
