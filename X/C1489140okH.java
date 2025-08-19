package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0okH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489140okH implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) throws JSONException {
        JSONArray jSONArrayNames;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            iBridgeCallback.onFailed("no params found");
            return;
        }
        String strOptString = jSONObject.optString("identifier");
        if (strOptString != null && strOptString.length() != 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
            if (jSONObjectOptJSONObject != null && (jSONArrayNames = jSONObjectOptJSONObject.names()) != null) {
                HashMap map2 = new HashMap();
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    String strOptString2 = jSONArrayNames.optString(i);
                    map2.put(strOptString2, jSONObjectOptJSONObject.optString(strOptString2));
                }
                boolean zLJII = C167H.LJII(strOptString, map2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id_existed", zLJII ? 1 : 0);
                iBridgeCallback.onSuccess(jSONObject2);
                return;
            }
            iBridgeCallback.onFailed("no valid values");
            return;
        }
        iBridgeCallback.onFailed("no input key");
    }
}
