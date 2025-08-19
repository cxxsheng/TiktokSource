package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802590VTq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C802600VTr params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", params.LIZ);
        c793650Uy0.LIZLLL("enter_method", params.LIZIZ);
        c793650Uy0.LIZLLL("send_method", params.LIZJ);
        c793650Uy0.LIZLLL("send_scene", params.LIZLLL);
        c793650Uy0.LIZLLL("second_send_scene", params.LJ);
        c793650Uy0.LIZLLL("mail_type", params.LJFF);
        if (params.LJI) {
            str = "success";
        } else {
            str = "fail";
        }
        c793650Uy0.LIZLLL("status", str);
        if (!params.LJI) {
            c793650Uy0.LIZ(params.LJII, "error_code");
            c793650Uy0.LIZLLL("fail_info", params.LJIIIIZZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_mail", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailMobHelper", "com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailMobHelper", "mobSendEmail", "(Lcom/ss/android/ugc/aweme/account/business/phone/maillogin/AccountEmailMobHelper$SendEmailCodeParams;)V", "0");
    }
}
