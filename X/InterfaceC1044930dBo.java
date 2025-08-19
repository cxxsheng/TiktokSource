package X;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentControlInfo;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentHintInfo;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.SurveyViewModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0dBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1044930dBo extends InterfaceC829830WaA {
    public static final C1041090d5c I2 = C1041090d5c.LIZ;

    int Cr0(String str);

    List<Comment> Fc0();

    CommentListVMData Fx();

    List<Comment> Gz();

    boolean JY();

    int LG0();

    CommentReplyButtonStruct LQ0(String str, List<? extends ICommentItem> list);

    void PW0();

    CommentControlInfo Rj0();

    CommentGuideInfo Rw();

    void Sk(int i);

    CommentReplyButtonStruct Sk1(String str, List<? extends ICommentItem> list);

    int Uu(String str);

    Map VP(String str);

    void YV0(int i, ICommentItem iCommentItem);

    CommentHintInfo ZD();

    boolean ew();

    int fR(String str);

    SurveyViewModel fS();

    C1046630dEY gI();

    int ht(int i, String str);

    List<ICommentItem> im();

    AbstractC1045160dCB s50();

    void tD(CommentListModuleState commentListModuleState);

    void v6(C08TW c08tw);

    Integer xP();
}
