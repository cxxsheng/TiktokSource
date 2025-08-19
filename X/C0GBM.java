package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBM extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBM(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            CrashlyticsWrapper.log(3, "LarkSsoTag", "Debug return open Debug page");
            LocalTest.get().openTestSetting(activity);
        }
    }
}
