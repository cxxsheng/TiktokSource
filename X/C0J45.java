package X;

import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J45, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J45 {
    @JvmStatic
    public static JSONObject LIZ(String embedID, String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(embedID, "embedID");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        JSONObject jSONObjectPut = new JSONObject().put("eventName", "error").put("embedId", embedID).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(KEY_EVE…   .put(\"errMsg\", errMsg)");
        return jSONObjectPut;
    }

    @JvmStatic
    public static JSONObject LIZIZ(String embedID, String status) throws JSONException {
        Intrinsics.checkNotNullParameter(embedID, "embedID");
        Intrinsics.checkNotNullParameter(status, "status");
        JSONObject jSONObjectPut = new JSONObject().put("eventName", "lifeCycle").put("embedId", embedID).put("status", status);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(KEY_EVE… .put(KEY_STATUS, status)");
        return jSONObjectPut;
    }
}
