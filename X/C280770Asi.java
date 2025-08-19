package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Asi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280770Asi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_success", str);
        jSONObject.put("error_code", i);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("virtual_avatar_request_rendering_state", jSONObject, "com.ss.android.ugc.aweme.profile.clonex.CloneXAppMonitor", "com.ss.android.ugc.aweme.profile.clonex.CloneXAppMonitor", "monitorCloneXCreateRate", "(ZI)V", "0");
    }
}
