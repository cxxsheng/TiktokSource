package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682419md {
    public final C21682719mg LIZ;
    public final C21682719mg LIZIZ;
    public final C21682719mg LIZJ;

    public C21682419md(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("P0");
        this.LIZ = new C21682719mg(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("P1");
        this.LIZIZ = new C21682719mg(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = json.optJSONObject("P2");
        this.LIZJ = new C21682719mg(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
    }
}
