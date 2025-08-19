package X;

import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.experiment.LoginMethodConfig;
import com.ss.android.ugc.aweme.account.experiment.LoginPriorityInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798460VDt {
    public static LoginPriorityInfo LIZ;
    public static String LIZIZ;
    public static List<String> LIZJ;
    public static List<LoginMethodConfig> LIZLLL;
    public static final ArrayList<String> LJ;
    public static final ArrayList<String> LJFF;
    public static final ArrayList<Step> LJI;
    public static List<String> LJII;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    static {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C798460VDt.<clinit>():void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static Step LIZ(String loginMethodName) {
        Intrinsics.checkNotNullParameter(loginMethodName, "loginMethodName");
        switch (loginMethodName.hashCode()) {
            case -1250497972:
                if (loginMethodName.equals("phone_password")) {
                    return Step.PHONE_PASSWORD_LOGIN;
                }
                break;
            case -1123389643:
                if (loginMethodName.equals("phone_one_key")) {
                    return Step.ONE_KEY_LOGIN;
                }
                break;
            case -1028668664:
                if (loginMethodName.equals("phone_sms")) {
                    return Step.PHONE_SMS_LOGIN;
                }
                break;
            case 55701470:
                if (loginMethodName.equals("email_password")) {
                    return Step.EMAIL_PASSWORD_LOGIN;
                }
                break;
            case 1766722182:
                if (loginMethodName.equals("trust_env")) {
                    return Step.TRUSTED_ENV_LOGIN;
                }
                break;
            case 1981424745:
                if (loginMethodName.equals("combine_login")) {
                    return Step.INTEGRATED_LOGIN;
                }
                break;
        }
        return Step.NONE;
    }
}
