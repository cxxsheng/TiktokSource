package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.08zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2342908zw {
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
