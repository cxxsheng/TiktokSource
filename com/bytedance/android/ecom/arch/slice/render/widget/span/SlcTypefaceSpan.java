package com.bytedance.android.ecom.arch.slice.render.widget.span;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcTypefaceSpan extends TypefaceSpan {
    public Typeface a;
    public final int b;
    public final int c;
    public final String d;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Integer.valueOf(this.c), this.d);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        LIZ(textPaint);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        LIZ(textPaint);
    }

    public final void LIZ(TextPaint textPaint) {
        try {
            if (this.a == null) {
                this.a = SlcTextUtilKt.LIZLLL(textPaint.getTypeface(), this.c, this.b, this.d);
            }
            textPaint.setTypeface(this.a);
            SlcTextUtilKt.LIZ(textPaint, false, this.b);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.spa.SlcTypefaceSpan", "updateTypeface", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!Intrinsics.areEqual(SlcTypefaceSpan.class, obj.getClass()))) {
            return false;
        }
        SlcTypefaceSpan slcTypefaceSpan = (SlcTypefaceSpan) obj;
        if (this.b == slcTypefaceSpan.b && this.c == slcTypefaceSpan.c && Intrinsics.areEqual(this.d, slcTypefaceSpan.d)) {
            return true;
        }
        return false;
    }

    public SlcTypefaceSpan(int i, int i2, String str) {
        super((String) null);
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
