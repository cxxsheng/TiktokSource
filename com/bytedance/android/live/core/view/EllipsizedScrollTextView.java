package com.bytedance.android.live.core.view;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.util.Pair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class EllipsizedScrollTextView extends AppCompatTextView {
    public Scroller a;
    public int b;
    public boolean c;
    public final String d;
    public final String e;
    public String f;
    public int g;

    @Override // android.widget.TextView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return 0.0f;
    }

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
        this.f = null;
        this.b = 0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void computeScroll() {
        Scroller scroller;
        super.computeScroll();
        Scroller scroller2 = this.a;
        if (scroller2 != null && scroller2.isFinished() && !this.c && (scroller = this.a) != null) {
            this.c = true;
            this.b = scroller.getCurrX();
            this.a.abortAnimation();
        }
    }

    private Pair<String, Integer> getEllipsizedText() {
        TextPaint paint = getPaint();
        int width = getWidth();
        if (width >= LJIJJ(paint, getText().toString())) {
            return new Pair<>("", 0);
        }
        for (int i = 1; i < getText().length(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getText().subSequence(0, i).toString());
            sb.append(this.e);
            int iLJIJJ = LJIJJ(paint, StringBuilderCache.release(sb));
            if (iLJIJJ == width) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) getText().subSequence(0, i));
                sb2.append(this.e);
                return new Pair<>(StringBuilderCache.release(sb2), 0);
            }
            if (iLJIJJ > width) {
                StringBuilder sb3 = StringBuilderCache.get();
                int i2 = i - 1;
                sb3.append((Object) getText().subSequence(0, i2));
                sb3.append(this.e);
                String strRelease = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(getText().subSequence(0, i2).toString());
                sb4.append(this.e);
                return new Pair<>(strRelease, Integer.valueOf(width - LJIJJ(paint, StringBuilderCache.release(sb4))));
            }
        }
        return new Pair<>(getText().toString(), 0);
    }

    public final void LJIJJLI() {
        Pair<String, Integer> ellipsizedText = getEllipsizedText();
        this.f = ellipsizedText.first;
        this.g = ellipsizedText.second.intValue();
        this.c = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEllipsizedText; startScroll; mEllipsizedText=");
        sb.append(this.f);
        sb.append(", mEllipsizedTextGap=");
        sb.append(this.g);
        ALogger.i("EllipsizedScrollTextView", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.f) && this.c) {
            ALogger.i("EllipsizedScrollTextView", "resumeScroll");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) getText());
            sb2.append(this.d);
            sb2.append(this.f);
            setText(StringBuilderCache.release(sb2));
            setHorizontallyScrolling(true);
            Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
            this.a = scroller;
            setScroller(scroller);
            this.a.startScroll(this.b, 0, LJIJJ(getPaint(), getText().toString()) - (LJIJJ(getPaint(), this.f) + this.b), 0, (int) ((r3 / LJIJJ(getPaint(), "正")) * 307.69232f));
            invalidate();
            this.c = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.v.EllipsizedScrollTextView", "com_bytedance_android_live_core_view_EllipsizedScrollTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public EllipsizedScrollTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setSingleLine();
        setEllipsize(null);
    }

    public final int LJIJJ(TextPaint textPaint, String str) {
        Rect rect = new Rect();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    public EllipsizedScrollTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.textViewStyle);
        this.c = true;
        this.d = "      ";
        this.e = "...  ";
        setSingleLine();
        setEllipsize(null);
    }
}
