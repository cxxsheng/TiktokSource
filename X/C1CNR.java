package X;

import android.os.Build;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.widget.SearchCommentTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CNR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CNR {
    public final TextPaint LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final Layout.Alignment LJIIIIZZ;
    public final TextDirectionHeuristic LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;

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
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(", lineMul=");
        sb5.append(this.LJ);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(", lineSpacingExtra=");
        sb6.append(this.LIZLLL);
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(", includeFontPadding=");
        sb7.append(this.LJIIJ);
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(", cmpTop=");
        sb8.append(this.LJI);
        sb.append(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(", cmpBtm=");
        sb9.append(this.LJII);
        sb.append(StringBuilderCache.release(sb9));
        int i = Build.VERSION.SDK_INT;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(", letterSpacing=");
        sb10.append(this.LIZ.getLetterSpacing());
        sb.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(", elegantTextHeight=");
        sb11.append(this.LIZ.isElegantTextHeight());
        sb.append(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(", fontFeatureSettings=");
        sb12.append(this.LIZ.getFontFeatureSettings());
        sb.append(StringBuilderCache.release(sb12));
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(", tpFlags=");
        sb13.append(this.LIZ.getFlags());
        sb.append(StringBuilderCache.release(sb13));
        if (i >= 24) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(", textLocale=");
            sb14.append(this.LIZ.getTextLocales());
            sb.append(StringBuilderCache.release(sb14));
        } else {
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append(", textLocale=");
            sb15.append(this.LIZ.getTextLocale());
            sb.append(StringBuilderCache.release(sb15));
        }
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append(", typeface=");
        sb16.append(this.LIZ.getTypeface());
        sb.append(StringBuilderCache.release(sb16));
        if (i >= 26) {
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append(", variationSettings=");
            sb17.append(this.LIZ.getFontVariationSettings());
            sb.append(StringBuilderCache.release(sb17));
        }
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append(", textDir=");
        sb18.append(this.LJIIIZ);
        sb.append(StringBuilderCache.release(sb18));
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append(", breakStrategy=");
        sb19.append(this.LJFF);
        sb.append(StringBuilderCache.release(sb19));
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append(", hyphenationFrequency=");
        sb20.append(this.LJIIL);
        sb.append(StringBuilderCache.release(sb20));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1CNR(SearchCommentTextView textView) {
        Layout.Alignment alignment;
        Intrinsics.checkNotNullParameter(textView, "textView");
        TextPaint textPaint = new TextPaint();
        this.LIZ = textPaint;
        this.LJ = 1.0f;
        this.LJIIIIZZ = Layout.Alignment.ALIGN_NORMAL;
        this.LJIIIZ = TextDirectionHeuristics.LTR;
        this.LJIIJ = true;
        textPaint.set(textView.getPaint());
        this.LIZIZ = textView.getWidth();
        this.LIZJ = textView.getLineHeight();
        this.LJI = textView.getCompoundPaddingTop();
        this.LJII = textView.getCompoundPaddingBottom();
        int textAlignment = textView.getTextAlignment();
        int gravity = textView.getGravity();
        textView.getLayoutDirection();
        if (textAlignment != 0) {
            if (textAlignment != 1) {
                if (textAlignment != 2) {
                    if (textAlignment != 3) {
                        if (textAlignment != 4) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                    } else {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            } else {
                int i = 8388615 & gravity;
                if (i != 1) {
                    if (i == 8388611 || i != 8388613) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
            }
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        this.LJIIIIZZ = alignment;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.LJIIIZ = textView.getTextDirectionHeuristic();
        }
        this.LIZLLL = textView.getLineSpacingExtra();
        this.LJ = textView.getLineSpacingMultiplier();
        this.LJIIJ = textView.getIncludeFontPadding();
        this.LJIIJJI = textView.getContext().getApplicationInfo().targetSdkVersion >= 28;
        this.LJFF = textView.getBreakStrategy();
        this.LJIIL = textView.getHyphenationFrequency();
        if (i2 >= 26) {
            this.LJIILIIL = textView.getJustificationMode();
        }
    }
}
