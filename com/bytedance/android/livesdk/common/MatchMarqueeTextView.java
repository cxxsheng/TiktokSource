package com.bytedance.android.livesdk.common;

import X.C044Z;
import X.C0XNL;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.common.IMarqueeView;
import com.bytedance.android.livesdk.common.MatchMarqueeTextView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class MatchMarqueeTextView extends FrameLayout implements IMarqueeView {
    public static final C044Z Companion = new Object() { // from class: X.044Z
    };
    public long animDuration;
    public Animator animator;
    public final String infix;
    public boolean isInAnimation;
    public boolean isScrollEndFinish;
    public int lastTextEndState;
    public int lastWidth;
    public IMarqueeView.MarqueeCallback marqueeCallback;
    public int marqueeSpeedPx;
    public String originText;
    public MatchTitleTextView realTextView;
    public FadingEdgeHorizontalScrollView scrollView;

    public boolean com_bytedance_android_livesdk_common_MatchMarqueeTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_common_MatchMarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class FadingEdgeHorizontalScrollView extends HorizontalScrollView {
        public boolean needLeftEdge;

        public boolean com_bytedance_android_livesdk_common_MatchMarqueeTextView$FadingEdgeHorizontalScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent ev) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            return false;
        }

        @Override // android.widget.HorizontalScrollView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_bytedance_android_livesdk_common_MatchMarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public final boolean getNeedLeftEdge() {
            return this.needLeftEdge;
        }

        @Override // android.widget.HorizontalScrollView, android.view.View
        public float getLeftFadingEdgeStrength() {
            if (this.needLeftEdge) {
                return 1.0f;
            }
            return 0.0f;
        }

        public final void setNeedLeftEdge(boolean z) {
            this.needLeftEdge = z;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FadingEdgeHorizontalScrollView(Context context) {
            this(context, null, 0);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FadingEdgeHorizontalScrollView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static boolean com_bytedance_android_livesdk_common_MatchMarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(fadingEdgeHorizontalScrollView.com_bytedance_android_livesdk_common_MatchMarqueeTextView$FadingEdgeHorizontalScrollView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, fadingEdgeHorizontalScrollView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.com.MatchMarqueeTextView$FadingEdgeHorizontalScrollView", "com_bytedance_android_livesdk_common_MatchMarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FadingEdgeHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public View getA11yDescView() {
        return this.realTextView;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public String getOriginText() {
        return this.originText;
    }

    public final MatchTitleTextView getRealTextView() {
        return this.realTextView;
    }

    public final boolean isInAnimation() {
        return this.isInAnimation;
    }

    public final boolean isScrollEndFinish() {
        return this.isScrollEndFinish;
    }

    public final void reset() {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.LJIJJ();
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void cancelAnimation() {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        this.animator = null;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public Paint getPaint() {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            return matchTitleTextView.getPaint();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void scrollToOrigin() {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.LJIJJ();
        }
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public String getContent() {
        CharSequence text;
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null && (text = matchTitleTextView.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    public final boolean startMarqueeIfNeed() {
        String str;
        int ellipsisStart = getEllipsisStart(this.originText);
        if (ellipsisStart <= 0 || (str = this.originText) == null || ellipsisStart >= str.length()) {
            return false;
        }
        cancelAnimation();
        Pair<String, Integer> marqueeTextAndWidth = getMarqueeTextAndWidth();
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setText(marqueeTextAndWidth.getFirst());
        }
        startAnimation(marqueeTextAndWidth.getSecond().intValue());
        return true;
    }

    private final String getEndAnimationText() {
        TextPaint paint;
        int ellipsisStart = getEllipsisStart(this.originText);
        if (ellipsisStart <= 0) {
            return this.originText;
        }
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null && (paint = matchTitleTextView.getPaint()) != null) {
            int width = getWidth();
            if (width <= 0) {
                return this.originText;
            }
            String str = this.originText;
            if (str != null) {
                StringBuilder sb = new StringBuilder(str.subSequence(0, ellipsisStart));
                sb.append("...");
                while (true) {
                    float f = width;
                    if (paint.measureText(sb.toString()) > f) {
                        if (sb.length() - 4 < 0) {
                            return sb.toString();
                        }
                        sb.deleteCharAt(sb.length() - 4);
                    } else {
                        while (paint.measureText(sb.toString()) < f) {
                            sb.append(' ');
                        }
                        return sb.toString();
                    }
                }
            }
        }
        return null;
    }

    private final Pair<String, Integer> getMarqueeTextAndWidth() {
        int width;
        TextPaint paint;
        TextPaint paint2;
        String endAnimationText = getEndAnimationText();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.originText);
        sb.append(this.infix);
        String strRelease = StringBuilderCache.release(sb);
        float fMeasureText = 0.0f;
        if (this.isScrollEndFinish) {
            MatchTitleTextView matchTitleTextView = this.realTextView;
            if (matchTitleTextView != null && (paint2 = matchTitleTextView.getPaint()) != null) {
                fMeasureText = paint2.measureText(strRelease);
            }
            width = ((int) fMeasureText) - getWidth();
        } else {
            MatchTitleTextView matchTitleTextView2 = this.realTextView;
            if (matchTitleTextView2 != null && (paint = matchTitleTextView2.getPaint()) != null) {
                fMeasureText = paint.measureText(strRelease);
            }
            width = (int) fMeasureText;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(endAnimationText);
        return TuplesKt.to(StringBuilderCache.release(sb2), Integer.valueOf(width));
    }

    public void setAnimationDuration(long j) {
        this.animDuration = j;
    }

    public final void setRealTextView(MatchTitleTextView matchTitleTextView) {
        this.realTextView = matchTitleTextView;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setScrollEnd(boolean z) {
        this.isScrollEndFinish = z;
    }

    public final void setScrollEndFinish(boolean z) {
        this.isScrollEndFinish = z;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setSpeed(int i) {
        this.marqueeSpeedPx = i;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithEllipsis(String str) {
        setTextWithEllipsisImmediately(str);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithFading(String str) {
        setTextWithEllipsisImmediately(str);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setIncludeFontPadding(boolean z) {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setIncludeFontPadding(z);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextColor(int i) {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setTextColor(i);
        }
    }

    private final int getDpInt(int i) {
        return (int) ((C1621630sBy.LJIIJ().density * i) + 0.5f);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void startMarqueeIfNeed(final IMarqueeView.MarqueeCallback marqueeCallback) {
        Intrinsics.checkNotNullParameter(marqueeCallback, "marqueeCallback");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.044Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MatchMarqueeTextView matchMarqueeTextView = this.a;
                matchMarqueeTextView.marqueeCallback = marqueeCallback;
                matchMarqueeTextView.startMarqueeIfNeed();
                marqueeCallback.onStart();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchMarqueeTextView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setMaxWidth(int i) {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setMaxWidth(i);
        }
        requestLayout();
        int i2 = this.lastTextEndState;
        if (i2 == 1) {
            setTextWithFading(this.originText);
        } else {
            if (i2 != 2) {
                return;
            }
            setTextWithEllipsis(this.originText);
        }
    }

    public final void setOnClickListener(Function1<? super View, Unit> function1) {
        ACListenerS40S0100000_2 aCListenerS40S0100000_2;
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            if (function1 != null) {
                aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 668);
            } else {
                aCListenerS40S0100000_2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(matchTitleTextView, aCListenerS40S0100000_2);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithFadingMode(String str) {
        this.lastTextEndState = 1;
        this.originText = str;
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setText(str);
        }
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void startMarqueeIfNeed(final Function1<? super Boolean, Unit> function1) {
        startMarqueeIfNeed(new IMarqueeView.MarqueeCallback() { // from class: X.044X
            @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
            public final void onEnd() {
            }

            @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
            public final void onStart() {
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void textNeedLeftEdge(boolean z) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setNeedLeftEdge(z);
        }
        if (z) {
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView2 = this.scrollView;
            if (fadingEdgeHorizontalScrollView2 != null) {
                fadingEdgeHorizontalScrollView2.setFadingEdgeLength(getDpInt(20));
            }
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView3 = this.scrollView;
            if (fadingEdgeHorizontalScrollView3 != null) {
                fadingEdgeHorizontalScrollView3.setScrollbarFadingEnabled(true);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithEllipsisImmediately(String str) {
        Animator animator;
        if (new SSettingKey<Boolean>() { // from class: X.04MH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && this.isInAnimation && (animator = this.animator) != null) {
            animator.cancel();
        }
        this.lastTextEndState = 2;
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.LJIJJ();
        }
        this.originText = str;
        MatchTitleTextView matchTitleTextView2 = this.realTextView;
        if (matchTitleTextView2 != null) {
            matchTitleTextView2.setText(getEndAnimationText());
        }
    }

    private final int getEllipsisStart(String str) {
        boolean z;
        MatchTitleTextView matchTitleTextView;
        TextPaint paint;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (matchTitleTextView = this.realTextView) != null && (paint = matchTitleTextView.getPaint()) != null) {
            float width = getWidth();
            if (paint.measureText(str) <= width) {
                return 0;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (i < str.length()) {
                int i3 = i2 + 1;
                sb.append(str.charAt(i));
                if (paint.measureText(sb.toString()) >= width) {
                    return i2;
                }
                i++;
                i2 = i3;
            }
        }
        return -1;
    }

    private final void startAnimation(int i) {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.scrollTo(0, 0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        long j = this.animDuration;
        if (j <= 0) {
            j = (i * 1000) / this.marqueeSpeedPx;
        }
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 42));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.044W
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.isInAnimation = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.isInAnimation = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MatchMarqueeTextView matchMarqueeTextView = this.a;
                matchMarqueeTextView.isInAnimation = false;
                IMarqueeView.MarqueeCallback marqueeCallback = matchMarqueeTextView.marqueeCallback;
                if (marqueeCallback != null) {
                    marqueeCallback.onEnd();
                }
            }
        });
        valueAnimatorOfInt.start();
        this.animator = valueAnimatorOfInt;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextSize(int i, float f) {
        MatchTitleTextView matchTitleTextView = this.realTextView;
        if (matchTitleTextView != null) {
            matchTitleTextView.setTextSize(i, f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_livesdk_common_MatchMarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MatchMarqueeTextView matchMarqueeTextView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(matchMarqueeTextView.com_bytedance_android_livesdk_common_MatchMarqueeTextView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, matchMarqueeTextView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.com.MatchMarqueeTextView", "com_bytedance_android_livesdk_common_MatchMarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchMarqueeTextView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastWidth = -1;
        this.animDuration = -1L;
        this.marqueeSpeedPx = getDpInt(24);
        this.infix = "       ";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3f36, this, true);
        this.scrollView = (FadingEdgeHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fn);
        this.realTextView = (MatchTitleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qk0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.lastWidth != getWidth() && !this.isInAnimation) {
            this.lastWidth = getWidth();
            String str = this.originText;
            if (str != null && str.length() > 0) {
                MatchTitleTextView matchTitleTextView = this.realTextView;
                if (matchTitleTextView != null) {
                    matchTitleTextView.LJIJJ();
                }
                MatchTitleTextView matchTitleTextView2 = this.realTextView;
                if (matchTitleTextView2 != null) {
                    matchTitleTextView2.setText(getEndAnimationText());
                }
            }
        }
    }
}
