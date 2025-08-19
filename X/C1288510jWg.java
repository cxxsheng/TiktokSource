package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288510jWg implements InterfaceC1288550jWk {
    public final InterfaceC1288550jWk LIZ;
    public final InterfaceC1288560jWl LIZIZ;
    public final JSONArray LIZJ;
    public final JSONArray LIZLLL;

    public C1288510jWg(InterfaceC1288550jWk interfaceC1288550jWk, C1288540jWj c1288540jWj, JSONArray jSONArray, JSONArray jSONArray2) {
        this.LIZ = interfaceC1288550jWk;
        this.LIZIZ = c1288540jWj;
        this.LIZJ = jSONArray;
        this.LIZLLL = jSONArray2;
    }

    @Override // X.InterfaceC1288550jWk
    public final void LIZIZ(long j, String str, String str2, String str3) throws JSONException {
        if (!LIZJ(str, str2, str3, this.LIZJ)) {
            this.LIZIZ.onEventV3("ad_event_duplicated_monitor", new JSONObject().put("category", str).put("tag", str2).put("label", str3));
            InterfaceC1288550jWk interfaceC1288550jWk = this.LIZ;
            if (interfaceC1288550jWk != null) {
                interfaceC1288550jWk.LIZIZ(j, str, str2, str3);
            }
        }
    }

    public static boolean LIZJ(String str, String str2, String str3, JSONArray jSONArray) throws JSONException {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2.length() >= 3 && ((Intrinsics.areEqual(str, jSONArray2.get(0)) || Intrinsics.areEqual(jSONArray2.get(0), "*")) && ((Intrinsics.areEqual(str2, jSONArray2.get(1)) || Intrinsics.areEqual(jSONArray2.get(1), "*")) && (Intrinsics.areEqual(str3, jSONArray2.get(2)) || Intrinsics.areEqual(jSONArray2.get(2), "*"))))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1288550jWk
    public final void LIZ(int i, long j, String str, String str2, String str3, JSONObject jSONObject) {
        if (!LIZJ(str, str2, str3, this.LIZLLL)) {
            if (jSONObject.has("is_ad_event")) {
                jSONObject.remove("is_ad_event");
            }
            this.LIZIZ.onEventV3("ad_event_monitor", jSONObject);
            InterfaceC1288550jWk interfaceC1288550jWk = this.LIZ;
            if (interfaceC1288550jWk != null) {
                interfaceC1288550jWk.LIZ(i, j, str, str2, str3, jSONObject);
            }
        }
    }
}
