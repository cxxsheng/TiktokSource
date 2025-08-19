package X;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795330wi8 {
    public final String LIZ;
    public final ArrayList<String> LIZIZ;
    public final ArrayList<String> LIZJ;

    public /* synthetic */ C1795330wi8(JSONObject jSONObject) {
        this(jSONObject, "no-referrer");
    }

    public C1795330wi8(JSONObject jSONObject, String defaultPolicy) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        Intrinsics.checkNotNullParameter(defaultPolicy, "defaultPolicy");
        if (jSONObject != null && (strOptString = jSONObject.optString("policy")) != null) {
            defaultPolicy = strOptString;
        }
        this.LIZ = defaultPolicy;
        JsonUtils.Companion companion = JsonUtils.Companion;
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("urlList");
        } else {
            jSONArrayOptJSONArray = null;
        }
        this.LIZIZ = companion.jsonArray2List(jSONArrayOptJSONArray, true);
        this.LIZJ = companion.jsonArray2List(jSONObject != null ? jSONObject.optJSONArray("domainList") : null, true);
    }
}
