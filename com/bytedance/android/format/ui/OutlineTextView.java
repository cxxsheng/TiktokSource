package com.bytedance.android.format.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* loaded from: classes14.dex */
public final class OutlineTextView extends AppCompatTextView {
    public final Paint a;
    public final Paint b;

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
                CatcherTrace.reportThrowable(e, "c.b.a.for.ui.OutlineTextView", "com_bytedance_android_format_ui_OutlineTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        String string = getText().toString();
        Regex regex = new Regex("\\p{So}");
        ArrayList arrayList = new ArrayList();
        int i = 2;
        for (MatchResult matchResult : Regex.findAll$default(regex, string, 0, 2, null)) {
            arrayList.add(new Pair(Integer.valueOf(matchResult.getRange().getFirst()), Integer.valueOf(matchResult.getRange().getLast() + 1)));
        }
        TextPaint textPaint = new TextPaint(this.b);
        textPaint.setTextSize(getTextSize());
        textPaint.setColor(getCurrentTextColor());
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float lineHeight = getLineHeight();
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(string, 0, string.length(), textPaint, getWidth()).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        int lineCount = staticLayoutBuild.getLineCount();
        int i2 = -1;
        int i3 = 0;
        while (i3 < lineCount) {
            String strSubstring = string.substring(staticLayoutBuild.getLineStart(i3), staticLayoutBuild.getLineEnd(i3));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            float f = i;
            float width = (getWidth() - textPaint.measureText(strSubstring)) / f;
            float fLJIIIZ = (((i3 * lineHeight) + (lineHeight / f)) + ((fontMetrics.descent - fontMetrics.ascent) / f)) - UtilityKotlinExtentionsKt.LJIIIZ(3);
            int length = strSubstring.length();
            for (int i4 = 0; i4 < length; i4++) {
                i2++;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (i2 == ((Number) ((Pair) it.next()).getFirst()).intValue()) {
                            String strSubstring2 = strSubstring.substring(i4, i4 + 2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            String strSubstring3 = strSubstring.substring(0, i4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            canvas.drawText(strSubstring2, textPaint.measureText(strSubstring3) + width, fLJIIIZ, textPaint);
                            break;
                        }
                    } else {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (i2 == ((Number) ((Pair) it2.next()).getSecond()).intValue() - 1) {
                                    break;
                                }
                            } else {
                                String strSubstring4 = strSubstring.substring(i4, i4 + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                String strSubstring5 = strSubstring.substring(0, i4);
                                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                                float fMeasureText = textPaint.measureText(strSubstring5) + width;
                                canvas.drawText(strSubstring4, fMeasureText, fLJIIIZ, this.a);
                                canvas.drawText(strSubstring4, fMeasureText, fLJIIIZ, textPaint);
                                break;
                            }
                        }
                    }
                }
            }
            i3++;
            i = 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OutlineTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutlineTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.STROKE);
        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
        paint.setTypeface(duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface"));
        paint.setTextSize(getTextSize());
        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(4));
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextSize(getTextSize());
        paint2.setTypeface(duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface"));
    }
}
