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

/* renamed from: X.1C7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229341C7d {
    @JvmStatic
    public static C2229401C7j LIZ(JSONObject json) throws RespParamError {
        C2229351C7e c2229351C7e;
        C2229391C7i c2229391C7i;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        String errmsgPm = JSONObjectProtectorUtils.getString(json, "err_msg");
        String logidPm = JSONObjectProtectorUtils.getString(json, "logid");
        Intrinsics.checkNotNullExpressionValue(logidPm, "logidPm");
        if (logidPm.length() == 0) {
            throw new RespParamError("server data:logid is empty!");
        }
        Intrinsics.checkNotNullExpressionValue(errmsgPm, "errmsgPm");
        C2229401C7j c2229401C7j = new C2229401C7j(errmsgPm, logidPm, json);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "items");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
                String datatypePm = JSONObjectProtectorUtils.getString(jSONObject2, "data_type");
                String valuePm = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                Intrinsics.checkNotNullExpressionValue(valuePm, "valuePm");
                if (valuePm.length() == 0) {
                    throw new RespParamError("server data:value is empty!");
                }
                String openidPm = JSONObjectProtectorUtils.getString(jSONObject2, "open_id");
                Intrinsics.checkNotNullExpressionValue(openidPm, "openidPm");
                if (openidPm.length() == 0) {
                    throw new RespParamError("server data:openid is empty!");
                }
                String secuidPm = JSONObjectProtectorUtils.getString(jSONObject2, "sec_uid");
                Intrinsics.checkNotNullExpressionValue(secuidPm, "secuidPm");
                if (secuidPm.length() == 0) {
                    throw new RespParamError("server data:sec_uid is empty!");
                }
                String userimgPm = JSONObjectProtectorUtils.getString(jSONObject2, "user_img");
                Intrinsics.checkNotNullExpressionValue(userimgPm, "userimgPm");
                if (userimgPm.length() == 0) {
                    throw new RespParamError("server data:user_img is empty!");
                }
                String nicknamePm = JSONObjectProtectorUtils.getString(jSONObject2, "nick_name");
                Intrinsics.checkNotNullExpressionValue(nicknamePm, "nicknamePm");
                if (nicknamePm.length() == 0) {
                    throw new RespParamError("server data:nickname is empty!");
                }
                long j = JSONObjectProtectorUtils.getLong(jSONObject2, "utime");
                Intrinsics.checkNotNullExpressionValue(datatypePm, "datatypePm");
                C2229361C7f c2229361C7f = new C2229361C7f(datatypePm, valuePm, openidPm, secuidPm, userimgPm, nicknamePm, j, jSONObject2);
                if (jSONObject2.has("priority")) {
                    numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject2, "priority"));
                } else {
                    numValueOf2 = null;
                }
                c2229361C7f.LJII = numValueOf2;
                c2229361C7f.LJIIIIZZ = jSONObject2.optString(MiPushMessage.KEY_EXTRA, null);
                arrayList.add(c2229361C7f);
            }
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "page_num");
            int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "total_num");
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "self_user_info");
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"self_user_info\")");
            String openidPm2 = JSONObjectProtectorUtils.getString(jSONObject3, "open_id");
            Intrinsics.checkNotNullExpressionValue(openidPm2, "openidPm");
            if (openidPm2.length() == 0) {
                throw new RespParamError("server data:openid is empty!");
            }
            String secuidPm2 = JSONObjectProtectorUtils.getString(jSONObject3, "sec_uid");
            Intrinsics.checkNotNullExpressionValue(secuidPm2, "secuidPm");
            if (secuidPm2.length() == 0) {
                throw new RespParamError("server data:sec_uid is empty!");
            }
            String userimgPm2 = JSONObjectProtectorUtils.getString(jSONObject3, "user_img");
            Intrinsics.checkNotNullExpressionValue(userimgPm2, "userimgPm");
            if (userimgPm2.length() == 0) {
                throw new RespParamError("server data:user_img is empty!");
            }
            String nicknamePm2 = JSONObjectProtectorUtils.getString(jSONObject3, "nick_name");
            Intrinsics.checkNotNullExpressionValue(nicknamePm2, "nicknamePm");
            if (nicknamePm2.length() == 0) {
                throw new RespParamError("server data:nickname is empty!");
            }
            C2229381C7h c2229381C7h = new C2229381C7h(openidPm2, secuidPm2, userimgPm2, nicknamePm2, jSONObject3);
            c2229351C7e = c2229351C7e;
            C2229351C7e c2229351C7e2 = new C2229351C7e(arrayList, i2, i3, c2229381C7h, jSONObject);
            if (jSONObject.has("self_item")) {
                JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "self_item");
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "json.getJSONObject(\"self_item\")");
                int i4 = JSONObjectProtectorUtils.getInt(jSONObject4, "rank");
                int i5 = JSONObjectProtectorUtils.getInt(jSONObject4, "private_setting");
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject4, "item");
                Intrinsics.checkNotNullExpressionValue(jSONObject5, "json.getJSONObject(\"item\")");
                String datatypePm2 = JSONObjectProtectorUtils.getString(jSONObject5, "data_type");
                String valuePm2 = JSONObjectProtectorUtils.getString(jSONObject5, "value");
                Intrinsics.checkNotNullExpressionValue(valuePm2, "valuePm");
                if (valuePm2.length() == 0) {
                    throw new RespParamError("server data:value is empty!");
                }
                String openidPm3 = JSONObjectProtectorUtils.getString(jSONObject5, "open_id");
                Intrinsics.checkNotNullExpressionValue(openidPm3, "openidPm");
                if (openidPm3.length() == 0) {
                    throw new RespParamError("server data:openid is empty!");
                }
                String secuidPm3 = JSONObjectProtectorUtils.getString(jSONObject5, "sec_uid");
                Intrinsics.checkNotNullExpressionValue(secuidPm3, "secuidPm");
                if (secuidPm3.length() == 0) {
                    throw new RespParamError("server data:sec_uid is empty!");
                }
                String userimgPm3 = JSONObjectProtectorUtils.getString(jSONObject5, "user_img");
                Intrinsics.checkNotNullExpressionValue(userimgPm3, "userimgPm");
                if (userimgPm3.length() == 0) {
                    throw new RespParamError("server data:user_img is empty!");
                }
                String nicknamePm3 = JSONObjectProtectorUtils.getString(jSONObject5, "nick_name");
                Intrinsics.checkNotNullExpressionValue(nicknamePm3, "nicknamePm");
                if (nicknamePm3.length() == 0) {
                    throw new RespParamError("server data:nickname is empty!");
                }
                long j2 = JSONObjectProtectorUtils.getLong(jSONObject5, "utime");
                Intrinsics.checkNotNullExpressionValue(datatypePm2, "datatypePm");
                C2229371C7g c2229371C7g = new C2229371C7g(datatypePm2, valuePm2, openidPm3, secuidPm3, userimgPm3, nicknamePm3, j2, jSONObject5);
                if (jSONObject5.has("priority")) {
                    numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject5, "priority"));
                } else {
                    numValueOf = null;
                }
                c2229371C7g.LJII = numValueOf;
                c2229371C7g.LJIIIIZZ = jSONObject5.optString(MiPushMessage.KEY_EXTRA, null);
                c2229391C7i = new C2229391C7i(i4, i5, c2229371C7g, jSONObject4);
            } else {
                c2229391C7i = null;
            }
            c2229351C7e.LJ = c2229391C7i;
        } else {
            c2229351C7e = null;
        }
        c2229401C7j.LIZ = c2229351C7e;
        return c2229401C7j;
    }
}
