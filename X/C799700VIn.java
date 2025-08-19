package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import java.util.HashMap;

/* renamed from: X.0VIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799700VIn {
    public static void LIZ(C799710VIo c799710VIo) {
        String str;
        C800460VLl.LJIILIIL(c799710VIo.LIZIZ);
        Bundle bundle = new Bundle();
        bundle.putBoolean("block_bind_phone", true);
        C800460VLl.LJIILJJIL().getClass();
        C800380VLd.LIZ(bundle);
        if (TextUtils.equals(c799710VIo.LIZ, "weixin")) {
            str = "find_account_weixin";
        } else if (TextUtils.equals(c799710VIo.LIZ, "qzone_sns")) {
            str = "find_account_qq";
        } else {
            str = "";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("login_panel_type", "fullscreen");
        c793650Uy0.LJFF("login_method", "find_account");
        c793650Uy0.LJFF("platform", "sms_verification");
        c793650Uy0.LJFF("enter_method", str);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c793650Uy0.LJFF("sub_channel", appContextManager.getSubChannel());
        AccountMobHelper.LJIILIIL(c793650Uy0.LIZ);
        C793650Uy0 c793650Uy02 = new C793650Uy0();
        c793650Uy02.LJFF("login_panel_type", "fullscreen");
        c793650Uy02.LJFF("login_method", "find_account");
        c793650Uy02.LJFF("platform", "sms_verification");
        c793650Uy02.LJFF("enter_method", str);
        c793650Uy02.LIZ(1, "status");
        c793650Uy02.LJFF("params_for_special", "uc_login");
        c793650Uy02.LJFF("sub_channel", appContextManager.getSubChannel());
        C0V2E.LIZJ(0, new HashMap(c793650Uy02.LIZ));
    }
}
