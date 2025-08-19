package X;

import Y.ACListenerS57S0100000_20;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.masktitle.MaskTitleViewModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037120czD extends AbstractC1038750d1q<C961810b1k, MaskTitleViewModel> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new MaskTitleViewModel(this.LJ, new C961810b1k(false));
    }

    public C1037120czD(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        final MaskTitleViewModel viewModel = (MaskTitleViewModel) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C1055690dTA c1055690dTA = this.LJ;
        return new BaseCmtInputModule<C961810b1k, MaskTitleViewModel>(c1055690dTA, viewModel) { // from class: X.0czC

            /* renamed from: m, reason: collision with root package name */
            public View f2828m;
            public TextView n;
            public View o;

            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
            public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                int i;
                C961810b1k s = (C961810b1k) interfaceC374110Ees;
                Intrinsics.checkNotNullParameter(s, "s");
                View view = this.f2828m;
                if (view != null) {
                    if (s.LIZ) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
            }

            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
            public final void LJJII(View rootView) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int i;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                super.LJJII(rootView);
                View view = this.d;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jn_)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 73));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.f2828m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v02);
                this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vw6);
                TextView textView = this.n;
                if (textView != null) {
                    C1055690dTA c1055690dTA2 = this.e;
                    textView.setTextColor(CommentColorUtil.LIZ(c1055690dTA2.b, R.color.TextPrimary, c1055690dTA2.g));
                }
                if (C1041280d5v.LIZLLL(this.e.g)) {
                    i = R.color.__res_0x7f06008e;
                } else {
                    i = R.color.LineReverse2;
                }
                View view2 = this.o;
                if (view2 != null) {
                    C1055690dTA c1055690dTA3 = this.e;
                    view2.setBackgroundColor(CommentColorUtil.LIZ(c1055690dTA3.b, i, c1055690dTA3.g));
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    textView2.setTextSize(2, 17.0f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1055690dTA, viewModel);
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            }
        };
    }
}
