package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0905, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0905 {
    public final JSONObject LIZ = new JSONObject();

    public final void LIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.putOpt(key, obj);
    }

    public final void LIZIZ(String key, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.putOpt(key, str);
    }
}
