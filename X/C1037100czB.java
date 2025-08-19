package X;

import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentLabel;
import java.util.List;

/* renamed from: X.0czB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037100czB {
    public static final /* synthetic */ int LIZ = 0;

    public static CommentLabel LIZ(Comment comment) {
        List<CommentLabel> labelList;
        if (comment != null && comment.getLabelList() != null) {
            List<CommentLabel> labelList2 = comment.getLabelList();
            if ((labelList2 != null && labelList2.isEmpty()) || (labelList = comment.getLabelList()) == null) {
                return null;
            }
            return labelList.get(0);
        }
        return null;
    }

    public static String LIZIZ(Comment comment) {
        List<CommentLabel> labelList;
        CommentLabel commentLabel;
        if (comment != null && comment.getLabelList() != null) {
            List<CommentLabel> labelList2 = comment.getLabelList();
            if ((labelList2 != null && labelList2.isEmpty()) || (labelList = comment.getLabelList()) == null || (commentLabel = labelList.get(0)) == null) {
                return null;
            }
            return commentLabel.getText();
        }
        return null;
    }

    public static boolean LIZLLL(Comment comment) {
        List<CommentLabel> labelList;
        List<CommentLabel> labelList2;
        CommentLabel commentLabel;
        if (comment == null || comment.getLabelList() == null || (((labelList = comment.getLabelList()) != null && labelList.isEmpty()) || (labelList2 = comment.getLabelList()) == null || (commentLabel = labelList2.get(0)) == null)) {
            return false;
        }
        return !TextUtils.isEmpty(commentLabel.getText());
    }

    public static void LJ(TextView textView, CommentColorMode commentColorMode) {
        if (textView == null || commentColorMode == null) {
            return;
        }
        if (C1041280d5v.LJFF(commentColorMode)) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(textView);
            c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LIZLLL);
            c1317904z0LIZ.LIZ(R.color.__res_0x7f060040);
            c1317904z0LIZ.LIZJ();
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060198));
            return;
        }
        if (C1041280d5v.LIZLLL(commentColorMode)) {
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(textView);
            c1317904z0LIZ2.LIZJ.setCornerRadius(Constants.LIZLLL);
            c1317904z0LIZ2.LIZ(R.color.__res_0x7f060091);
            c1317904z0LIZ2.LIZJ();
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f060097));
            return;
        }
        C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(textView);
        c1317904z0LIZ3.LIZJ.setCornerRadius(Constants.LIZLLL);
        c1317904z0LIZ3.LIZ(R.color.BGInputReverse);
        c1317904z0LIZ3.LIZJ();
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextReverse3));
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final java.lang.String r8, final java.lang.String r9, final java.lang.String r10, final com.ss.android.ugc.aweme.comment.model.Comment r11, android.widget.TextView r12, com.ss.android.ugc.aweme.comment.constants.CommentColorMode r13) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1037100czB.LIZJ(java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.comment.model.Comment, android.widget.TextView, com.ss.android.ugc.aweme.comment.constants.CommentColorMode):void");
    }
}
