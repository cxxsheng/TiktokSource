package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.setting.search.registry.accountandsafety.SateAccountItemVisibleType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0VhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808840VhP {
    public static final SateAccountItemVisibleType LIZIZ(String str) {
        C808830VhO.LIZ.getClass();
        List listLIZJ = C808830VhO.LIZJ();
        if (listLIZJ != null && !((ArrayList) listLIZJ).isEmpty()) {
            if (((ArrayList) listLIZJ).contains(str)) {
                return SateAccountItemVisibleType.VISIBLE_BY_SETTING;
            }
            return SateAccountItemVisibleType.GONE_BY_SETTINGS;
        }
        return SateAccountItemVisibleType.DECIDE_BY_DEFAULT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(String str) {
        int i;
        int i2;
        int i3;
        switch (str.hashCode()) {
            case -1512022125:
                if (str.equals("aweme_id")) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "抖音号";
                    }
                    String str2 = (String) callScope.getCallResult().value;
                    if (str2 != null) {
                        return str2;
                    }
                    return "抖音号";
                }
                return "";
            case -1480384828:
                if (str.equals("device_manager")) {
                    return C03BS.LIZ(R.string.__res_0x7f117c13);
                }
                return "";
            case -1162709718:
                if (str.equals("retrieve_account")) {
                    return C03BS.LIZ(R.string.__res_0x7f1101b5);
                }
                return "";
            case -993780794:
                if (str.equals("save_login_info")) {
                    return C03BS.LIZ(R.string.__res_0x7f117762);
                }
                return "";
            case -977318472:
                if (str.equals("my_qr_code")) {
                    return C03BS.LIZ(R.string.__res_0x7f11612f);
                }
                return "";
            case -868897558:
                if (str.equals("aweme_safety_center")) {
                    return C03BS.LIZ(R.string.__res_0x7f117b42);
                }
                return "";
            case -644524870:
                if (str.equals("certification")) {
                    if (AccountProxyService.userService().isBusinessAccount()) {
                        i = R.string.__res_0x7f117b66;
                    } else {
                        i = R.string.__res_0x7f117b71;
                    }
                    return C03BS.LIZ(i);
                }
                return "";
            case -591160604:
                if (str.equals("bind_mobile")) {
                    return C03BS.LIZ(R.string.__res_0x7f110de5);
                }
                return "";
            case -478190222:
                if (str.equals("remove_account")) {
                    return C03BS.LIZ(R.string.__res_0x7f1175ce);
                }
                return "";
            case -454082328:
                if (str.equals("virtual_report")) {
                    return C03BS.LIZ(R.string.__res_0x7f117fa5);
                }
                return "";
            case -391362707:
                if (str.equals("account_safety_status")) {
                    return C03BS.LIZ(R.string.__res_0x7f117b1d);
                }
                return "";
            case -274828254:
                if (str.equals("switch_account")) {
                    return C19512111Fk.LIZIZ.getAccountService().LJIILL();
                }
                return "";
            case 371961797:
                if (str.equals("aweme_pwd")) {
                    if (AccountProxyService.userService().isBusinessAccount()) {
                        i2 = R.string.__res_0x7f117b68;
                    } else {
                        i2 = R.string.__res_0x7f117b40;
                    }
                    return C03BS.LIZ(i2);
                }
                return "";
            case 580671559:
                if (str.equals("personal_auth")) {
                    return C03BS.LIZ(R.string.__res_0x7f1166d3);
                }
                return "";
            case 732083346:
                if (str.equals("bind_safe_mobile")) {
                    if (AccountProxyService.userService().isBusinessAccount()) {
                        i3 = R.string.__res_0x7f117b67;
                    } else {
                        i3 = R.string.__res_0x7f117b60;
                    }
                    return C03BS.LIZ(i3);
                }
                return "";
            case 1335842618:
                if (str.equals("auth_management")) {
                    return C03BS.LIZ(R.string.__res_0x7f1106d0);
                }
                return "";
            case 1818207955:
                if (str.equals("bind_third_account")) {
                    return C03BS.LIZ(R.string.__res_0x7f110dfd);
                }
                return "";
            default:
                return "";
        }
    }
}
