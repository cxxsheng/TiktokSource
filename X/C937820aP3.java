package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0aP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937820aP3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, String str, String str2, Long l, int i2, int i3, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put("data_type", str);
        jSONObject.put("update_type", str2);
        JSONObject jSONObject2 = new JSONObject();
        if (l != null) {
            jSONObject2.put("update_time", l.longValue());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("update_size", i2);
        jSONObject3.put("delete_size", i3);
        jSONObject3.put("msg", str3);
        C937090aNs.LIZLLL("ttlive_setting_update_v2", jSONObject, jSONObject2, jSONObject3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode = ");
        sb.append(i);
        sb.append(", dataType = ");
        sb.append(str);
        sb.append(", updateType = ");
        sb.append(str2);
        sb.append(", time = ");
        sb.append(l);
        sb.append(", updateSize = ");
        sb.append(i2);
        sb.append(",  deleteSize = ");
        sb.append(i3);
        sb.append(", msg = ");
        sb.append(str3);
        C937280aOB.LIZLLL("_SLADAR", StringBuilderCache.release(sb));
    }
}
