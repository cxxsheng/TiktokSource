package X;

import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.base.runtime.model.SettingValueType;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cTB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017260cTB extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "x.getSettings";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        IHostContextDepend iHostContextDepend;
        List<C648402Yd> settings;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("keys");
        if (jSONArrayOptJSONArray == null) {
            iReturn.onFailed(0, "params is error");
            return;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
            String strOptString = jSONObject.optString("key");
            jSONObject.optString("biz");
            String strOptString2 = jSONObject.optString("type");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() != 0) {
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() != 0) {
                    SettingValueType.Companion.getClass();
                    SettingValueType settingValueTypeLIZ = C648202Yb.LIZ(strOptString2);
                    if (strOptString.length() > 0 && settingValueTypeLIZ != SettingValueType.UNSUPPORTED) {
                        arrayList.add(new C648302Yc(strOptString, settingValueTypeLIZ));
                        linkedHashSet.add(strOptString);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            iReturn.onFailed(0, "empty key or unsupported key type in params");
            return;
        }
        if (linkedHashSet.size() < arrayList.size()) {
            iReturn.onFailed(0, "duplicate keys in params");
            return;
        }
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (iHostContextDepend = instance.LJ) != null && (settings = iHostContextDepend.getSettings(arrayList)) != null) {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            for (C648402Yd c648402Yd : settings) {
                jSONObject3.put(c648402Yd.LIZ, c648402Yd.LIZIZ);
            }
            jSONObject2.put("settings", jSONObject3);
            iReturn.onSuccess(jSONObject2);
            return;
        }
        iReturn.onFailed(0, "getSettings not implemented in host");
    }
}
