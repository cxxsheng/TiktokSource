package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10T0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10T0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJII(User user) {
        if (!C192374107t.LIZLLL(user) && !ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "Employee")) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZ(Aweme aweme) {
        String creativeIdStr;
        String groupId;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        JSONObject jSONObject = new JSONObject();
        String string = null;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        jSONObject.put("cid", creativeIdStr);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        jSONObject.put("group_id", groupId);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject.put("log_extra", logExtra);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            string = Integer.valueOf(awemeRawAdLIZIZ.getSystemOrigin()).toString();
        }
        jSONObject.put("ad_type", string);
        jSONObject.put("extra_ad_type", C1084570eDk.LIZ(aweme));
        return jSONObject;
    }

    @JvmStatic
    public static final void LJ(User user, Bundle bundle, Aweme aweme) {
        if (!LJII(user)) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_aggregation_tab", LIZIZ(user, bundle, aweme), "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "mobShowAggregationTabEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJFF(User user, Bundle bundle, Aweme aweme) {
        if (!LJII(user)) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_brand_tab", LIZIZ(user, bundle, aweme), "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "mobShowBrandTabEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJI(User user, Bundle bundle, Aweme aweme) throws JSONException {
        if (!LJII(user)) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(user, bundle, aweme);
        jSONObjectLIZIZ.put("enterprise_tab_type", C10T1.LIZJ(user));
        jSONObjectLIZIZ.put("enterprise_tab_name", C10T1.LIZ(user));
        jSONObjectLIZIZ.put("ad_info", LIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_enterprise_tab", jSONObjectLIZIZ, "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "mobShowEnterpriseTabEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(User user, String eventName, String str) {
        String uid;
        Object obj;
        EnterpriseUserInfo enterpriseUserInfo;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!LJII(user)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String eRoleKey = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("to_user_id", uid);
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        }
        jSONObject.put("to_role_id", eRoleKey);
        boolean zLIZJ = C192374107t.LIZJ(user);
        String str2 = ProfileManager.VERSION;
        if (!zLIZJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_enterprise", obj);
        if (!ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "Employee")) {
            str2 = "0";
        }
        jSONObject.put("is_employee", str2);
        jSONObject.put("button_name", str);
        if (!C566820M4v.LIZ(user).isEmpty()) {
            jSONObject.put("clue_source_id", "1016");
            jSONObject.put("module_reserve_components", "[1016]");
            jSONObject.put("enter_from", "others_homepage");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "mobMsgEnterpriseAccount", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012 A[Catch: JSONException -> 0x0018, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0018, blocks: (B:4:0x0004, B:6:0x000c, B:7:0x0012), top: B:124:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(com.ss.android.ugc.aweme.profile.model.User r7, android.os.Bundle r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10T0.LIZIZ(com.ss.android.ugc.aweme.profile.model.User, android.os.Bundle, com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, User user, Bundle bundle, Aweme aweme) {
        if (!LJII(user)) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(user, bundle, aweme);
        jSONObjectLIZIZ.put("enterprise_tab_type", C10T1.LIZJ(user));
        jSONObjectLIZIZ.put("enterprise_tab_name", C10T1.LIZ(user));
        jSONObjectLIZIZ.put("enter_method", str);
        jSONObjectLIZIZ.put("tab_name", str2);
        jSONObjectLIZIZ.put("ad_info", LIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_enterprise_profile_tab", jSONObjectLIZIZ, "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseMobUtil", "mobChangeEnterpriseProfileTab", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }
}
