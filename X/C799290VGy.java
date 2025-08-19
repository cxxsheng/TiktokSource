package X;

import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;

/* renamed from: X.0VGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799290VGy {
    public static final String LIZ(BaseLoginMethod baseLoginMethod) {
        LoginMethodName loginMethodName;
        LoginMethodName loginMethodName2;
        LoginMethodName loginMethodName3;
        LoginMethodName loginMethodName4 = null;
        if (baseLoginMethod != null) {
            loginMethodName = baseLoginMethod.getLoginMethodName();
        } else {
            loginMethodName = null;
        }
        if (loginMethodName == LoginMethodName.PHONE_NUMBER_PASS) {
            return "phone_password";
        }
        if (baseLoginMethod != null) {
            loginMethodName2 = baseLoginMethod.getLoginMethodName();
        } else {
            loginMethodName2 = null;
        }
        if (loginMethodName2 == LoginMethodName.PHONE_SMS) {
            return "sms_verification";
        }
        if (baseLoginMethod != null) {
            loginMethodName3 = baseLoginMethod.getLoginMethodName();
        } else {
            loginMethodName3 = null;
        }
        if (loginMethodName3 == LoginMethodName.PHONE_ONE_KEY) {
            return "carrier_one_click";
        }
        if (baseLoginMethod != null) {
            loginMethodName4 = baseLoginMethod.getLoginMethodName();
        }
        if (loginMethodName4 == LoginMethodName.THIRD_PARTY && (baseLoginMethod instanceof TPLoginMethod)) {
            return ((TPLoginMethod) baseLoginMethod).getPlatform();
        }
        return "unknown_for_not_latest_5_account";
    }
}
