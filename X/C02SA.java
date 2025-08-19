package X;

import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02SA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02SA {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        long length = 2;
        boolean z = true;
        while (itKeys.hasNext()) {
            if (!z) {
                length++;
            }
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            next.toString();
            Intrinsics.checkExpressionValueIsNotNull(next.getBytes(Charsets.UTF_8), "(this as java.lang.String).getBytes(charset)");
            length = length + r1.length + 2 + 1 + LIZIZ(objOpt);
            z = false;
        }
        return length;
    }

    public static long LIZIZ(Object obj) {
        long jLIZIZ = 2;
        if (obj instanceof String) {
            String str = (String) obj;
            Charset charset = Charsets.UTF_8;
            if (str != null) {
                Intrinsics.checkExpressionValueIsNotNull(str.getBytes(charset), "(this as java.lang.String).getBytes(charset)");
                return r0.length + 2;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        if (obj instanceof Number) {
            String string = obj.toString();
            Charset charset2 = Charsets.UTF_8;
            if (string != null) {
                Intrinsics.checkExpressionValueIsNotNull(string.getBytes(charset2), "(this as java.lang.String).getBytes(charset)");
                return r0.length;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 6L;
            }
            return 7L;
        }
        if (obj instanceof JSONObject) {
            return LIZ((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    jLIZIZ++;
                }
                jLIZIZ += LIZIZ(jSONArray.get(i));
            }
            return jLIZIZ;
        }
        return 4L;
    }
}
