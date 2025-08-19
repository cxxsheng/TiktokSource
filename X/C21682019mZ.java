package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682019mZ {
    public final C21682519me LIZ;
    public final C21682419md LIZIZ;

    public C21682019mZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = new C21682519me(json.optJSONArray("config_ids"), json.optInt("version", 0));
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("config");
        this.LIZIZ = new C21682419md(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
    }
}
