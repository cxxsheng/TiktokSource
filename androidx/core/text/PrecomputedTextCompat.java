package androidx.core.text;

import X.C0HKO;
import X.C1CNM;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.core.os.TraceCompat;
import androidx.core.text.PrecomputedTextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: classes43.dex */
public class PrecomputedTextCompat implements Spannable {
    public static final Object d = new Object();
    public static Executor e = null;
    public final Spannable a;
    public final Params b;
    public final PrecomputedText c;

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a.toString();
    }

    public static final class Params {
        public final TextPaint LIZ;
        public final TextDirectionHeuristic LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final PrecomputedText.Params LJ;

        public static class Builder {
            public final TextPaint LIZ;
            public int LIZJ = 1;
            public int LIZLLL = 1;
            public TextDirectionHeuristic LIZIZ = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public Params build() {
                return new Params(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
            }

            public Builder setBreakStrategy(int i) {
                this.LIZJ = i;
                return this;
            }

            public Builder setHyphenationFrequency(int i) {
                this.LIZLLL = i;
                return this;
            }

            public Builder(TextPaint textPaint) {
                this.LIZ = textPaint;
            }
        }

        public final int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return C0HKO.LIZIZ(Float.valueOf(this.LIZ.getTextSize()), Float.valueOf(this.LIZ.getTextScaleX()), Float.valueOf(this.LIZ.getTextSkewX()), Float.valueOf(this.LIZ.getLetterSpacing()), Integer.valueOf(this.LIZ.getFlags()), this.LIZ.getTextLocales(), this.LIZ.getTypeface(), Boolean.valueOf(this.LIZ.isElegantTextHeight()), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL));
            }
            return C0HKO.LIZIZ(Float.valueOf(this.LIZ.getTextSize()), Float.valueOf(this.LIZ.getTextScaleX()), Float.valueOf(this.LIZ.getTextSkewX()), Float.valueOf(this.LIZ.getLetterSpacing()), Integer.valueOf(this.LIZ.getFlags()), this.LIZ.getTextLocale(), this.LIZ.getTypeface(), Boolean.valueOf(this.LIZ.isElegantTextHeight()), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL));
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("textSize=");
            sb2.append(this.LIZ.getTextSize());
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", textScaleX=");
            sb3.append(this.LIZ.getTextScaleX());
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", textSkewX=");
            sb4.append(this.LIZ.getTextSkewX());
            sb.append(StringBuilderCache.release(sb4));
            int i = Build.VERSION.SDK_INT;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", letterSpacing=");
            sb5.append(this.LIZ.getLetterSpacing());
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", elegantTextHeight=");
            sb6.append(this.LIZ.isElegantTextHeight());
            sb.append(StringBuilderCache.release(sb6));
            if (i >= 24) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(", textLocale=");
                sb7.append(this.LIZ.getTextLocales());
                sb.append(StringBuilderCache.release(sb7));
            } else {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(", textLocale=");
                sb8.append(this.LIZ.getTextLocale());
                sb.append(StringBuilderCache.release(sb8));
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(", typeface=");
            sb9.append(this.LIZ.getTypeface());
            sb.append(StringBuilderCache.release(sb9));
            if (i >= 26) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(", variationSettings=");
                sb10.append(this.LIZ.getFontVariationSettings());
                sb.append(StringBuilderCache.release(sb10));
            }
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(", textDir=");
            sb11.append(this.LIZIZ);
            sb.append(StringBuilderCache.release(sb11));
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(", breakStrategy=");
            sb12.append(this.LIZJ);
            sb.append(StringBuilderCache.release(sb12));
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(", hyphenationFrequency=");
            sb13.append(this.LIZLLL);
            sb.append(StringBuilderCache.release(sb13));
            sb.append("}");
            return sb.toString();
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            if (LIZ(params) && this.LIZIZ == params.LIZIZ) {
                return true;
            }
            return false;
        }

        public Params(PrecomputedText.Params params) {
            this.LIZ = params.getTextPaint();
            this.LIZIZ = params.getTextDirection();
            this.LIZJ = params.getBreakStrategy();
            this.LIZLLL = params.getHyphenationFrequency();
            this.LJ = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        public final boolean LIZ(Params params) {
            int i = Build.VERSION.SDK_INT;
            if (this.LIZJ != params.LIZJ || this.LIZLLL != params.LIZLLL || this.LIZ.getTextSize() != params.LIZ.getTextSize() || this.LIZ.getTextScaleX() != params.LIZ.getTextScaleX() || this.LIZ.getTextSkewX() != params.LIZ.getTextSkewX() || this.LIZ.getLetterSpacing() != params.LIZ.getLetterSpacing() || !TextUtils.equals(this.LIZ.getFontFeatureSettings(), params.LIZ.getFontFeatureSettings()) || this.LIZ.getFlags() != params.LIZ.getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.LIZ.getTextLocales().equals(params.LIZ.getTextLocales())) {
                    return false;
                }
            } else if (!this.LIZ.getTextLocale().equals(params.LIZ.getTextLocale())) {
                return false;
            }
            if (this.LIZ.getTypeface() == null) {
                if (params.LIZ.getTypeface() != null) {
                    return false;
                }
                return true;
            }
            if (!this.LIZ.getTypeface().equals(params.LIZ.getTypeface())) {
                return false;
            }
            return true;
        }

        public Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.LJ = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.LJ = null;
            }
            this.LIZ = textPaint;
            this.LIZIZ = textDirectionHeuristic;
            this.LIZJ = i;
            this.LIZLLL = i2;
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.a.charAt(i);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.a.getSpanStart(obj);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.c.removeSpan(obj);
                return;
            } else {
                this.a.removeSpan(obj);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.a.subSequence(i, i2);
    }

    public PrecomputedTextCompat(CharSequence charSequence, Params params) {
        this.a = new SpannableString(charSequence);
        this.b = params;
        this.c = null;
    }

    public PrecomputedTextCompat(PrecomputedText precomputedText, Params params) {
        C1CNM.LIZ(precomputedText);
        this.a = precomputedText;
        this.b = params;
        this.c = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    public static PrecomputedTextCompat create(CharSequence charSequence, Params params) {
        PrecomputedText.Params params2;
        charSequence.getClass();
        params.getClass();
        try {
            TraceCompat.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params2 = params.LJ) != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, params2), params);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                if (iIndexOf < 0) {
                    i = length;
                } else {
                    i = iIndexOf + 1;
                }
                arrayList.add(Integer.valueOf(i));
            }
            arrayList.size();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((Integer) arrayList.get(i2)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), params.LIZ, UserPublishActiveness.INVALID_VALUE).setBreakStrategy(params.LIZJ).setHyphenationFrequency(params.LIZLLL).setTextDirection(params.LIZIZ).build();
            return new PrecomputedTextCompat(charSequence, params);
        } finally {
            TraceCompat.endSection();
        }
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.a.nextSpanTransition(i, i2, cls);
    }

    public static Future<PrecomputedTextCompat> getTextFuture(final CharSequence charSequence, final Params params, Executor executor) {
        FutureTask<PrecomputedTextCompat> futureTask = new FutureTask<PrecomputedTextCompat>(charSequence, params) { // from class: X.19do
            public CallbackRunnable _d_p;

            {
                super(new Callable<PrecomputedTextCompat>(charSequence, params) { // from class: X.19dn
                    public final PrecomputedTextCompat.Params a;
                    public final CharSequence b;

                    @Override // java.util.concurrent.Callable
                    public final PrecomputedTextCompat call() {
                        return PrecomputedTextCompat.create(this.b, this.a);
                    }

                    {
                        this.a = params;
                        this.b = charSequence;
                    }
                });
            }
        };
        if (executor == null) {
            synchronized (d) {
                if (e == null) {
                    e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
                }
                executor = e;
            }
        }
        executor.execute(futureTask);
        return futureTask;
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return (T[]) this.c.getSpans(i, i2, cls);
        }
        return (T[]) this.a.getSpans(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.c.setSpan(obj, i, i2, i3);
                return;
            } else {
                this.a.setSpan(obj, i, i2, i3);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }
}
