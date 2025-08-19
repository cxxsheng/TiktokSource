package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230201CAl {
    @JvmStatic
    public static C2230221CAn LIZ(JSONObject json) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        C2230221CAn c2230221CAn = new C2230221CAn(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
        C2230191CAk c2230191CAk = null;
        C2230211CAm c2230211CAm = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            C2230191CAk c2230191CAk2 = new C2230191CAk(jSONObject);
            c2230191CAk2.LIZ = jSONObject.optString("room_url", null);
            c2230191CAk2.LIZIZ = jSONObject.optString("preview_url", null);
            if (jSONObject.has("is_living")) {
                lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "is_living"));
            } else {
                lValueOf = null;
            }
            c2230191CAk2.LIZJ = lValueOf;
            if (jSONObject.has("room_info")) {
                final JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "room_info");
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"room_info\")");
                new Object(jSONObject2) { // from class: X.1CAo
                    public static final /* synthetic */ int LIZ = 0;

                    {
                        Intrinsics.checkNotNullParameter(jSONObject2, "_rawJson_");
                    }
                };
                if (jSONObject2.has("room_type")) {
                    JSONObjectProtectorUtils.getLong(jSONObject2, "room_type");
                }
                jSONObject2.optString("cover_url", null);
                jSONObject2.optString(MiPushMessage.KEY_TITLE, null);
                if (jSONObject2.has("status")) {
                    JSONObjectProtectorUtils.getLong(jSONObject2, "status");
                }
            }
            if (jSONObject.has("anchor_info")) {
                JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "anchor_info");
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"anchor_info\")");
                C2230211CAm c2230211CAm2 = new C2230211CAm(jSONObject3);
                c2230211CAm2.LIZ = jSONObject3.optString("avatar_url", null);
                c2230211CAm2.LIZIZ = jSONObject3.optString("nick_name", null);
                c2230211CAm2.LIZJ = jSONObject3.optString("anchor_uid", null);
                c2230211CAm2.LIZLLL = jSONObject3.optString("anchor_profile_url", null);
                c2230211CAm = c2230211CAm2;
            }
            c2230191CAk2.LIZLLL = c2230211CAm;
            c2230191CAk = c2230191CAk2;
        }
        c2230221CAn.LIZIZ = c2230191CAk;
        return c2230221CAn;
    }
}
