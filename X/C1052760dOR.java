package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.list.component.login.CommentListLoginGuideViewModel;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052760dOR implements IAccountService.ILoginOrLogoutListener {
    public final /* synthetic */ CommentListLoginGuideViewModel a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "CommentListFragment";
    }

    public C1052760dOR(CommentListLoginGuideViewModel commentListLoginGuideViewModel) {
        this.a = commentListLoginGuideViewModel;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        InterfaceC1043310d9C interfaceC1043310d9CLIZ;
        C1044760dBX c1044760dBX;
        if (i == 1) {
            C1052960dOl.LJI("CommentListFragment: reset after login");
            this.a.nl1();
            CommentListLoginGuideViewModel commentListLoginGuideViewModel = this.a;
            C1052760dOR c1052760dOR = commentListLoginGuideViewModel.i;
            CommentViewDelegate commentViewDelegate = null;
            if (c1052760dOR != null) {
                AccountProxyService.get().removeLoginOrLogoutListener(c1052760dOR);
                commentListLoginGuideViewModel.i = null;
            }
            boolean z2 = C1044770dBY.LIZ;
            C1047690dGG c1047690dGG = this.a.g;
            if (c1047690dGG.e != null) {
                C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
                Fragment fragment = c1047690dGG.e;
                c1043210d92.getClass();
                interfaceC1043310d9CLIZ = C1043210d92.LIZ(fragment);
            } else {
                interfaceC1043310d9CLIZ = null;
            }
            C1043750d9u c1043750d9u = this.a.g.i;
            if (c1043750d9u != null) {
                commentViewDelegate = c1043750d9u.F;
            }
            if (C1044770dBY.LIZ) {
                if (interfaceC1043310d9CLIZ != null) {
                    interfaceC1043310d9CLIZ.PW0();
                }
            } else if (commentViewDelegate != null && (c1044760dBX = commentViewDelegate.k) != null) {
                c1044760dBX.a.v6(C1045740dD7.LIZIZ);
            }
            CommentListLoginGuideViewModel commentListLoginGuideViewModel2 = this.a;
            VideoCommentPageParam videoCommentPageParam = commentListLoginGuideViewModel2.h;
            if (videoCommentPageParam != null) {
                videoCommentPageParam.getNotLoginParam().clear();
                videoCommentPageParam.setFromLogin(true);
                InterfaceC1052770dOS interfaceC1052770dOS = (InterfaceC1052770dOS) C1056400dUJ.LIZ(InterfaceC1052770dOS.class, commentListLoginGuideViewModel2.g.e);
                if (interfaceC1052770dOS != null) {
                    interfaceC1052770dOS.uE0(commentListLoginGuideViewModel2.h);
                }
            }
        }
    }
}
