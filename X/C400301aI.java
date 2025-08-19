package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C400301aI {
    @JvmStatic
    public static int LIZ(Boolean bool) {
        if (bool == null) {
            return -1;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        return 0;
    }

    @JvmStatic
    public static String LIZIZ(JSONObject jSONObject) {
        Iterator<String> itKeys;
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            itKeys = null;
        }
        StringBuilder sb = new StringBuilder();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                sb.append(next);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(objOpt);
                sb.append(", ");
            }
        }
        if (jSONObject == null) {
            return "jsonNull";
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
