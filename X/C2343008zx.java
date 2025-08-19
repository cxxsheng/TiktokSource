package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.08zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2343008zx {
    public JSONObject LIZ;
    public JSONObject LIZIZ;

    public final void LIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ == null) {
            this.LIZ = new JSONObject();
        }
        JSONObject jSONObject = this.LIZ;
        if (jSONObject != null) {
            jSONObject.put(key, obj);
        }
    }

    public final void LIZIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZIZ == null) {
            this.LIZIZ = new JSONObject();
        }
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null) {
            jSONObject.put(key, obj);
        }
    }
}
