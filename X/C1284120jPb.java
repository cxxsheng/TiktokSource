package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284120jPb implements InterfaceC1284100jPZ {
    public final void LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("single_point_only", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.in.ApmDelegate$10", "mod3", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final boolean LIZ(JSONObject jSONObject) throws NumberFormatException {
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("traceparent");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (strArrSplit.length <= 0) {
            return false;
        }
        byte b = Byte.parseByte(strArrSplit[strArrSplit.length - 1]);
        C1284130jPc.LIZ().getClass();
        if ((b & 1) <= 0) {
            return false;
        }
        return true;
    }
}
