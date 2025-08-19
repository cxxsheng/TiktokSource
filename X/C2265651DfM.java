package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthVerifyCodePanel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;

/* renamed from: X.1DfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265651DfM {
    public static void LIZ(FragmentActivity fragmentActivity, String str, AuthLevelViewModel authLevelViewModel, String str2, InterfaceC2265671DfO interfaceC2265671DfO) {
        if (fragmentActivity == null) {
            interfaceC2265671DfO.onCancel();
            C535900KtF.LIZJ("AuthUIHelper", "showVerifyCodeDialog activity is null", null);
            return;
        }
        AuthVerifyCodePanel.Companion companion = AuthVerifyCodePanel.Companion;
        if (str2 == null) {
            str2 = "";
        }
        companion.getClass();
        AuthVerifyCodePanel.Companion.LIZ(fragmentActivity, str2, authLevelViewModel, str, interfaceC2265671DfO);
    }
}
