package com.bytedance.android.livesdk.common;

import X.C046H;
import X.C0XNL;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.common.IMarqueeView;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class MarqueeTextView extends FrameLayout implements IMarqueeView {
    public static final C046H Companion = new Object() { // from class: X.046H
    };
    public long animDuration;
    public Animator animator;
    public final String infix;
    public boolean isScrollEndFinish;
    public int lastTextEndState;
    public int marqueeSpeedPx;
    public String originText;
    public FadingEdgeHorizontalScrollView scrollView;
    public TextView userNameView;

    public boolean com_bytedance_android_livesdk_common_MarqueeTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_common_MarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithFadingMode(String str) {
    }

    public static final class FadingEdgeHorizontalScrollView extends HorizontalScrollView {
        public int maxWidthPx;
        public boolean needLeftEdge;

        public boolean com_bytedance_android_livesdk_common_MarqueeTextView$FadingEdgeHorizontalScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.widget.HorizontalScrollView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_bytedance_android_livesdk_common_MarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public final int getMaxWidthPx() {
            return this.maxWidthPx;
        }

        public final boolean getNeedLeftEdge() {
            return this.needLeftEdge;
        }

        @Override // android.widget.HorizontalScrollView, android.view.View
        public float getLeftFadingEdgeStrength() {
            if (this.needLeftEdge) {
                return super.getLeftFadingEdgeStrength();
            }
            return 0.0f;
        }

        public final void setMaxWidthPx(int i) {
            this.maxWidthPx = i;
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

        @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            if (this.maxWidthPx > 0) {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int i3 = this.maxWidthPx;
                if (i3 > 0 && size > i3) {
                    i = View.MeasureSpec.makeMeasureSpec(i3, mode);
                }
            }
            super.onMeasure(i, i2);
        }

        public static boolean com_bytedance_android_livesdk_common_MarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(fadingEdgeHorizontalScrollView.com_bytedance_android_livesdk_common_MarqueeTextView$FadingEdgeHorizontalScrollView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, fadingEdgeHorizontalScrollView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.com.MarqueeTextView$FadingEdgeHorizontalScrollView", "com_bytedance_android_livesdk_common_MarqueeTextView$FadingEdgeHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FadingEdgeHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener() { // from class: X.042w
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public View getA11yDescView() {
        return this.userNameView;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public String getOriginText() {
        return this.originText;
    }

    public final boolean isScrollEndFinish() {
        return this.isScrollEndFinish;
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
        TextView textView = this.userNameView;
        if (textView != null) {
            return textView.getPaint();
        }
        return null;
    }

    public final Paint getTextPaint() {
        TextView textView = this.userNameView;
        if (textView != null) {
            return textView.getPaint();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void scrollToOrigin() {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
    }

    public final void setUnbold() {
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    public final void cancelMarquee() {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setText(this.originText);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public String getContent() {
        CharSequence text;
        TextView textView = this.userNameView;
        if (textView != null && (text = textView.getText()) != null) {
            return text.toString();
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
            TextView textView = this.userNameView;
            if (textView != null && (paint2 = textView.getPaint()) != null) {
                fMeasureText = paint2.measureText(strRelease);
            }
            width = ((int) fMeasureText) - getWidth();
        } else {
            TextView textView2 = this.userNameView;
            if (textView2 != null && (paint = textView2.getPaint()) != null) {
                fMeasureText = paint.measureText(strRelease);
            }
            width = (int) fMeasureText;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(endAnimationText);
        return TuplesKt.to(StringBuilderCache.release(sb2), Integer.valueOf(width));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEndAnimationText() {
        /*
            r8 = this;
            java.lang.String r0 = r8.originText
            int r6 = r8.getEllipsisStart(r0)
            if (r6 > 0) goto Lb
            java.lang.String r0 = r8.originText
            return r0
        Lb:
            android.widget.TextView r0 = r8.userNameView
            r7 = 0
            if (r0 == 0) goto Lc4
            android.text.TextPaint r4 = r0.getPaint()
            if (r4 == 0) goto Lc4
            com.bytedance.android.livesdk.common.MarqueeTextView$FadingEdgeHorizontalScrollView r0 = r8.scrollView
            r1 = 0
            if (r0 == 0) goto L95
            int r0 = r0.getMaxWidthPx()
            if (r0 <= 0) goto L95
            com.bytedance.android.livesdk.common.MarqueeTextView$FadingEdgeHorizontalScrollView r0 = r8.scrollView
            if (r0 == 0) goto L93
            int r0 = r0.getMaxWidthPx()
        L29:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L93
            int r5 = r0.intValue()
        L33:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getEndAnimationText, windowLength : "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = ", max witdh "
            r2.append(r0)
            com.bytedance.android.livesdk.common.MarqueeTextView$FadingEdgeHorizontalScrollView r0 = r8.scrollView
            if (r0 == 0) goto L91
            int r0 = r0.getMaxWidthPx()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L50:
            r2.append(r0)
            java.lang.String r0 = ", width "
            r2.append(r0)
            int r0 = r8.getWidth()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r3 = "MarqueeTextView"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.String r0 = r8.originText
            if (r0 == 0) goto Lc4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.CharSequence r0 = r0.subSequence(r1, r6)
            r2.<init>(r0)
            java.lang.String r0 = "..."
            r2.append(r0)
        L7a:
            java.lang.String r0 = r2.toString()
            float r0 = r4.measureText(r0)
            float r1 = (float) r5
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L9a
            int r0 = r2.length()
            int r0 = r0 + (-4)
            r2.deleteCharAt(r0)
            goto L7a
        L91:
            r0 = r7
            goto L50
        L93:
            r5 = 0
            goto L33
        L95:
            int r0 = r8.getWidth()
            goto L29
        L9a:
            java.lang.String r0 = r2.toString()
            float r0 = r4.measureText(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lac
            r0 = 32
            r2.append(r0)
            goto L9a
        Lac:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getEndAnimationText, final string is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.String r0 = r2.toString()
            return r0
        Lc4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.common.MarqueeTextView.getEndAnimationText():java.lang.String");
    }

    public void setAnimationDuration(long j) {
        this.animDuration = j;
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
    public void setIncludeFontPadding(boolean z) {
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setIncludeFontPadding(z);
        }
    }

    public final void setNeedLeftEdge(boolean z) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setNeedLeftEdge(z);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextColor(int i) {
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void startMarqueeIfNeed(IMarqueeView.MarqueeCallback marqueeCallback) {
        Intrinsics.checkNotNullParameter(marqueeCallback, "marqueeCallback");
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void textNeedLeftEdge(boolean z) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setNeedLeftEdge(z);
        }
    }

    private final int getDpInt(int i) {
        return (int) ((C1621630sBy.LJIIJ().density * i) + 0.5f);
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void startMarqueeIfNeed(final Function1<? super Boolean, Unit> function1) {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.046G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zStartMarqueeIfNeed = this.a.startMarqueeIfNeed(false);
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zStartMarqueeIfNeed));
                }
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarqueeTextView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setMaxWidth(int i) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setMaxWidthPx(i);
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

    public final void setMinWidth(int i) {
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.setMinimumWidth(i);
        }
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
        TextView textView = this.userNameView;
        if (textView != null) {
            if (function1 != null) {
                aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 667);
            } else {
                aCListenerS40S0100000_2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS40S0100000_2);
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithEllipsis(String str) {
        this.lastTextEndState = 2;
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        this.originText = str;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.046E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("MarqueeTextView", "setTextWithEllipsis, get end animation text");
                MarqueeTextView marqueeTextView = this.a;
                TextView textView = marqueeTextView.userNameView;
                if (textView != null) {
                    textView.setText(marqueeTextView.getEndAnimationText());
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithEllipsisImmediately(String str) {
        this.lastTextEndState = 2;
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        this.originText = str;
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setText(getEndAnimationText());
        }
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextWithFading(String str) {
        this.lastTextEndState = 1;
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        this.originText = str;
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final boolean startMarqueeIfNeed(boolean z) {
        String str;
        int ellipsisStart = getEllipsisStart(this.originText);
        if (ellipsisStart <= 0 || (str = this.originText) == null || ellipsisStart >= str.length()) {
            return false;
        }
        cancelAnimation();
        ALogger.i("MarqueeTextView", "startMarqueeIfNeed, get text and width");
        Pair<String, Integer> marqueeTextAndWidth = getMarqueeTextAndWidth();
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setText(marqueeTextAndWidth.getFirst());
        }
        startAnimation(marqueeTextAndWidth.getSecond().intValue(), z);
        return true;
    }

    private final int getEllipsisStart(String str) {
        boolean z;
        TextView textView;
        TextPaint paint;
        int width;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (textView = this.userNameView) != null && (paint = textView.getPaint()) != null) {
            FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
            if (fadingEdgeHorizontalScrollView != null && fadingEdgeHorizontalScrollView.getMaxWidthPx() > 0) {
                FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView2 = this.scrollView;
                if (fadingEdgeHorizontalScrollView2 != null) {
                    width = fadingEdgeHorizontalScrollView2.getMaxWidthPx();
                }
            } else {
                width = getWidth();
            }
            Integer numValueOf = Integer.valueOf(width);
            if (numValueOf != null) {
                float fIntValue = numValueOf.intValue();
                if (paint.measureText(str) <= fIntValue) {
                    return 0;
                }
                StringBuilder sb = new StringBuilder();
                int i2 = 0;
                while (i < str.length()) {
                    int i3 = i2 + 1;
                    sb.append(str.charAt(i));
                    if (paint.measureText(sb.toString()) >= fIntValue) {
                        return i2;
                    }
                    i++;
                    i2 = i3;
                }
            }
        }
        return -1;
    }

    @Override // com.bytedance.android.livesdk.common.IMarqueeView
    public void setTextSize(int i, float f) {
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setTextSize(i, f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTextAndMarquee(final String s, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(s, "s");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.046F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MarqueeTextView marqueeTextView = this.a;
                String str = s;
                marqueeTextView.originText = str;
                TextView textView = marqueeTextView.userNameView;
                if (textView != null) {
                    textView.setText(str);
                }
                boolean zStartMarqueeIfNeed = this.a.startMarqueeIfNeed(true);
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zStartMarqueeIfNeed));
                }
            }
        });
    }

    public static boolean com_bytedance_android_livesdk_common_MarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MarqueeTextView marqueeTextView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(marqueeTextView.com_bytedance_android_livesdk_common_MarqueeTextView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, marqueeTextView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.com.MarqueeTextView", "com_bytedance_android_livesdk_common_MarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void startAnimation(int i, boolean z) {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        FadingEdgeHorizontalScrollView fadingEdgeHorizontalScrollView = this.scrollView;
        if (fadingEdgeHorizontalScrollView != null) {
            fadingEdgeHorizontalScrollView.scrollTo(0, 0);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        long j = this.animDuration;
        if (j <= 0) {
            j = (i * 1000) / this.marqueeSpeedPx;
        }
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 41));
        if (z) {
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
        }
        valueAnimatorOfInt.start();
        this.animator = valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.marqueeSpeedPx = getDpInt(24);
        this.infix = "       ";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3f31, this, true);
        this.scrollView = (FadingEdgeHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fn);
        this.userNameView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_name);
        this.animDuration = -1L;
    }

    public final void setTextShadow(float f, float f2, float f3, int i) {
        TextView textView = this.userNameView;
        if (textView != null) {
            textView.setShadowLayer(f, f2, f3, i);
        }
    }
}
