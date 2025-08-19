package X;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.social.at.CommonTextExtraFilter;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CNW, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CNW {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Layout layout, int i, int i2, String str) {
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
    public static final StaticLayout LIZ(Comment comment, CommentTextView commentTextView, String str, int i) {
        comment.getCommentType();
        List<TextExtraStruct> textExtra = comment.getTextExtra();
        if (str != null && i > 0) {
            int i2 = Build.VERSION.SDK_INT;
            C1CNQ c1cnq = new C1CNQ(commentTextView);
            c1cnq.LIZIZ = i;
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = commentTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CharSequence charSequenceLJJJJL = commentServiceLLLL.LJJJJL(context, str, c1cnq.LIZJ);
            float fApplyDimension = TypedValue.applyDimension(1, LargeFontModeService.LIZ().getSpecialDipSize(15.0f), commentTextView.getContext().getResources().getDisplayMetrics());
            CommentTextView.Companion companion = CommentTextView.Companion;
            CommentDependService.Companion.getClass();
            CharSequence textExtraList4Optimize = companion.setTextExtraList4Optimize(charSequenceLJJJJL, textExtra, new CommonTextExtraFilter(CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).isChallengeToHashTag()), 0, fApplyDimension, false, true, commentTextView);
            if (textExtraList4Optimize == null) {
                textExtraList4Optimize = "";
            }
            StaticLayout.Builder includePad = StaticLayout.Builder.obtain(textExtraList4Optimize, 0, textExtraList4Optimize.length(), c1cnq.LIZ, c1cnq.LIZIZ).setAlignment(c1cnq.LJIIIIZZ).setTextDirection(c1cnq.LJIIIZ).setLineSpacing(c1cnq.LIZLLL, c1cnq.LJ).setBreakStrategy(c1cnq.LJFF).setIncludePad(c1cnq.LJIIJ);
            Intrinsics.checkNotNullExpressionValue(includePad, "setIncludePad(...)");
            if (i2 >= 28) {
                includePad.setUseLineSpacingFromFallbacks(c1cnq.LJIIJJI);
            }
            includePad.setBreakStrategy(c1cnq.LJFF);
            includePad.setHyphenationFrequency(c1cnq.LJIIL);
            if (i2 >= 26) {
                includePad.setJustificationMode(c1cnq.LJIILIIL);
            }
            StaticLayout staticLayoutBuild = includePad.build();
            Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            return staticLayoutBuild;
        }
        return null;
    }
}
