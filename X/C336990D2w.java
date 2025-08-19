package X;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336990D2w {
    public static void LIZ(Context context, JSONObject params, Function2 callback) {
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString3 = params.optString("task_enter_from");
        String strOptString4 = params.optString("task_type");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject(MiPushMessage.KEY_EXTRA);
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("task_request_params");
        JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("log_extra");
        if (jSONObjectOptJSONObject3 != null) {
            strOptString = jSONObjectOptJSONObject3.optString("page_name");
        } else {
            strOptString = null;
        }
        if (jSONObjectOptJSONObject3 != null) {
            strOptString2 = jSONObjectOptJSONObject3.optString("source_page");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObjectOptJSONObject4 = params.optJSONObject("frame");
        if (jSONObjectOptJSONObject2 == null && (strOptString4 == null || strOptString4.length() == 0)) {
            callback.invoke(null, "task_request_params or task_type should not be empty");
        } else {
            if (context == null) {
                return;
            }
            callback.invoke(C337650D5k.LIZ(context, MapsKt__MapsKt.mapOf(TuplesKt.to("frame", jSONObjectOptJSONObject4), TuplesKt.to("task_enter_from", strOptString3), TuplesKt.to("task_type", strOptString4), TuplesKt.to("page_name", strOptString), TuplesKt.to("source_page", strOptString2), TuplesKt.to("log_extra", jSONObjectOptJSONObject3), TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject), TuplesKt.to("task_request_params", jSONObjectOptJSONObject2)), null), null);
        }
    }
}
