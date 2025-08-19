package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0Va2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804270Va2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3, long j, String str4, String str5, int i) {
        if ((i & 2) != 0) {
            str2 = "{}";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_sdk_jsb_invoke{");
        sb.append(str);
        sb.append("} fail,duration:");
        sb.append(j);
        sb.append(',');
        sb.append("params:");
        sb.append(str2);
        sb.append(",fail_info:");
        sb.append(str3);
        C0VYC.LIZ("account-jsb", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", str);
        jSONObject.put("params", str2);
        jSONObject.put("duration", j);
        jSONObject.put("status", "fail");
        jSONObject.put("fail_info", str3);
        if (str4 != null) {
            jSONObject.put("extra_0", str4);
        }
        if (str5 != null) {
            jSONObject.put("extra_1", str5);
        }
        C804750Vao.LIZ("account_sdk_jsb_invoke", jSONObject);
    }

    public static void LIZIZ(String str, String str2, String str3, long j, String str4, String str5, int i) {
        if ((i & 2) != 0) {
            str2 = "{}";
        }
        if ((i & 4) != 0) {
            str3 = "{}";
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_sdk_jsb_invoke{");
        sb.append(str);
        sb.append("} success,duration:");
        sb.append(j);
        sb.append(',');
        sb.append("params:");
        sb.append(str2);
        sb.append(",response:");
        sb.append(str3);
        C0VYC.LIZ("account-jsb", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", str);
        jSONObject.put("params", str2);
        jSONObject.put("response", str3);
        jSONObject.put("duration", j);
        jSONObject.put("status", "success");
        if (str4 != null) {
            jSONObject.put("extra_0", str4);
        }
        if (str5 != null) {
            jSONObject.put("extra_1", str5);
        }
        C804750Vao.LIZ("account_sdk_jsb_invoke", jSONObject);
    }
}
