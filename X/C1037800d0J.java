package X;

import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037800d0J extends UIModule<C1037770d0G, C1037780d0H> {
    public ViewStubDelegate<View> e;

    public final void onResume() {
        ViewStubDelegate<View> viewStubDelegate;
        ViewStubDelegate<View> viewStubDelegate2 = this.e;
        if (viewStubDelegate2 != null && viewStubDelegate2.LIZJ && viewStubDelegate2.LIZIZ().getVisibility() == 0 && (viewStubDelegate = this.e) != null) {
            viewStubDelegate.LJII(8);
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        C1037770d0G s = (C1037770d0G) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        C1063160dfD<Boolean> c1063160dfD = s.LIZ;
        if (c1063160dfD != null && Intrinsics.areEqual(c1063160dfD.LIZ, Boolean.TRUE)) {
            onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dz__res_0x7f0a1df7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = new ViewStubDelegate<>((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0d0K
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    ViewStubDelegate<View> viewStubDelegate = this.LIZ.e;
                    if (viewStubDelegate != null) {
                        viewStubDelegate.LJII(8);
                        return;
                    }
                    return;
                }
                if (!(event instanceof C1057450dW0)) {
                    return;
                }
                this.LIZ.onResume();
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037800d0J(C1047690dGG cmtContext, C1037780d0H viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1037830d0M.class, new InterfaceC1037830d0M() { // from class: X.0d0L
            }, fragment);
        }
    }
}
