package X;

import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045560dCp {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(ICommentItem iCommentItem) {
        if (iCommentItem != null && iCommentItem.getViewType() == 13) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(ICommentItem iCommentItem) {
        if (iCommentItem != null && iCommentItem.getViewType() == 508) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(ICommentItem iCommentItem) {
        if (iCommentItem != null) {
            if (iCommentItem.getViewType() == 13 || iCommentItem.getViewType() == 505 || iCommentItem.getViewType() == 501) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL(TextView textView, CommentColorMode commentColorMode) {
        boolean z;
        CommentColorMode commentColorMode2;
        int iLIZ;
        int iLIZ2;
        if (textView == null) {
            return;
        }
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(textView);
        c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LIZLLL);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = C214000lL.LIZ;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        } else {
            if (commentColorMode == null) {
                commentColorMode2 = CommentColorMode.MODE_LIGHT;
            } else {
                commentColorMode2 = commentColorMode;
            }
            iLIZ = CommentColorUtil.LIZ(context, R.color.__res_0x7f060136, commentColorMode2);
        }
        c1317904z0LIZ.LIZJ.setColor(iLIZ);
        c1317904z0LIZ.LIZJ();
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (i == 1) {
            if (commentColorMode != null && C846410X2e.LIZIZ(commentColorMode)) {
                iLIZ2 = C847820X7p.LIZJ(R.color.__res_0x7f060180, context2);
            } else {
                iLIZ2 = C847820X7p.LIZ(R.color.__res_0x7f060156, context2);
            }
        } else {
            iLIZ2 = -1;
        }
        textView.setTextColor(iLIZ2);
    }
}
