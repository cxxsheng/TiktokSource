package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C1X, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C1X {
    @JvmStatic
    public static C2227781C1d LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        C2227781C1d c2227781C1d = new C2227781C1d(json);
        C1C1W c1c1w = null;
        if (json.has("activity")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "activity");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"activity\")");
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "style");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"style\")");
            String iconPm = JSONObjectProtectorUtils.getString(jSONObject2, "icon");
            Intrinsics.checkNotNullExpressionValue(iconPm, "iconPm");
            if (iconPm.length() == 0) {
                throw new RespParamError("server data:icon is empty!");
            }
            String titlePm = JSONObjectProtectorUtils.getString(jSONObject2, MiPushMessage.KEY_TITLE);
            Intrinsics.checkNotNullExpressionValue(titlePm, "titlePm");
            if (titlePm.length() == 0) {
                throw new RespParamError("server data:title is empty!");
            }
            String schemaPm = JSONObjectProtectorUtils.getString(jSONObject2, "schema");
            Intrinsics.checkNotNullExpressionValue(schemaPm, "schemaPm");
            if (schemaPm.length() == 0) {
                throw new RespParamError("server data:schema is empty!");
            }
            C2227751C1a c2227751C1a = new C2227751C1a(iconPm, titlePm, schemaPm, jSONObject2);
            c2227751C1a.LIZLLL = jSONObject2.optString("sub_title", null);
            c2227751C1a.LJ = jSONObject2.optString("bottom_title", null);
            C1C1W c1c1w2 = new C1C1W(c2227751C1a, JSONObjectProtectorUtils.getLong(jSONObject, "effective_start_time"), JSONObjectProtectorUtils.getLong(jSONObject, "effective_end_time"), JSONObjectProtectorUtils.getLong(jSONObject, "effective_end_duration"), jSONObject);
            jSONObject.optString("id", null);
            c1c1w2.LJ = jSONObject.optString("activity_id", null);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("coupon_task_ids");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Long.valueOf(JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, i)));
                }
                c1c1w2.LJFF = arrayList;
            }
            c1c1w2.LJI = jSONObject.optString("name", null);
            c1c1w = c1c1w2;
        }
        c2227781C1d.LIZ = c1c1w;
        return c2227781C1d;
    }
}
