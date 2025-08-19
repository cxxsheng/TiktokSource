package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0OTZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OTZ {
    public static String LIZIZ() {
        return ControllerCenter.LIZIZ(null).LIZ();
    }

    public static JSONObject LIZ(C0OV6 c0ov6) {
        C0OXK c0oxkLIZIZ = ControllerCenter.LIZIZ(c0ov6);
        JSONObject jSONObject = c0oxkLIZIZ.LIZJ;
        if (jSONObject == null) {
            Map<String, String> map = c0oxkLIZIZ.LIZ;
            if (map != null) {
                String str = map.get("multi_room_data");
                if (str == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(str)) == null) {
                    jSONObject = new JSONObject();
                }
                String str2 = map.get("task_enter_from");
                if (str2 != null) {
                    jSONObject.put("task_enter_from", str2);
                }
                String str3 = map.get("task_type");
                if (str3 != null) {
                    jSONObject.put("task_type", str3);
                }
                String str4 = map.get("task_request_params");
                if (str4 != null) {
                    jSONObject.put("task_request_params", str4);
                }
                String str5 = map.get("extra_params");
                if (str5 != null) {
                    jSONObject.put("extra_params", str5);
                }
                c0oxkLIZIZ.LIZJ = jSONObject;
            } else {
                return new JSONObject();
            }
        }
        return jSONObject;
    }

    public static String LIZJ(Map map) {
        JSONObject jSONObject;
        String str;
        if (map == null || (str = (String) map.get("multi_room_data")) == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(str)) == null) {
            jSONObject = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        String strOptString = jSONObject.optString("ecom_scene_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        for (String str2 : StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
            if (str2.length() > 0 && ExtraController.f6860m.getValue().contains(str2)) {
                arrayList.add(str2);
            }
        }
        arrayList.add("1001");
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }
}
