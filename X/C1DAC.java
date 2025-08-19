package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DAC extends C1DAI {
    public View LJIIJ;
    public boolean LJIIJJI;

    @Override // X.C1DAI
    public final String LJFF() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.isSecret()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLIZ = AnonymousClass1165.LIZ("public_private_account");
            if (strLIZ != null && strLIZ.length() != 0) {
                sb.append(strLIZ);
            } else {
                sb.append(LIZJ(R.string.__res_0x7f1171a9));
                sb.append(" · ");
                sb.append(LIZJ(R.string.__res_0x7f116bea));
            }
        } else if (!this.LIZ.getAllowRecommend()) {
            String strLIZ2 = AnonymousClass1165.LIZ("public_hide_search");
            if (strLIZ2 != null && strLIZ2.length() != 0) {
                sb.append(strLIZ2);
            } else {
                sb.append(LIZJ(R.string.__res_0x7f1171a9));
                sb.append(LIZJ(R.string.__res_0x7f116c27));
            }
            View view = this.LJIIJ;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            String strLIZ3 = AnonymousClass1165.LIZ("public");
            if (strLIZ3 != null && strLIZ3.length() != 0) {
                sb.append(strLIZ3);
            } else {
                sb.append(LIZJ(R.string.__res_0x7f1171a9));
                sb.append(" · ");
                sb.append(LIZJ(R.string.__res_0x7f116c2a));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.C1DAJ
    public final void LIZ(C1DAL view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LIZ(view);
        if (!this.LIZ.getAllowRecommend()) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && curUser.isSecret()) {
                return;
            }
            View view2 = this.LIZJ;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s_k);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = this.LIZJ;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s_j);
            }
            View view4 = this.LJIIJ;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.LJIIJ;
            if (view5 == null) {
                return;
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, view5, new ALambdaS932S0100000_48(this, 363));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DAC(C1DAR permissionItemParams, PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
    }
}
