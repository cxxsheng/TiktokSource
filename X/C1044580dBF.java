package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.CommentAdWidget;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044580dBF extends C1038650d1g<C1037390cze, C1037710d0A> {
    public final C1047690dGG e;
    public ViewGroup f;
    public C1318760kJT g;
    public WidgetManager h;
    public AbstractC1330370kcC i;

    public final void LJJIIJ() {
        Aweme awemeLIZIZ;
        Aweme awemeLIZIZ2;
        VideoCommentPageParam videoCommentPageParam = this.e.h;
        if (videoCommentPageParam != null && videoCommentPageParam.isFromPreload()) {
            C1053000dOp.LJI("AdContainerPresenter#updateData: return");
            return;
        }
        C1318760kJT c1318760kJT = this.g;
        Aweme awemeLIZIZ3 = null;
        if (c1318760kJT != null) {
            CommentRoot<?> commentRoot = this.e.d;
            if (commentRoot != null) {
                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ2 = null;
            }
            c1318760kJT.bl1(new Pair(awemeLIZIZ2, this.e.h), "comment_aweme_and_params");
        }
        C1318760kJT c1318760kJT2 = this.g;
        if (c1318760kJT2 != null) {
            CommentRoot<?> commentRoot2 = this.e.d;
            if (commentRoot2 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
            } else {
                awemeLIZIZ = null;
            }
            CommentRoot<?> commentRoot3 = this.e.d;
            if (commentRoot3 != null) {
                awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3);
            }
            c1318760kJT2.bl1(new Pair(awemeLIZIZ, C408470FtC.LIZ(awemeLIZIZ3)), "comment_aweme_and_link");
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.eys);
        Fragment fragment2 = this.e.e;
        Intrinsics.checkNotNull(fragment2);
        this.g = C1318760kJT.Yk1(ViewModelProviders.of(fragment2), this.e.e);
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && (fragment = this.e.e) != null) {
            this.g = C1318760kJT.Yk1(ViewModelProviders.of(fragment), fragment);
            WidgetManager widgetManagerOf = WidgetManager.of(fragment, viewGroup);
            this.h = widgetManagerOf;
            if (widgetManagerOf != null) {
                widgetManagerOf.setDataCenter(this.g);
            }
            ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(fragment, 270);
            IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
            C1044610dBI c1044610dBI = new C1044610dBI();
            c1044610dBI.LIZ = aLambdaS855S0100000_24;
            C1044600dBH c1044600dBH = new C1044600dBH();
            c1044600dBH.LIZ = aLambdaS855S0100000_24;
            c1044600dBH.LIZIZ = c1044610dBI.LIZIZ;
            CommentAdWidget commentAdWidgetLJ = iAdCommentViewServiceLJI.LJ(c1044600dBH);
            this.i = commentAdWidgetLJ;
            WidgetManager widgetManager = this.h;
            if (widgetManager != null) {
                widgetManager.load(R.id.eys, commentAdWidgetLJ);
            }
        }
        LJJIIJ();
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dBG
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                C1044580dBF c1044580dBF;
                WidgetManager widgetManager2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    this.LIZ.LJJIIJ();
                    return;
                }
                if (event instanceof C1057450dW0) {
                    C1318760kJT c1318760kJT = this.LIZ.g;
                    if (c1318760kJT == null) {
                        return;
                    }
                    c1318760kJT.bl1(7, "comment_dialog_state");
                    return;
                }
                if (event instanceof C1057440dVz) {
                    C1318760kJT c1318760kJT2 = this.LIZ.g;
                    if (c1318760kJT2 == null) {
                        return;
                    }
                    c1318760kJT2.bl1(8, "comment_dialog_state");
                    return;
                }
                if (!(event instanceof C1057430dVy) || (widgetManager2 = (c1044580dBF = this.LIZ).h) == null) {
                    return;
                }
                widgetManager2.unload(c1044580dBF.i);
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044580dBF(C1047690dGG cmtContext, C1037710d0A viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
    }
}
