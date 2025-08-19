package X;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16F9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16F9 {
    public final String LIZ;
    public final C16FQ LIZIZ;
    public final Map<String, Object> LIZJ;
    public final C1886200z4h LIZLLL;
    public final C1886200z4h LJ;
    public final C849220XCz LJFF;

    public final void LIZ(int i, SpannableStringBuilder stringBuilder) {
        Intrinsics.checkNotNullParameter(stringBuilder, "stringBuilder");
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.LIZLLL != null) {
                spannableStringBuilder.append((CharSequence) "\u0000");
                spannableStringBuilder.setSpan(this.LIZLLL, 0, 1, 33);
            }
            StringBuilder sb = StringBuilderCache.get();
            StringBuilder sb2 = StringBuilderCache.get();
            this.LIZIZ.getClass();
            sb2.append("");
            sb2.append(this.LIZ);
            sb.append(StringBuilderCache.release(sb2));
            sb.append((char) 0);
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            int length = spannableStringBuilder.length();
            StringBuilder sb3 = StringBuilderCache.get();
            this.LIZIZ.getClass();
            sb3.append("");
            sb3.append(this.LIZ);
            int length2 = (length - StringBuilderCache.release(sb3).length()) - 1;
            int i2 = length - 1;
            spannableStringBuilder.setSpan(this.LJFF, length2, i2, 33);
            spannableStringBuilder.setSpan(this.LJ, i2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(this, 0, spannableStringBuilder.length(), 33);
            stringBuilder.insert(i, (CharSequence) spannableStringBuilder);
            C1886200z4h c1886200z4h = this.LIZLLL;
            if (c1886200z4h != null) {
                c1886200z4h.g = stringBuilder;
            }
            C1886200z4h c1886200z4h2 = this.LIZLLL;
            if (c1886200z4h2 != null) {
                c1886200z4h2.LIZIZ(this.LIZIZ.LIZJ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ly.el.ba.inp.spa.poi50", "insspa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0XCz] */
    public C16F9(TextView textView, String content, C16FQ style, Map<String, ? extends Object> extraData) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.LIZ = content;
        this.LIZIZ = style;
        this.LIZJ = extraData;
        String str = style.LIZJ;
        if (str != null && str.length() != 0) {
            this.LIZLLL = new C1886200z4h(textView, Integer.valueOf(style.LIZLLL), Integer.valueOf(style.LJ), style.LJFF, style.LJI);
        }
        this.LJ = new C1886200z4h(textView, Integer.valueOf(style.LJII), 1, 0, 0);
        final int i = style.LIZ;
        final Integer numValueOf = Integer.valueOf(style.LIZIZ);
        this.LJFF = new MetricAffectingSpan(i, numValueOf) { // from class: X.0XCz
            public final int a;
            public final Integer b = null;
            public final Integer c;
            public Typeface d;

            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                if (textPaint != null) {
                    LIZ(textPaint);
                }
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                LIZ(textPaint);
            }

            public final void LIZ(TextPaint textPaint) {
                Typeface typefaceCreate;
                boolean z;
                if (this.d == null) {
                    if (this.b != null && Build.VERSION.SDK_INT >= 28) {
                        Typeface typeface = textPaint.getTypeface();
                        int iIntValue = this.b.intValue();
                        if (this.a == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        typefaceCreate = Typeface.create(typeface, iIntValue, z);
                    } else {
                        typefaceCreate = Typeface.create(textPaint.getTypeface(), this.a);
                    }
                    this.d = typefaceCreate;
                }
                textPaint.setTypeface(this.d);
                Integer num = this.c;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                }
            }

            {
                this.a = i;
                this.c = numValueOf;
            }
        };
    }
}
