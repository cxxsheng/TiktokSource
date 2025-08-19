package X;

import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626802Pv {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (raw.length() == 0) {
            return new HashMap();
        }
        return LIZIZ(new JSONObject(URLDecoder.decode(raw, "utf-8")));
    }

    public static HashMap LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }
}
