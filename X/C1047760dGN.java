package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.replytree.replylist.component.page.ReplyTreePageUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047760dGN extends C1058840dYF implements InterfaceC1056080dTn, InterfaceC1048240dH9 {
    public static final /* synthetic */ int g = 0;
    public C1045850dDI e;
    public C1047750dGM f;

    @Override // X.InterfaceC1056080dTn
    public final void Et(Comment comment, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // X.InterfaceC1056080dTn
    public final void QM() {
    }

    @Override // X.InterfaceC1056080dTn
    public final void QP(InterfaceC2238708j8<C21629419e5> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1056080dTn
    public final void S5(ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1056080dTn
    public final ICommentInputManager V9() {
        return null;
    }

    @Override // X.InterfaceC1056080dTn
    public final void WU(CommentResponse commentResponse) {
    }

    @Override // X.InterfaceC1048240dH9
    public final LifecycleOwner getPageLifecycleOwner() {
        return this;
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/replytree/replylist/ReplyTreeFragment";
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplyTreeFragment";
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean ji() {
        return false;
    }

    @Override // X.InterfaceC1056080dTn
    public final InterfaceC1068180dnJ mS() {
        return null;
    }

    @Override // X.InterfaceC1056080dTn
    public final void p4(ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1056080dTn
    public final void sk(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean isShowing() {
        if (!isVisible()) {
            return false;
        }
        if (this.e == null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.e = C1042830d8Q.LIZIZ(activity);
        }
        C1045850dDI c1045850dDI = this.e;
        if (c1045850dDI == null || !c1045850dDI.f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1056080dTn
    public final void Nm(InterfaceC1049260dIn interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC1056080dTn
    public final void aP(C1075230dyg observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C1058840dYF
    public final void vV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1047750dGM c1047750dGM = this.f;
        if (c1047750dGM != null) {
            c1047750dGM.LJIIIIZZ(view);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0dGM] */
    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final C1047810dGS c1047810dGS = new C1047810dGS(this, getActivity());
        this.f = new AbstractC1037250czQ(c1047810dGS) { // from class: X.0dGM
            public final C1047810dGS LJ;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1038750d1q<C1047850dGW, C1047770dGO>(this.LJ) { // from class: X.0dGL
                    public final C1047810dGS LJ;

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dGW] */
                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        final ?? r1 = new InterfaceC374110Ees() { // from class: X.0dGW
                        };
                        final C1047810dGS c1047810dGS2 = this.LJ;
                        return new StateViewModel<C1047850dGW>(r1, c1047810dGS2) { // from class: X.0dGO
                            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(r1);
                                Intrinsics.checkNotNullParameter(r1, "state");
                                Intrinsics.checkNotNullParameter(c1047810dGS2, "pageContext");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
                        this.LJ = pageContext;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1047770dGO viewModel = (C1047770dGO) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new ReplyTreePageUIModule(viewModel, this.LJ);
                    }
                });
            }

            {
                Intrinsics.checkNotNullParameter(c1047810dGS, "pageContext");
                this.LJ = c1047810dGS;
            }
        };
    }

    @Override // X.C1058840dYF
    public final View uV(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04af, viewGroup, false);
    }
}
