package X;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.apt.APTNodeType;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326770Cki extends C0CSK {
    public final JSONObject LIZIZ = null;

    public C326770Cki() throws JSONException {
        APTNodeType.ENTER_PAGE.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("entrance_info", (Object) null);
        jSONObject.put("page_name", "");
        jSONObject.put("query_info", (Object) null);
        KtSafeMethodExtensionKt.safePut(jSONObject, "btm_chain", null);
        KtSafeMethodExtensionKt.safePut(jSONObject, "origin_schema", null);
    }
}
