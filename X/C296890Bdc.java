package X;

import android.content.SharedPreferences;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296890Bdc extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final String a = "live_share_js_kv_methods";

    public final JSONObject LJIIIIZZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        return jSONObject;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext context) throws JSONException {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("key");
        if (strOptString != null && strOptString.length() != 0) {
            int iOptInt = params.optInt("action");
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    if (iOptInt != 3) {
                        return LJIIIIZZ(0);
                    }
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context.getContext(), this.a, 0).edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                    editorEdit.remove(strOptString).commit();
                    return LJIIIIZZ(1);
                }
                JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(1);
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getContext(), this.a, 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                jSONObjectLJIIIIZZ.put("value", sharedPreferences.getString(strOptString, ""));
                return jSONObjectLJIIIIZZ;
            }
            String strOptString2 = params.optString("value");
            SharedPreferences.Editor editorEdit2 = KevaSpAopHook.getSharedPreferences(context.getContext(), this.a, 0).edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit2, "edit(...)");
            editorEdit2.putString(strOptString, strOptString2).commit();
            return LJIIIIZZ(1);
        }
        return LJIIIIZZ(0);
    }
}
