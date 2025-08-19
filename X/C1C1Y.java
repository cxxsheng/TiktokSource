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

/* renamed from: X.1C1Y, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C1Y {
    @JvmStatic
    public static C1C1Z LIZ(JSONObject json) throws RespParamError {
        C2227771C1c c2227771C1c;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        Long lValueOf5;
        Intrinsics.checkNotNullParameter(json, "json");
        C1C1Z c1c1z = new C1C1Z(json);
        C2227761C1b c2227761C1b = null;
        if (json.has("gift")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "gift");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"gift\")");
            String playtypePm = JSONObjectProtectorUtils.getString(jSONObject, "play_type");
            Intrinsics.checkNotNullExpressionValue(playtypePm, "playtypePm");
            if (playtypePm.length() == 0) {
                throw new RespParamError("server data:play_type is empty!");
            }
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "user_receive_guide");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
            String namePm = JSONObjectProtectorUtils.getString(jSONObject, "name");
            Intrinsics.checkNotNullExpressionValue(namePm, "namePm");
            if (namePm.length() == 0) {
                throw new RespParamError("server data:name is empty!");
            }
            String iconurlPm = JSONObjectProtectorUtils.getString(jSONObject, "icon_url");
            Intrinsics.checkNotNullExpressionValue(iconurlPm, "iconurlPm");
            if (iconurlPm.length() == 0) {
                throw new RespParamError("server data:icon_url is empty!");
            }
            c2227771C1c = new C2227771C1c(playtypePm, namePm, iconurlPm, jSONObject, arrayList);
            if (jSONObject.has("gift_effective_start_time")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "gift_effective_start_time");
            }
            if (jSONObject.has("gift_effective_end_time")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "gift_effective_end_time");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("prop_list");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2));
                }
            }
            c2227771C1c.LIZJ = jSONObject.optString("gift_id", null);
            if (jSONObject.has("remain_stock")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "remain_stock");
            }
            jSONObject.optString("background_url", null);
            if (jSONObject.has("diamond_amount")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "diamond_amount");
            }
            if (jSONObject.has("origin_amount")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "origin_amount");
            }
            if (jSONObject.has("amount")) {
                lValueOf5 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "amount"));
            } else {
                lValueOf5 = null;
            }
            c2227771C1c.LIZLLL = lValueOf5;
            if (jSONObject.has("rgb")) {
                JSONObjectProtectorUtils.getLong(jSONObject, "rgb");
            }
        } else {
            c2227771C1c = null;
        }
        c1c1z.LIZ = c2227771C1c;
        if (json.has("deadline")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "deadline"));
        } else {
            lValueOf = null;
        }
        c1c1z.LIZIZ = lValueOf;
        if (json.has("recommend_id")) {
            JSONObjectProtectorUtils.getLong(json, "recommend_id");
        }
        if (json.has("strategy_id")) {
            lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "strategy_id"));
        } else {
            lValueOf2 = null;
        }
        c1c1z.LIZJ = lValueOf2;
        if (json.has("is_first_recommend")) {
            JSONObjectProtectorUtils.getBoolean(json, "is_first_recommend");
        }
        if (json.has("available_stock")) {
            lValueOf3 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "available_stock"));
        } else {
            lValueOf3 = null;
        }
        c1c1z.LIZLLL = lValueOf3;
        if (json.has("total_deadline")) {
            lValueOf4 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "total_deadline"));
        } else {
            lValueOf4 = null;
        }
        c1c1z.LJ = lValueOf4;
        if (json.has("style")) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(json, "style");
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
            C2227761C1b c2227761C1b2 = new C2227761C1b(iconPm, titlePm, jSONObject2);
            c2227761C1b2.LIZJ = jSONObject2.optString("sub_title", null);
            c2227761C1b2.LIZLLL = jSONObject2.optString("bottom_title", null);
            c2227761C1b2.LJ = jSONObject2.optString("schema", null);
            c2227761C1b = c2227761C1b2;
        }
        c1c1z.LJFF = c2227761C1b;
        return c1c1z;
    }
}
