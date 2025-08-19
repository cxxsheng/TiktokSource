package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.wordcount.InputWordCountViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0day, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060530day extends BaseCmtInputModule<C1060540daz, InputWordCountViewModel> implements InterfaceC1048820dI5 {

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f2872m;

    @Override // X.InterfaceC1048820dI5
    public final Integer Nh1() {
        DmtTextView dmtTextView = this.f2872m;
        if (dmtTextView != null) {
            return Integer.valueOf(dmtTextView.getId());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        DmtTextView dmtTextView;
        C1060540daz s = (C1060540daz) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        DmtTextView dmtTextView2 = this.f2872m;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(s.LIZIZ);
        }
        String str = s.LIZ;
        if (str != null && (dmtTextView = this.f2872m) != null) {
            dmtTextView.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (!this.e.f) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4_4_res_0x7f0acafd);
        } else {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4_3_res_0x7f0acafc);
        }
        this.f2872m = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060530day(C1055690dTA inputContext, InputWordCountViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1048820dI5.class, this, fragment);
        }
    }
}
