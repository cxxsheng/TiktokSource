package X;

import android.os.Build;
import android.text.StaticLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16GR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final StaticLayout LIZ(int i, TextView textView, CharSequence charSequence) {
        if (textView == null || charSequence == null || i <= 0) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        C1CNO c1cno = new C1CNO(textView);
        c1cno.LIZIZ = i;
        CharSequence text = EmojiViewHelper.LJFF(charSequence, c1cno.LIZJ, null);
        Intrinsics.checkNotNull(text);
        Intrinsics.checkNotNullParameter(text, "text");
        StaticLayout.Builder includePad = StaticLayout.Builder.obtain(text, 0, text.length(), c1cno.LIZ, c1cno.LIZIZ).setAlignment(c1cno.LJIIIIZZ).setTextDirection(c1cno.LJIIIZ).setLineSpacing(c1cno.LIZLLL, c1cno.LJ).setBreakStrategy(c1cno.LJFF).setIncludePad(c1cno.LJIIJ);
        Intrinsics.checkNotNullExpressionValue(includePad, "setIncludePad(...)");
        if (i2 >= 28) {
            includePad.setUseLineSpacingFromFallbacks(c1cno.LJIIJJI);
        }
        includePad.setBreakStrategy(c1cno.LJFF);
        includePad.setHyphenationFrequency(c1cno.LJIIL);
        if (i2 >= 26) {
            includePad.setJustificationMode(c1cno.LJIILIIL);
        }
        StaticLayout staticLayoutBuild = includePad.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(android.widget.TextView r10, android.text.Layout r11, java.lang.String r12, int r13, float r14, int r15, java.lang.String r16) {
        /*
            r0 = 0
            if (r10 == 0) goto Ldc
            if (r11 == 0) goto Ldc
            if (r12 == 0) goto Ldc
            r9 = 1
            int r15 = r15 - r9
            int r4 = r11.getLineEnd(r15)
            r3 = 0
            if (r4 <= 0) goto Lbf
            float r2 = r11.getLineRight(r15)
            float r2 = r2 + r14
            float r0 = (float) r13
            float r2 = r2 - r0
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lae
            r9 = 1
        L1d:
            int r8 = r4 - r9
            if (r8 < 0) goto L5b
            java.lang.CharSequence r1 = r12.subSequence(r8, r4)
            android.text.TextPaint r0 = r10.getPaint()
            float r0 = android.text.Layout.getDesiredWidth(r1, r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto Laa
            java.lang.CharSequence r7 = r11.getText()
            boolean r0 = r7 instanceof android.text.SpannableString
            if (r0 == 0) goto La8
            android.text.SpannableString r7 = (android.text.SpannableString) r7
            if (r7 == 0) goto La8
            java.lang.Class<com.ss.android.ugc.aweme.emoji.view.EmojiSpan> r0 = com.ss.android.ugc.aweme.emoji.view.EmojiSpan.class
            java.lang.Object[] r6 = r7.getSpans(r3, r4, r0)
            com.ss.android.ugc.aweme.emoji.view.EmojiSpan[] r6 = (com.ss.android.ugc.aweme.emoji.view.EmojiSpan[]) r6
            if (r6 == 0) goto La8
            int r5 = r6.length
            r2 = 0
        L49:
            if (r2 >= r5) goto La8
            r0 = r6[r2]
            int r1 = r7.getSpanStart(r0)
            int r0 = r7.getSpanEnd(r0)
            if (r1 > r8) goto La5
            if (r8 >= r0) goto La5
            int r8 = r8 - r1
        L5a:
            int r9 = r9 + r8
        L5b:
            java.lang.CharSequence r1 = r11.getText()
            int r4 = r4 - r9
            int r0 = java.lang.Math.max(r3, r4)
            java.lang.CharSequence r1 = r1.subSequence(r3, r0)
            boolean r0 = r1 instanceof android.text.Spannable
            if (r0 == 0) goto Lca
            if (r1 == 0) goto Lca
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>(r1)
            int r1 = r4.length()
            java.lang.Class<X.0z4h> r0 = X.C1886200z4h.class
            java.lang.Object[] r2 = r4.getSpans(r3, r1, r0)
            if (r2 == 0) goto Lc1
            Y.AComparatorS804S0100000_23 r1 = new Y.AComparatorS804S0100000_23
            r0 = 4
            r1.<init>(r4, r0)
            java.util.List r0 = kotlin.collections.ArraysKt.sortedWith(r2, r1)
            if (r0 == 0) goto Lc1
            java.util.Iterator r2 = r0.iterator()
        L8f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r2.next()
            int r1 = r4.getSpanStart(r0)
            int r0 = r4.getSpanEnd(r0)
            r4.delete(r1, r0)
            goto L8f
        La5:
            int r2 = r2 + 1
            goto L49
        La8:
            r8 = 0
            goto L5a
        Laa:
            int r9 = r9 + 1
            goto L1d
        Lae:
            int r0 = r12.length()
            if (r4 > r0) goto Lbf
            int r0 = r4 + (-1)
            char r1 = r12.charAt(r0)
            r0 = 10
            if (r1 != r0) goto Lbf
            goto L5b
        Lbf:
            r9 = 0
            goto L5b
        Lc1:
            java.lang.String r1 = r4.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Lca:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        Ldc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16GR.LIZIZ(android.widget.TextView, android.text.Layout, java.lang.String, int, float, int, java.lang.String):java.lang.String");
    }
}
