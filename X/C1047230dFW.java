package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.AbstractCommentPanel;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "尽量不要添加逻辑，后续逻辑迁移到CommentListNewUiModule，有修改请同步")
/* renamed from: X.0dFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047230dFW extends AbstractCommentPanel implements InterfaceC1512505pI, InterfaceC772810UDc {
    public final FragmentActivity f;
    public final Fragment g;
    public RecyclerView h;
    public InterfaceC2238708j8<C21629419e5> i;
    public CommentListActionListener j;
    public CommentViewDelegate k;
    public CommentPreBindWrapper l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1046730dEi f2851m;
    public final int n;

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        InterfaceC1047420dFp interfaceC1047420dFp;
        Fragment fragment = this.g;
        if (fragment != null && (interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment)) != null) {
            interfaceC1047420dFp.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.commentlist.AbstractCommentPanel
    public final void LIZ(CommentRoot<?> commentRoot) {
        this.d = commentRoot;
        C1040250d4G.LIZ = commentRoot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047230dFW(FragmentActivity activity, Fragment fragment) {
        super(activity, fragment);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = activity;
        this.g = fragment;
        int i = C214100lM.LIZ;
        this.n = C214100lM.LIZ;
    }
}
