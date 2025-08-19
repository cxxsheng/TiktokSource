package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* renamed from: X.1Bql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221761Bql {
    public String LIZ = "";
    public String LIZIZ = "";

    public static C2221761Bql LIZ(String str) throws Exception {
        C2221761Bql c2221761Bql = new C2221761Bql();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("retcode", "");
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            if (strOptString.equals("20000000") && jSONObject2 != null) {
                c2221761Bql.LIZ = jSONObject2.optString("aid", "");
                c2221761Bql.LIZIZ = jSONObject2.optString("sub", "");
                return c2221761Bql;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error： ");
            sb.append(strOptString);
            sb.append(" msg:");
            sb.append(jSONObject.optString("msg", ""));
            throw new Exception(StringBuilderCache.release(sb));
        } catch (Exception e) {
            throw e;
        }
    }
}
