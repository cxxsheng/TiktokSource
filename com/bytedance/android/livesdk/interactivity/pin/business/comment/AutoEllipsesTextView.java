package com.bytedance.android.livesdk.interactivity.pin.business.comment;

import X.C0XDO;
import X.C0XNL;
import android.content.Context;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class AutoEllipsesTextView extends AppCompatTextView {
    public CharSequence a;
    public boolean b;
    public final String c;
    public final String d;
    public final C0XDO e;

    public final void LJIJJLI() {
        if (getLayout() == null) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.e);
            TimonTransmit.android_view_View_post(this, this.e);
        } else {
            LJIJJ();
        }
    }

    public final void LJIJJ() {
        Object next;
        int iMeasureText;
        int iMeasureText2;
        if (this.a == null || getMaxLines() <= 0 || getLayout() == null || getLayout().getWidth() <= 0 || getLayout().getLineCount() <= getMaxLines() || !(this.a instanceof SpannableString)) {
            return;
        }
        int width = getLayout().getWidth();
        CharSequence charSequence = this.a;
        Intrinsics.checkNotNull(charSequence, "null cannot be cast to non-null type android.text.SpannableString");
        SpannableString spannableString = (SpannableString) charSequence;
        Iterator it = ArrayIteratorKt.iterator(spannableString.getSpans(spannableString.length() - 1, spannableString.length(), Object.class));
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof ClickableSpan) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next == null) {
            int lineStart = getLayout().getLineStart(getMaxLines() - 1);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(spannableString.subSequence(lineStart, spannableString.length()), getPaint(), width, TextUtils.TruncateAt.END);
            int length = this.d.length();
            int length2 = lineStart + charSequenceEllipsize.length();
            Intrinsics.checkNotNull(charSequenceEllipsize);
            if (StringsKt__StringsKt.endsWith$default(charSequenceEllipsize, (CharSequence) this.d, false, 2, (Object) null)) {
                length2 -= length;
            }
            setText(new SpannableStringBuilder(spannableString.subSequence(0, length2)).append((CharSequence) this.d));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a);
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), getPaint(), width).setIncludePad(getIncludeFontPadding()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        if (staticLayoutBuild.getLineCount() > getMaxLines()) {
            int lineStart2 = staticLayoutBuild.getLineStart(getMaxLines() - 1);
            int spanStart = spannableString.getSpanStart(next);
            int spanEnd = spannableString.getSpanEnd(next);
            int spanFlags = spannableString.getSpanFlags(next);
            CharSequence charSequenceSubSequence = spannableString.subSequence(spanStart, spanEnd);
            Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "subSequence(...)");
            int i = spanEnd - spanStart;
            if (charSequenceSubSequence instanceof Spannable) {
                ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) ((Spannable) charSequenceSubSequence).getSpans(0, charSequenceSubSequence.length(), ReplacementSpan.class);
                Intrinsics.checkNotNull(replacementSpanArr);
                int length3 = replacementSpanArr.length;
                int i2 = 0;
                iMeasureText = 0;
                while (i2 < length3) {
                    ReplacementSpan replacementSpan = replacementSpanArr[i2];
                    Spannable spannable = (Spannable) charSequenceSubSequence;
                    int spanStart2 = spannable.getSpanStart(replacementSpan) - spanStart;
                    int spanEnd2 = spannable.getSpanEnd(replacementSpan) - spanStart;
                    if (spanStart2 < 0) {
                        spanStart2 = spanStart;
                    }
                    if (spanEnd2 > i) {
                        spanEnd2 = i;
                    }
                    CharSequence charSequence2 = charSequenceSubSequence;
                    iMeasureText += replacementSpan.getSize(getPaint(), charSequence2, spanStart2, spanEnd2, getPaint().getFontMetricsInt());
                    i2++;
                    charSequenceSubSequence = charSequence2;
                }
            } else {
                iMeasureText = (int) getPaint().measureText(charSequenceSubSequence.toString());
            }
            if (this.b) {
                iMeasureText2 = (int) (getPaint().measureText(this.c) + 0.5f);
            } else {
                iMeasureText2 = 0;
            }
            CharSequence charSequenceEllipsize2 = TextUtils.ellipsize(spannableString.subSequence(lineStart2, spanStart + 1), getPaint(), (width - iMeasureText) - iMeasureText2, TextUtils.TruncateAt.END);
            int length4 = this.d.length();
            int length5 = lineStart2 + charSequenceEllipsize2.length();
            Intrinsics.checkNotNull(charSequenceEllipsize2);
            if (StringsKt__StringsKt.endsWith$default(charSequenceEllipsize2, (CharSequence) this.d, false, 2, (Object) null)) {
                length5 -= length4;
            }
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(spannableString.subSequence(0, length5)).append((CharSequence) this.d);
            Object[] spans = spannableString.getSpans(0, length5, Object.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (Object obj : spans) {
                int spanStart3 = spannableString.getSpanStart(obj);
                int spanEnd3 = spannableString.getSpanEnd(obj);
                int i3 = length5 - 1;
                if (spanStart3 <= i3 && i3 < spanEnd3) {
                    int spanFlags2 = spannableString.getSpanFlags(obj);
                    spannableStringBuilderAppend.removeSpan(obj);
                    if (obj instanceof ReplacementSpan) {
                        spannableStringBuilderAppend.setSpan(obj, spanStart3, length5, spanFlags2);
                    } else {
                        spannableStringBuilderAppend.setSpan(obj, spanStart3, length5 + length4, spanFlags2);
                    }
                }
            }
            if (this.b) {
                spannableStringBuilderAppend.append((CharSequence) this.c);
            }
            int length6 = spannableStringBuilderAppend.length();
            spannableStringBuilderAppend.append(charSequenceSubSequence);
            spannableStringBuilderAppend.setSpan(next, length6, charSequenceSubSequence.length() + length6, spanFlags);
            setText(spannableStringBuilderAppend);
        }
    }

    public final void setContentText(CharSequence charSequence) {
        this.a = charSequence;
        setText(charSequence);
        if (!TextUtils.isEmpty(this.a)) {
            LJIJJLI();
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        int maxLines = getMaxLines();
        super.setMaxLines(i);
        if (maxLines != i) {
            setText(this.a);
            LJIJJLI();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.AutoEllipsesTextView", "com_bytedance_android_livesdk_interactivity_pin_business_comment_AutoEllipsesTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoEllipsesTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        float textSize = getTextSize();
        super.setTextSize(i, f);
        if (textSize != getTextSize()) {
            setText(this.a);
            LJIJJLI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XDO] */
    public AutoEllipsesTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = " ";
        this.d = "…";
        this.e = new Runnable() { // from class: X.0XDO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJJ();
            }
        };
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 && i > 0) {
            if (getVisibility() == 0 && i3 != 0 && i4 != 0 && !Intrinsics.areEqual(this.a, getText())) {
                setText(this.a);
            }
            LJIJJLI();
        }
    }
}
