package X;

import org.json.JSONObject;

/* renamed from: X.0g7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157470g7K extends AbstractC1152860fzt<InterfaceC1157480g7L> implements InterfaceC1157480g7L {
    public static final C1157470g7K b = new C1157470g7K();

    @Override // X.AbstractC1152860fzt
    public final String LJ() {
        return "com.bytedance.ug.sdk.luckycat.lynx.LynxJavaOnlyEntryConverterImpl";
    }

    @Override // X.InterfaceC1157480g7L
    public final Object jsonObjectToJavaOnlyMap(JSONObject jSONObject) {
        Object objJsonObjectToJavaOnlyMap;
        InterfaceC1157480g7L interfaceC1157480g7LLIZ = LIZ();
        if (interfaceC1157480g7LLIZ != null && (objJsonObjectToJavaOnlyMap = interfaceC1157480g7LLIZ.jsonObjectToJavaOnlyMap(jSONObject)) != null) {
            return objJsonObjectToJavaOnlyMap;
        }
        return null;
    }
}
