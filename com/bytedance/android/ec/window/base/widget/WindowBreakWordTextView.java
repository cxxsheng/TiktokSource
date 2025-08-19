package com.bytedance.android.ec.window.base.widget;

import X.C0XNL;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WindowBreakWordTextView extends AppCompatTextView {
    public CharSequence a;
    public boolean b;
    public final float[] c;
    public final SpannableStringBuilder d;
    public CharSequence e;
    public int f;
    public boolean g;

    @Override // android.view.View
    public final void requestLayout() {
        if (!this.g) {
            super.requestLayout();
        }
    }

    public final void LJIJJ() {
        float f;
        int i = 0;
        if (this.e.length() == 0) {
            return;
        }
        this.b = true;
        this.g = true;
        float paddingLeft = (this.f - getPaddingLeft()) - getPaddingRight();
        CharSequence charSequence = this.e;
        this.d.clear();
        this.d.clearSpans();
        int maxLines = TextViewCompat.getMaxLines(this);
        int i2 = 0;
        int i3 = 0;
        while (i2 < maxLines) {
            if (i2 == 0) {
                float size = 0.0f;
                if (charSequence instanceof Spanned) {
                    Object[] spans = ((Spanned) charSequence).getSpans(i, charSequence.length(), ReplacementSpan.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    size = 0.0f;
                    for (Object obj : spans) {
                        ReplacementSpan replacementSpan = (ReplacementSpan) obj;
                        Spanned spanned = (Spanned) charSequence;
                        charSequence = charSequence;
                        size += replacementSpan.getSize(getPaint(), charSequence, spanned.getSpanStart(replacementSpan), spanned.getSpanEnd(replacementSpan), getPaint().getFontMetricsInt());
                    }
                }
                f = paddingLeft - size;
            } else {
                f = paddingLeft;
            }
            int iBreakText = getPaint().breakText(charSequence, i3, charSequence.length(), true, f, this.c) + i3;
            if (iBreakText < charSequence.length()) {
                float fMeasureText = this.c[i];
                while (iBreakText < charSequence.length()) {
                    int i4 = iBreakText + 1;
                    fMeasureText += getPaint().measureText(charSequence, iBreakText, i4);
                    if (fMeasureText > f) {
                        break;
                    } else {
                        iBreakText = i4;
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder = this.d;
            CharSequence charSequenceSubSequence = charSequence.subSequence(i3, iBreakText);
            spannableStringBuilder.append(charSequenceSubSequence);
            if (charSequenceSubSequence instanceof Spanned) {
                int length = spannableStringBuilder.length();
                int length2 = length - charSequenceSubSequence.length();
                Object[] spans2 = spannableStringBuilder.getSpans(length2, length, Object.class);
                Intrinsics.checkNotNull(spans2);
                for (Object obj2 : spans2) {
                    spannableStringBuilder.removeSpan(obj2);
                    Spanned spanned2 = (Spanned) charSequenceSubSequence;
                    spannableStringBuilder.setSpan(obj2, spanned2.getSpanStart(obj2) + length2, spanned2.getSpanEnd(obj2) + length2, spanned2.getSpanFlags(obj2));
                }
            }
            if (iBreakText >= charSequence.length()) {
                break;
            }
            if (i2 < maxLines - 1) {
                this.d.append('\n');
            }
            i2++;
            i3 = iBreakText;
            i = 0;
        }
        setText(this.d);
        this.g = false;
    }

    private final void setTextBySelf(CharSequence charSequence) {
        this.b = true;
        setText(charSequence);
        this.b = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowBreakWordTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new float[]{0.0f};
        this.d = new SpannableStringBuilder();
        this.e = "";
        if (this.a == null) {
            this.a = "";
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowBreakWordTextView", "com_bytedance_android_ec_window_base_widget_WindowBreakWordTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f != getMeasuredWidth()) {
            this.f = getMeasuredWidth();
            LJIJJ();
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (this.b) {
            this.b = false;
        } else {
            if (charSequence == null) {
                return;
            }
            this.e = charSequence;
            LJIJJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowBreakWordTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new float[]{0.0f};
        this.d = new SpannableStringBuilder();
        this.e = "";
        if (this.a == null) {
            this.a = "";
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }
}
