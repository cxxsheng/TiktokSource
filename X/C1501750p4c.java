package X;

import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0p4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501750p4c extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "appInfo";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) C1505450pAa.LIZ(params.optString("permissionGroup"))).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("app_skin", SkinHelper.getSkinType());
        jSONObject.put("appTheme", TiktokSkinHelper.currentSkinName());
        jSONObject.put("code", 1);
        iReturn.onRawSuccess(jSONObject);
    }
}
