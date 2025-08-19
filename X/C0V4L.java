package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V4L, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V4L {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String emailInfo = AccountProxyService.userService().getEmailInfo();
        Intrinsics.checkNotNullExpressionValue(emailInfo, "getEmailInfo(...)");
        return C0V58.LIZ(emailInfo);
    }

    public static void LIZIZ(String source, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap(params);
        map.put("uid_type", source);
        String strLIZ = LIZ();
        if (strLIZ.length() > 0) {
            map.put("mail_platform", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_notify", map, "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "mobBindNotify", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String source, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap(params);
        map.put("uid_type", source);
        String strLIZ = LIZ();
        if (strLIZ.length() > 0) {
            map.put("mail_platform", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_result", map, "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "mobBindResult", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String source, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap(params);
        map.put("uid_type", source);
        String strLIZ = LIZ();
        if (strLIZ.length() > 0) {
            map.put("mail_platform", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_submit", map, "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "mobBindSubmit", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String source, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap(params);
        map.put("uid_type", source);
        String strLIZ = LIZ();
        if (strLIZ.length() > 0) {
            map.put("mail_platform", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_verify_click", map, "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountBindMobHelper", "mobBindVerifyClick", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }
}
