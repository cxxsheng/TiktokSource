package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20305014Qj {
    public static C20305114Qk LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("challenge_key", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"challenge_key\", \"\")");
            int iOptInt = jSONObject.optInt("bbid", 0);
            String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObject.optString(\"path\", \"\")");
            String strOptString3 = jSONObject.optString("log_id", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "jsonObject.optString(\"log_id\", \"\")");
            return new C20305114Qk(strOptString, null, strOptString2, strOptString3, iOptInt, 12);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.badger.dat.BadgerRequest$Companion", "fj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
