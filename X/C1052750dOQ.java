package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052750dOQ implements IAccountService.ILoginOrLogoutListener {
    public final /* synthetic */ CommentListFragment a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "CommentListFragment";
    }

    public C1052750dOQ(CommentListFragment commentListFragment) {
        this.a = commentListFragment;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        InterfaceC1043310d9C interfaceC1043310d9CLIZ;
        C1044760dBX c1044760dBX;
        if (i == 1) {
            C1052960dOl.LJI("CommentListFragment: reset after login");
            this.a.CV();
            CommentListFragment commentListFragment = this.a;
            C1052750dOQ c1052750dOQ = commentListFragment.y;
            CommentViewDelegate commentViewDelegate = null;
            if (c1052750dOQ != null) {
                AccountProxyService.get().removeLoginOrLogoutListener(c1052750dOQ);
                commentListFragment.y = null;
            }
            boolean z2 = C1044770dBY.LIZ;
            CommentListFragment commentListFragment2 = this.a;
            if (commentListFragment2.isAdded()) {
                InterfaceC1043310d9C.F2.getClass();
                interfaceC1043310d9CLIZ = C1043210d92.LIZ(commentListFragment2);
            } else {
                interfaceC1043310d9CLIZ = null;
            }
            C1043750d9u c1043750d9uXV = this.a.xV();
            if (c1043750d9uXV != null) {
                commentViewDelegate = c1043750d9uXV.F;
            }
            if (C1044770dBY.LIZ) {
                if (interfaceC1043310d9CLIZ != null) {
                    interfaceC1043310d9CLIZ.PW0();
                }
            } else if (commentViewDelegate != null && (c1044760dBX = commentViewDelegate.k) != null) {
                c1044760dBX.a.v6(C1045740dD7.LIZIZ);
            }
            VideoCommentPageParam params = this.a.j;
            Intrinsics.checkNotNullParameter(params, "params");
            params.getNotLoginParam().clear();
            this.a.j.setFromLogin(true);
            CommentListFragment commentListFragment3 = this.a;
            commentListFragment3.uE0(commentListFragment3.j);
        }
    }
}
