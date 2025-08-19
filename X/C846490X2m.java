package X;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentCheckEmojiOptExp;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846490X2m {
    public static final float LIZ = C085A.LIZIZ(16);
    public static final float LIZIZ = C085A.LIZIZ(12);
    public static final Map<String, C846440X2h> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("[抽奖]", new C846440X2h("[抽奖]", Integer.valueOf(R.drawable.__res_0x7f08083b), Integer.valueOf(R.drawable.__res_0x7f08083a))), TuplesKt.to("[中奖]", new C846440X2h("[中奖]", Integer.valueOf(R.drawable.__res_0x7f080839), Integer.valueOf(R.drawable.__res_0x7f080838))), TuplesKt.to("[群聊]", new C846440X2h("[群聊]", Integer.valueOf(R.drawable.__res_0x7f080831), Integer.valueOf(R.drawable.__res_0x7f08082e))));

    public static CharSequence LIZJ(CharSequence charSequence, Context context, int i) {
        CommentColorMode colorMode = CommentColorMode.MODE_LIGHT;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        CharSequence charSequenceLJFF = EmojiViewHelper.LJFF(charSequence, i, new C846450X2i(context, Integer.valueOf(i), colorMode, null));
        Intrinsics.checkNotNullExpressionValue(charSequenceLJFF, "checkEmoji2(...)");
        return charSequenceLJFF;
    }

    @JvmStatic
    public static final void LIZ(TextView textView, CommentColorMode colorMode, int i) {
        Context context;
        Integer numValueOf;
        Context context2;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        if (CommentCheckEmojiOptExp.LIZIZ) {
            if (textView != null) {
                context2 = textView.getContext();
                numValueOf2 = Integer.valueOf(textView.getLineHeight());
            } else {
                context2 = null;
                numValueOf2 = null;
            }
            EmojiViewHelper.LJI(textView, new C846450X2i(context2, numValueOf2, colorMode, null), UGCMonitor.EVENT_COMMENT, UGCMonitor.EVENT_COMMENT, i, -1);
            return;
        }
        if (textView != null) {
            context = textView.getContext();
            numValueOf = Integer.valueOf(textView.getLineHeight());
        } else {
            context = null;
            numValueOf = null;
        }
        EmojiViewHelper.LJ(textView, new C846450X2i(context, numValueOf, colorMode, null), i);
    }

    @JvmStatic
    public static final void LIZIZ(TextView textView, CommentColorMode colorMode, List<String> list) {
        Context context;
        Context context2;
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Integer numValueOf = null;
        if (CommentCheckEmojiOptExp.LIZIZ) {
            if (textView != null) {
                context2 = textView.getContext();
                numValueOf = Integer.valueOf(textView.getLineHeight());
            } else {
                context2 = null;
            }
            EmojiViewHelper.LJI(textView, new C846450X2i(context2, numValueOf, colorMode, list), UGCMonitor.EVENT_COMMENT, UGCMonitor.EVENT_COMMENT, 0, -1);
            return;
        }
        if (textView != null) {
            context = textView.getContext();
            numValueOf = Integer.valueOf(textView.getLineHeight());
        } else {
            context = null;
        }
        EmojiViewHelper.LJ(textView, new C846450X2i(context, numValueOf, colorMode, list), 0);
    }
}
