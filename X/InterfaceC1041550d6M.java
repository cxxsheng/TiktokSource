package X;

import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0d6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1041550d6M {
    void D0(ICommentItem iCommentItem);

    void LJJIIJ();

    void LLILZIL(ICommentItem iCommentItem, Rect rect);

    ICommentItem LLJJ();

    void LLLI();

    void LLLL();

    void V();

    void d1(String str);

    Comment getComment();

    View getItemView();

    void setAuthorId(String str);

    void setAweme(Aweme aweme);

    void setAwemeId(String str);

    void setPageType(int i);

    void setPreviousPage(String str);

    void t1(C1040310d4M c1040310d4M);
}
