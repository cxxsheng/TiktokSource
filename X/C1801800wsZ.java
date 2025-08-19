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

/* renamed from: X.0wsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801800wsZ {
    @JvmStatic
    public static C1801890wsi LIZ(JSONObject json) throws RespParamError {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "tpl_data");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
            String titlePm = JSONObjectProtectorUtils.getString(jSONObject2, MiPushMessage.KEY_TITLE);
            Intrinsics.checkNotNullExpressionValue(titlePm, "titlePm");
            if (titlePm.length() == 0) {
                throw new RespParamError("server data:title is empty!");
            }
            String msgidPm = JSONObjectProtectorUtils.getString(jSONObject2, "msg_id");
            Intrinsics.checkNotNullExpressionValue(msgidPm, "msgidPm");
            if (msgidPm.length() == 0) {
                throw new RespParamError("server data:msg_id is empty!");
            }
            long j = JSONObjectProtectorUtils.getLong(jSONObject2, "status");
            long j2 = JSONObjectProtectorUtils.getLong(jSONObject2, "accept_status");
            long j3 = JSONObjectProtectorUtils.getLong(jSONObject2, "type");
            long j4 = JSONObjectProtectorUtils.getLong(jSONObject2, "times_type");
            boolean z = JSONObjectProtectorUtils.getBoolean(jSONObject2, "always_subscribe");
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "reminder_list");
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "it.getJSONObject(i1)");
                arrayList2.add(new C1801900wsj(JSONObjectProtectorUtils.getLong(jSONObject3, "reminder_type"), JSONObjectProtectorUtils.getLong(jSONObject3, "reminder_status"), jSONObject3));
            }
            C1801810wsa c1801810wsa = new C1801810wsa(titlePm, msgidPm, j, j2, j3, j4, z, arrayList2, jSONObject2);
            if (jSONObject2.has("subscribe_result")) {
                JSONObjectProtectorUtils.getLong(jSONObject2, "subscribe_result");
            }
            arrayList.add(c1801810wsa);
        }
        C1801850wse c1801850wse = new C1801850wse(arrayList, jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dialog_data");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList3 = new ArrayList();
            int length3 = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length3; i3++) {
                JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3);
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "it.getJSONObject(i1)");
                String titlePm2 = JSONObjectProtectorUtils.getString(jSONObject4, MiPushMessage.KEY_TITLE);
                Intrinsics.checkNotNullExpressionValue(titlePm2, "titlePm");
                if (titlePm2.length() == 0) {
                    throw new RespParamError("server data:title is empty!");
                }
                C1801860wsf c1801860wsf = new C1801860wsf(jSONObject4, titlePm2, JSONObjectProtectorUtils.getLong(jSONObject4, "times_type"), JSONObjectProtectorUtils.getLong(jSONObject4, "show_status"), JSONObjectProtectorUtils.getBoolean(jSONObject4, "reject_flag"));
                c1801860wsf.LJ = jSONObject4.optString("sub_title", null);
                arrayList3.add(c1801860wsf);
            }
            lValueOf = null;
            c1801850wse.LIZIZ = arrayList3;
        } else {
            lValueOf = null;
        }
        if (jSONObject.has("main_switch")) {
            lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "main_switch"));
        }
        c1801850wse.LIZJ = lValueOf;
        return new C1801890wsi(c1801850wse, json);
    }
}
