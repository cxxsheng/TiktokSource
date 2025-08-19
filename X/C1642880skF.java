package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0skF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642880skF {
    public final JSONObject LIZ;

    public C1642880skF(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
    }

    public final void LIZ(String key, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C946760adT.LIZIZ(this.LIZ, key, value);
    }
}
