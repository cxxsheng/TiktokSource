package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19L3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19L3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("_param_for_special", "micro_app");
        jSONObject.putOpt("does_contain_sandbox", Integer.valueOf(z ? 1 : 0));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_app_launch", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpAppLaunchWithDevelopModeOpen", "(Z)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(AbstractC21421318lc authInfo, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        if (authInfo.LIZIZ() == 2) {
            return;
        }
        if (num != null) {
            if (num.intValue() == 0) {
                LIZLLL(authInfo.LIZ(), authInfo.LIZJ, authInfo.LIZIZ, "new", z);
                return;
            } else if (num.intValue() == 10003) {
                LIZIZ(authInfo.LIZ(), authInfo.LIZJ, authInfo.LIZIZ, "join_expired", z);
                return;
            } else if (num.intValue() == 10004) {
                LIZIZ(authInfo.LIZ(), authInfo.LIZJ, authInfo.LIZIZ, "exceed_limit", z);
                return;
            } else if (num.intValue() == 10006) {
                LIZLLL(authInfo.LIZ(), authInfo.LIZJ, authInfo.LIZIZ, "old", z);
                return;
            }
        }
        LIZIZ(authInfo.LIZ(), authInfo.LIZJ, authInfo.LIZIZ, "other", z);
    }

    @JvmStatic
    public static final void LJ(int i, String str, String str2, boolean z) {
        String str3;
        String str4;
        JSONObject jSONObject = new JSONObject();
        if (i != 2 && i != 7) {
            str3 = "micro_app";
        } else {
            str3 = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str3);
        jSONObject.putOpt("mp_id", str);
        jSONObject.putOpt("mp_name", str2);
        if (z) {
            str4 = "sandbox";
        } else {
            str4 = "formal";
        }
        jSONObject.putOpt("type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_test_limit_show", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpNoPermissionPageShow", "(Ljava/lang/String;Ljava/lang/String;ZI)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(int i, String str, String str2, String failType, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(failType, "failType");
        JSONObject jSONObject = new JSONObject();
        if (i != 2 && i != 7) {
            str3 = "micro_app";
        } else {
            str3 = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str3);
        jSONObject.putOpt("mp_id", str);
        jSONObject.putOpt("mp_name", str2);
        if (z) {
            str4 = "sandbox";
        } else {
            str4 = "formal";
        }
        jSONObject.putOpt("code_type", str4);
        jSONObject.putOpt("result_type", "fail");
        jSONObject.putOpt("fail_type", failType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_test_popup_join_result", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpBindFail", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(int i, String str, String str2, String successType, boolean z) throws JSONException {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(successType, "successType");
        JSONObject jSONObject = new JSONObject();
        if (i != 2 && i != 7) {
            str3 = "micro_app";
        } else {
            str3 = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str3);
        jSONObject.putOpt("mp_id", str);
        jSONObject.putOpt("mp_name", str2);
        if (z) {
            str4 = "sandbox";
        } else {
            str4 = "formal";
        }
        jSONObject.putOpt("code_type", str4);
        jSONObject.putOpt("result_type", "success");
        jSONObject.putOpt("success_type", successType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_test_popup_join_result", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpBindSuccess", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJFF(int i, String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject = new JSONObject();
        if (i != 2 && i != 7) {
            str3 = "micro_app";
        } else {
            str3 = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str3);
        jSONObject.putOpt("mp_id", str);
        jSONObject.putOpt("mp_name", str2);
        if (z) {
            str4 = "sandbox";
        } else {
            str4 = "formal";
        }
        jSONObject.putOpt("code_type", str4);
        if (z2) {
            str5 = "join";
        } else {
            str5 = "reject";
        }
        jSONObject.putOpt("click_type", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_test_popup_click", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpRiskRemindClick", "(Ljava/lang/String;Ljava/lang/String;ZIZ)V", ProfileManager.VERSION);
    }
}
