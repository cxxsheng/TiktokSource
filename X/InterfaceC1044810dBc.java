package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.0dBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1044810dBc extends InterfaceC829830WaA {
    public static final C1041120d5f J2 = C1041120d5f.LIZ;

    void A1(CommentRoot<?> commentRoot);

    void Av0(String str);

    void Cq(int i, C1032790csE c1032790csE);

    void Dt(List<String> list);

    void Ec0(C1043270d98 c1043270d98);

    boolean Ek();

    void G20(boolean z);

    void JI(int i);

    CommentRoot<?> LJIIJJI();

    void LJJJJJL(boolean z);

    void LLZIL();

    void Nk0(boolean z);

    void R6(String str);

    void Ra(String str, String str2);

    void T40(CommentDiggResponse commentDiggResponse, Integer num);

    void Vi0();

    void Xt0(List<? extends ICommentItem> list);

    void bx0(Comment comment);

    void dX(Comment comment, String str);

    void e51();

    void eB(Comment comment);

    RecyclerView getRecyclerView();

    void ir0(VideoCommentPageParam videoCommentPageParam);

    void mU(User user);

    void notifyDataSetChanged();

    void onLoadMoreResult(List<? extends Comment> list, boolean z);

    void onRefreshResult(List<Comment> list, boolean z);

    void p6(Exception exc, String str);

    void qy(Exception exc, String str);

    void showLoadError(Exception exc);

    void showLoadMoreError(Exception exc);

    void showLoadMoreLoading();

    void showLoading();

    void tf(Comment comment, String str);

    void tw(Comment comment);

    void v9(Comment comment);

    void xf(CommentResponse commentResponse);
}
