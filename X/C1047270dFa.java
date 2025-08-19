package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.ui.commentlist.AbstractCommentPanel;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.replytree.replylist.viewmodel.ReplyTreeFetchDataHelper;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "尽量不要添加逻辑，后续逻辑迁移到CommentReplyPanelComponent，有修改请同步")
/* renamed from: X.0dFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047270dFa extends AbstractCommentPanel implements InterfaceC1512505pI, InterfaceC772810UDc {
    public final FragmentActivity f;
    public final Fragment g;
    public RecyclerView h;
    public final C1045850dDI i;
    public ReplyTreeFetchDataHelper j;
    public InterfaceC1046730dEi k;
    public CommentListActionListener l;

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        ReplyTreeFetchDataHelper replyTreeFetchDataHelper = this.j;
        if (replyTreeFetchDataHelper != null) {
            replyTreeFetchDataHelper.loadMore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047270dFa(FragmentActivity activity, Fragment fragment) {
        super(activity, fragment);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = activity;
        this.g = fragment;
        this.i = C1042830d8Q.LIZIZ(activity);
    }
}
