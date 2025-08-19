package com.bytedance.android.live.liveinteract.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C668970Q5s;
import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.MultiRevenueMarqueeConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class MarqueeTextView extends AppCompatTextView {
    public Scroller a;
    public final String b;
    public String c;
    public final int d;
    public boolean e;
    public boolean f;

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setEllipsize(null);
        setTranslationX(0.0f);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setEllipsize(null);
        Scroller scroller = this.a;
        if (scroller != null) {
            scroller.abortAnimation();
            this.a = null;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.a;
        if (scroller != null && this.f && scroller.isFinished()) {
            if (this.a != null) {
                ALogger.i("MarqueeTextView", "resetScroll");
                this.a.abortAnimation();
                scrollTo(0, 0);
            }
            LJIJJLI();
        }
    }

    public final void LJIJJLI() {
        String str = this.c;
        if (str == null) {
            return;
        }
        int iLJIJJ = LJIJJ(str) - getWidth();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startScroll distance ");
        sb.append(iLJIJJ);
        ALogger.i("MarqueeTextView", StringBuilderCache.release(sb));
        if (iLJIJJ <= 0) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.c);
        sb2.append(this.b);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(this.c);
        String strRelease2 = StringBuilderCache.release(sb3);
        int iLJIJJ2 = LJIJJ(strRelease2) - LJIJJ(this.c);
        setText(strRelease2);
        setHorizontallyScrolling(true);
        Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
        this.a = scroller;
        setScroller(scroller);
        this.a.startScroll(0, 0, iLJIJJ2, 0, (1000 / C1621630sBy.LIZJ(this.d)) * iLJIJJ2);
        invalidate();
        if (this.e) {
            setHorizontalFadingEdgeEnabled(true);
            setFadingEdgeLength(50);
        }
    }

    public void setFadingEdge(boolean z) {
        this.e = z;
    }

    public void setInfinite(boolean z) {
        this.f = z;
    }

    public final int LJIJJ(String str) {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    public void setOriginText(CharSequence charSequence) {
        this.c = charSequence.toString();
        if (this.a != null) {
            ALogger.i("MarqueeTextView", "resetScroll");
            this.a.abortAnimation();
            scrollTo(0, 0);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.MarqueeTextView", "com_bytedance_android_live_liveinteract_view_MarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setSingleLine();
        setEllipsize(null);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.textViewStyle);
        this.b = "              ";
        this.d = ((MultiRevenueMarqueeConfig) C668970Q5s.C0.getValue(null, C668970Q5s.LIZ[313])).getScrollSpeed();
        this.e = false;
        this.f = false;
        setSingleLine();
        setEllipsize(null);
    }
}
