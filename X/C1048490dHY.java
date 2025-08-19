package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048490dHY extends UIModule<C374390EfK, C1048500dHZ> {
    public final C1048510dHa e;
    public DuxImageView f;
    public DuxTextView g;
    public View h;

    public final void LJJIIJ() {
        Comment comment;
        int iLJI;
        FeedParam feedParamLJJIL;
        FeedParam feedParamLJJIL2;
        String eventType;
        CommentRoot<?> commentRootLJIIJJI;
        CommentRoot<?> commentRootLJIIJJI2;
        Aweme awemeLIZIZ;
        String str;
        CommentRoot<?> commentRootLJIIJJI3;
        CommentRoot<?> commentRootLJIIJJI4;
        FeedParam feedParamLJJIL3;
        String eventType2;
        FragmentActivity fragmentActivity = this.e.LIZIZ;
        if (fragmentActivity != null) {
            String str2 = "";
            Aweme awemeLIZIZ2 = null;
            str = null;
            String str3 = null;
            awemeLIZIZ2 = null;
            if (!AccountProxyService.userService().isLogin()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                InterfaceC1048600dHj interfaceC1048600dHj = this.e.LIZJ;
                if (interfaceC1048600dHj != null && (feedParamLJJIL3 = interfaceC1048600dHj.LJJIL()) != null && (eventType2 = feedParamLJJIL3.getEventType()) != null) {
                    str2 = eventType2;
                }
                C0VSS c0vss = new C0VSS();
                InterfaceC1048600dHj interfaceC1048600dHj2 = this.e.LIZJ;
                if (interfaceC1048600dHj2 != null && (commentRootLJIIJJI4 = interfaceC1048600dHj2.LJIIJJI()) != null) {
                    str = commentRootLJIIJJI4.LIZ;
                } else {
                    str = null;
                }
                c0vss.LIZ.putString("group_id", str);
                InterfaceC1048600dHj interfaceC1048600dHj3 = this.e.LIZJ;
                if (interfaceC1048600dHj3 != null && (commentRootLJIIJJI3 = interfaceC1048600dHj3.LJIIJJI()) != null) {
                    str3 = commentRootLJIIJJI3.LIZ;
                }
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str3));
                AccountProxyService.showLogin(currentActivity, str2, "click_share_comment", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.05OO
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJJIIJ();
                    }
                });
                return;
            }
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            C1048510dHa c1048510dHa = this.e;
            Fragment fragment = c1048510dHa.LIZ;
            InterfaceC1054920dRv interfaceC1054920dRv = c1048510dHa.LJ;
            if (interfaceC1054920dRv != null && (commentRootLJIIJJI2 = interfaceC1054920dRv.LJIIJJI()) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI2)) != null) {
                comment = awemeLIZIZ.commentFeedOuterComment;
            } else {
                comment = null;
            }
            InterfaceC1048600dHj interfaceC1048600dHj4 = this.e.LIZJ;
            if (interfaceC1048600dHj4 != null && (commentRootLJIIJJI = interfaceC1048600dHj4.LJIIJJI()) != null) {
                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI);
            }
            InterfaceC1048600dHj interfaceC1048600dHj5 = this.e.LIZJ;
            if (interfaceC1048600dHj5 != null && (feedParamLJJIL2 = interfaceC1048600dHj5.LJJIL()) != null && (eventType = feedParamLJJIL2.getEventType()) != null) {
                str2 = eventType;
            }
            InterfaceC1048600dHj interfaceC1048600dHj6 = this.e.LIZJ;
            if (interfaceC1048600dHj6 != null && (feedParamLJJIL = interfaceC1048600dHj6.LJJIL()) != null) {
                iLJI = C0G0D.LJI(Integer.valueOf(feedParamLJJIL.getPageType()));
            } else {
                iLJI = 0;
            }
            commentServiceLLLL.LJJJJLL(fragmentActivity, fragment, comment, awemeLIZIZ2, str2, iLJI);
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees s) {
        Intrinsics.checkNotNullParameter(s, "s");
        DuxTextView duxTextView = this.g;
        if (duxTextView != null) {
            duxTextView.setText("分享");
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bhg)).inflate();
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b_v);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b_u);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b_x);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1626));
        }
        DuxImageView duxImageView = this.f;
        if (duxImageView != null) {
            duxImageView.setImageDrawable(C1037620d01.LIZJ(R.drawable.__res_0x7f082ad3, R.color.ConstTextInverse, LJJ()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1048490dHY(C1048510dHa inputFragmentContext, C1048500dHZ viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(inputFragmentContext, "inputFragmentContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = inputFragmentContext;
    }
}
