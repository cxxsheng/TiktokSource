package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEvaluateData;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.MultiReplyComment;
import com.ss.android.ugc.aweme.comment.model.MultiReplyCommentResp;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import java.util.List;
import java.util.Map;

/* renamed from: X.0dJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1049770dJc extends InterfaceC2239708jI {
    void By0(Exception exc, Map<String, Comment> map);

    void JA0(Map<String, Comment> map);

    void LLJJLIIIJLLLLLLLZ(int i, String str);

    void Sg0(Comment comment);

    void XZ(Comment comment, Exception exc);

    void Zd1(CommentEvaluateData commentEvaluateData);

    void dG(CommentResponse commentResponse);

    void lf1(CommentResponse commentResponse, CommentPublishParameters commentPublishParameters);

    void o8(long j);

    void qu0(MultiReplyCommentResp multiReplyCommentResp, CommentPublishParameters commentPublishParameters);

    void tI0(List<MultiReplyComment> list);
}
