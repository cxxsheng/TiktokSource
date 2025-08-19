package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015440cQF {
    public final JSONObject LIZ = new JSONObject();

    public final void LIZ(Object error, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ.put(key, error.toString());
    }
}
