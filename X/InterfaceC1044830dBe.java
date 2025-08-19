package X;

import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0dBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1044830dBe extends InterfaceC1038370d1E, InterfaceC829830WaA {
    public static final C1041130d5g K2 = C1041130d5g.LIZ;

    void FG0(boolean z);

    void FT(int i, Rect rect);

    void Id0(CommentPreBindWrapper commentPreBindWrapper);

    void K10(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, InterfaceC1512505pI interfaceC1512505pI, C1046080dDf c1046080dDf, Fragment fragment, C644350P9a c644350P9a);

    void Mu0(int i);

    boolean PG(Comment comment);

    Rect Ue0(int i);

    void Vd0();

    void Vu0(Comment comment);

    void a50(int i, Comment comment, boolean z);

    int bQ0();

    void fP0(int i, boolean z);

    int[] gJ0();

    int[] hH();

    void n91(CommentFeedbackStruct commentFeedbackStruct);

    void o20(CommentResponse commentResponse);

    void scrollToPositionWithOffset(int i, int i2);
}
