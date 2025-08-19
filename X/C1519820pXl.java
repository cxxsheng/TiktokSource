package X;

import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519820pXl {
    @JvmStatic
    public static final JSONObject LIZ(C1519810pXk jsbInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(jsbInfo, "jsbInfo");
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "event_type", "jsbPerf");
        JsonUtils.safePut(jSONObject, "bridge_name", jsbInfo.LIZ);
        JsonUtils.safePut(jSONObject, "status_code", jsbInfo.LIZIZ);
        JsonUtils.safePut(jSONObject, "status_description", jsbInfo.LIZJ);
        JsonUtils.safePut(jSONObject, "protocol_version", jsbInfo.LIZLLL);
        JsonUtils.safePut(jSONObject, "cost_time", jsbInfo.LJ);
        JsonUtils.safePut(jSONObject, "invoke_ts", jsbInfo.LJFF);
        JsonUtils.safePut(jSONObject, "callback_ts", jsbInfo.LJI);
        JsonUtils.safePut(jSONObject, "fireEvent_ts", 0L);
        JsonUtils.safePut(jSONObject, "request_url", jsbInfo.LJII);
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject LIZIZ(JSBError jsbError) throws JSONException {
        Intrinsics.checkNotNullParameter(jsbError, "jsbError");
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "event_type", "jsbError");
        JsonUtils.safePut(jSONObject, "bridge_name", jsbError.bridgeName);
        JsonUtils.safePut(jSONObject, "error_activity", jsbError.errorActivity);
        JsonUtils.safePut(jSONObject, "error_code", jsbError.errorCode);
        JsonUtils.safePut(jSONObject, PushMessageHelper.ERROR_MESSAGE, jsbError.errorMessage);
        JsonUtils.safePut(jSONObject, "js_type", jsbError.eventType);
        JsonUtils.safePut(jSONObject, "error_url", jsbError.errorUrl);
        JsonUtils.safePut(jSONObject, "is_sync", jsbError.isSync);
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject LIZJ(String str, Integer num, Integer num2, String str2, Boolean bool) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "event_type", "nativeError");
        if (num != null) {
            num.intValue();
            JsonUtils.safePut(jSONObject, "error_code", num.intValue());
        }
        if (str2 != null) {
            JsonUtils.safePut(jSONObject, "error_msg", str2);
        }
        if (bool == null) {
            JsonUtils.safePut(jSONObject, Scene.SCENE_SERVICE, "web_process_terminate");
        } else {
            if (bool.booleanValue()) {
                str3 = "main_frame";
            } else {
                str3 = "child_resource";
            }
            JsonUtils.safePut(jSONObject, Scene.SCENE_SERVICE, str3);
        }
        if (str != null) {
            JsonUtils.safePut(jSONObject, "error_url", str);
        }
        if (num2 != null) {
            num2.intValue();
            JsonUtils.safePut(jSONObject, "http_status", num2.intValue());
        }
        return jSONObject;
    }
}
