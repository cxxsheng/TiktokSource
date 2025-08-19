package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0okF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489120okF implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) throws JSONException {
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            iBridgeCallback.onFailed("no params found");
            return;
        }
        String strOptString = jSONObject.optString("identifier");
        Intrinsics.checkNotNull(strOptString);
        JSONObject jSONObjectLJ = C167H.LJ(strOptString);
        if (jSONObjectLJ != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("info", jSONObjectLJ);
            jSONObject2.put("id_existed", 1);
            iBridgeCallback.onSuccess(jSONObject2);
            return;
        }
        iBridgeCallback.onFailed("no such identifier");
    }
}
