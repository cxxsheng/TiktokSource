package X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1CSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234781CSb {
    public final AppCompatTextView LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Context LIZLLL;
    public final int LJ;
    public Layout LJFF;
    public CharSequence LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public boolean LJIIIZ;
    public final C2234791CSc LJIIJ;

    public final SpannableString LIZ() {
        int lineEnd;
        float lineRight;
        float fMeasureText = this.LIZ.getPaint().measureText(this.LJII);
        Layout layout = this.LJFF;
        int iLIZLLL = 1;
        if (layout != null) {
            lineEnd = layout.getLineEnd(this.LIZJ - 1);
        } else {
            lineEnd = 1;
        }
        Layout layout2 = this.LJFF;
        if (layout2 != null) {
            lineRight = (layout2.getLineRight(this.LIZJ - 1) + fMeasureText) - this.LIZIZ;
        } else {
            lineRight = -1.0f;
        }
        if (lineRight > 0.0f) {
            while (true) {
                int i = lineEnd - iLIZLLL;
                if (i < 0) {
                    break;
                }
                if (Layout.getDesiredWidth(this.LJI.subSequence(i, lineEnd), this.LIZ.getPaint()) >= lineRight) {
                    int iLIZLLL2 = LIZLLL(this.LJFF, lineEnd, iLIZLLL, this.LJI.toString());
                    iLIZLLL += iLIZLLL2;
                    if (iLIZLLL2 > 0) {
                        int i2 = iLIZLLL + 1;
                        iLIZLLL = i2 + LIZLLL(this.LJFF, lineEnd, i2, this.LJI.toString());
                    }
                } else {
                    iLIZLLL++;
                }
            }
        } else if (lineEnd > this.LJI.length() || this.LJI.charAt(lineEnd - 1) != '\n') {
            iLIZLLL = 0;
        }
        CharSequence charSequenceSubSequence = this.LJI.subSequence(0, lineEnd - iLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) charSequenceSubSequence);
        sb.append(this.LJII);
        return LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZJ(CharSequence text) {
        CharSequence charSequenceLIZ;
        Intrinsics.checkNotNullParameter(text, "text");
        this.LJI = text;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), this.LIZ.getPaint(), this.LIZIZ).build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        this.LJFF = staticLayoutBuild;
        if (staticLayoutBuild != null) {
            AppCompatTextView appCompatTextView = this.LIZ;
            if (staticLayoutBuild.getLineCount() > this.LIZJ) {
                charSequenceLIZ = LIZ();
            } else {
                charSequenceLIZ = this.LJI;
            }
            appCompatTextView.setText(charSequenceLIZ);
        }
    }

    public final SpannableString LIZIZ(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(charSequence);
        CharSequence charSequence2 = this.LJI;
        if (charSequence2 instanceof Spanned) {
            Intrinsics.checkNotNull(charSequence2, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) charSequence2;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = ((String) charSequence).length();
            Iterator it = ArrayIteratorKt.iterator(spans);
            while (it.hasNext()) {
                Object next = it.next();
                int spanStart = spanned.getSpanStart(next);
                int spanEnd = spanned.getSpanEnd(next);
                int iCoerceIn = RangesKt___RangesKt.coerceIn(spanStart, 0, length);
                int iCoerceIn2 = RangesKt___RangesKt.coerceIn(spanEnd, 0, length);
                if (iCoerceIn < iCoerceIn2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, next, iCoerceIn, iCoerceIn2, spanned.getSpanFlags(next));
                }
            }
        }
        int length2 = ((String) charSequence).length();
        int i = length2 - 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, this.LJIIJ, i, length2, 34);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C829940WaL.LIZ(this.LIZLLL, this.LJ)), i, length2, 34);
        return spannableString;
    }

    public static int LIZLLL(Layout layout, int i, int i2, String str) {
        CharSequence text;
        SpannableString spannableString = null;
        if (layout != null) {
            text = layout.getText();
        } else {
            text = null;
        }
        if (text instanceof SpannableString) {
            spannableString = (SpannableString) text;
        }
        if (spannableString != null) {
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spannableString.getSpans(0, i, EmojiSpan.class);
            if (emojiSpanArr == null) {
                return 0;
            }
            int i3 = i - i2;
            for (EmojiSpan emojiSpan : emojiSpanArr) {
                int spanStart = spannableString.getSpanStart(emojiSpan);
                int spanEnd = spannableString.getSpanEnd(emojiSpan);
                if (spanStart <= i3 && i3 < spanEnd) {
                    return i3 - spanStart;
                }
            }
        }
        if (i > i2 && C1345890l1E.LIZIZ((i - i2) - 1, str) == 2) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CSc] */
    public C2234781CSb(AppCompatTextView tvTextView, int i, int i2, Context context, int i3) {
        Intrinsics.checkNotNullParameter(tvTextView, "tvTextView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = tvTextView;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = context;
        this.LJ = i3;
        this.LJI = "";
        this.LJII = "...展开 ";
        this.LJIIIIZZ = "收起 ";
        this.LJIIIZ = true;
        this.LJIIJ = new ClickableSpan() { // from class: X.1CSc
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.bgColor = 0;
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                SpannableString spannableStringLIZ;
                Intrinsics.checkNotNullParameter(widget, "widget");
                C2234781CSb c2234781CSb = this.a;
                AppCompatTextView appCompatTextView = c2234781CSb.LIZ;
                if (c2234781CSb.LJIIIZ) {
                    c2234781CSb.LJIIIZ = false;
                    float fMeasureText = appCompatTextView.getPaint().measureText(c2234781CSb.LJIIIIZZ);
                    Layout layout = c2234781CSb.LJFF;
                    if (layout != null && MathKt__MathJVMKt.roundToInt(layout.getLineRight(layout.getLineCount() - 1) + fMeasureText) < c2234781CSb.LIZIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) c2234781CSb.LJI);
                        sb.append(c2234781CSb.LJIIIIZZ);
                        spannableStringLIZ = c2234781CSb.LIZIZ(StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) c2234781CSb.LJI);
                        sb2.append('\n');
                        sb2.append(c2234781CSb.LJIIIIZZ);
                        spannableStringLIZ = c2234781CSb.LIZIZ(StringBuilderCache.release(sb2));
                    }
                } else {
                    c2234781CSb.LJIIIZ = true;
                    spannableStringLIZ = c2234781CSb.LIZ();
                }
                appCompatTextView.setText(spannableStringLIZ);
            }
        };
        tvTextView.setMovementMethod(LinkMovementMethod.getInstance());
        tvTextView.setBreakStrategy(0);
        tvTextView.setHighlightColor(0);
    }
}
