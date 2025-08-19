package X;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20928016oF {
    public static final JSONObject LIZ(C20928516oK c20928516oK) {
        String string;
        Intrinsics.checkNotNullParameter(c20928516oK, "<this>");
        JsonObject jsonObject = c20928516oK.LIZIZ;
        if (jsonObject != null && (string = jsonObject.toString()) != null) {
            return new JSONObject(string);
        }
        return null;
    }
}
