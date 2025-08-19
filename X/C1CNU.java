package X;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.util.TypedValue;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.view.CommentTextView;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CNU, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CNU {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZLLL(Layout layout, int i, int i2, String str) {
        SpannableString spannableString;
        CharSequence text = layout.getText();
        if (text instanceof SpannableString) {
            spannableString = (SpannableString) text;
        } else {
            spannableString = null;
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

    @JvmStatic
    public static final StaticLayout LIZ(Comment comment, TextView textView, String str, int i, float f) {
        if (comment == null) {
            return null;
        }
        return LIZJ(comment.getCommentType(), textView, str, i, f, comment.getTextExtra());
    }

    @JvmStatic
    public static final StaticLayout LIZJ(int i, TextView textView, String str, int i2, float f, List<? extends TextExtraStruct> list) {
        if (textView != null && str != null && i2 > 0) {
            int i3 = Build.VERSION.SDK_INT;
            C1CNP c1cnp = new C1CNP(textView);
            c1cnp.LIZIZ = i2;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CharSequence charSequenceLIZJ = C846490X2m.LIZJ(str, context, c1cnp.LIZJ);
            float fApplyDimension = TypedValue.applyDimension(1, C1038500d1R.LIZIZ(f), textView.getContext().getResources().getDisplayMetrics());
            CommentTextView.Companion companion = CommentTextView.Companion;
            CommentDependService.Companion.getClass();
            CharSequence textExtraList4Optimize = companion.setTextExtraList4Optimize(charSequenceLIZJ, list, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()), 0, fApplyDimension, false, true, textView);
            if (textExtraList4Optimize == null) {
                textExtraList4Optimize = "";
            }
            StaticLayout.Builder includePad = StaticLayout.Builder.obtain(textExtraList4Optimize, 0, textExtraList4Optimize.length(), c1cnp.LIZ, c1cnp.LIZIZ).setAlignment(c1cnp.LJIIIIZZ).setTextDirection(c1cnp.LJIIIZ).setLineSpacing(c1cnp.LIZLLL, c1cnp.LJ).setBreakStrategy(c1cnp.LJFF).setIncludePad(c1cnp.LJIIJ);
            Intrinsics.checkNotNullExpressionValue(includePad, "setIncludePad(...)");
            if (i3 >= 28) {
                includePad.setUseLineSpacingFromFallbacks(c1cnp.LJIIJJI);
            }
            includePad.setBreakStrategy(c1cnp.LJFF);
            includePad.setHyphenationFrequency(c1cnp.LJIIL);
            if (i3 >= 26) {
                includePad.setJustificationMode(c1cnp.LJIILIIL);
            }
            StaticLayout staticLayoutBuild = includePad.build();
            Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            return staticLayoutBuild;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.comment.model.Comment r5, int r6, android.widget.TextView r7, java.lang.String r8, int r9, float r10, float r11) {
        /*
            android.text.StaticLayout r5 = LIZ(r5, r7, r8, r9, r11)
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            int r0 = r5.getLineCount()
            if (r0 <= r6) goto L50
            if (r7 == 0) goto L50
            if (r8 == 0) goto L50
            r4 = 1
            int r6 = r6 - r4
            int r3 = r5.getLineEnd(r6)
            r2 = 0
            if (r3 <= 0) goto L6e
            float r6 = r5.getLineRight(r6)
            float r6 = r6 + r10
            float r0 = (float) r9
            float r6 = r6 - r0
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L51
            int r0 = r8.length()
            if (r3 > r0) goto L6e
            int r0 = r3 + (-1)
            char r1 = r8.charAt(r0)
            r0 = 10
            if (r1 != r0) goto L6e
        L37:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            int r3 = r3 - r4
            int r0 = java.lang.Math.max(r2, r3)
            java.lang.CharSequence r0 = r8.subSequence(r2, r0)
            r1.append(r0)
            java.lang.String r0 = "..."
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L50:
            return r1
        L51:
            int r0 = r3 - r4
            if (r0 < 0) goto L37
            java.lang.CharSequence r1 = r8.subSequence(r0, r3)
            android.text.TextPaint r0 = r7.getPaint()
            float r0 = android.text.Layout.getDesiredWidth(r1, r0)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 < 0) goto L6b
            int r0 = LIZLLL(r5, r3, r4, r8)
            int r4 = r4 + r0
            goto L37
        L6b:
            int r4 = r4 + 1
            goto L51
        L6e:
            r4 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CNU.LIZIZ(com.ss.android.ugc.aweme.comment.model.Comment, int, android.widget.TextView, java.lang.String, int, float, float):java.lang.String");
    }
}
