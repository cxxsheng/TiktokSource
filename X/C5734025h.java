package X;

import android.net.Uri;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5734025h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri uri, JsonObject jsonObject) {
        String queryParameter;
        Iterator it = new HashSet(jsonObject.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                if (jsonPrimitive.isString() && Intrinsics.areEqual(jsonPrimitive.getAsString(), "$from_schema$")) {
                    if (uri == null || (queryParameter = uri.getQueryParameter(str)) == null) {
                        queryParameter = "";
                    }
                    jsonObject.addProperty(str, queryParameter);
                }
            }
            if (jsonElement instanceof JsonObject) {
                LIZ(uri, (JsonObject) jsonElement);
            }
        }
    }
}
