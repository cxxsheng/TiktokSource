package X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C493901pO {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null || obj.getClass() != obj2.getClass()) {
            return false;
        }
        if (obj instanceof List) {
            List obj1 = (List) obj;
            List obj22 = (List) obj2;
            Intrinsics.checkNotNullParameter(obj1, "obj1");
            Intrinsics.checkNotNullParameter(obj22, "obj2");
            if (obj1.size() == obj22.size()) {
                for (Object obj3 : obj1) {
                    Iterator it = obj22.iterator();
                    while (it.hasNext()) {
                        if (LIZ(obj3, it.next())) {
                            break;
                        }
                    }
                }
                return true;
            }
        } else if (obj instanceof Map) {
            Map obj12 = (Map) obj;
            Map obj23 = (Map) obj2;
            Intrinsics.checkNotNullParameter(obj12, "obj1");
            Intrinsics.checkNotNullParameter(obj23, "obj2");
            if (obj12.size() == obj23.size()) {
                for (Map.Entry entry : obj12.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (!obj23.containsKey(key) || !LIZ(value, obj23.get(key))) {
                    }
                }
                return true;
            }
        } else if (obj instanceof Pair) {
            Pair obj13 = (Pair) obj;
            Pair obj24 = (Pair) obj2;
            Intrinsics.checkNotNullParameter(obj13, "obj1");
            Intrinsics.checkNotNullParameter(obj24, "obj2");
            if (LIZ(obj13.getFirst(), obj24.getFirst()) && LIZ(obj13.getSecond(), obj24.getSecond())) {
                return true;
            }
        } else if (obj instanceof JSONObject) {
            JSONObject obj14 = (JSONObject) obj;
            JSONObject obj25 = (JSONObject) obj2;
            Intrinsics.checkNotNullParameter(obj14, "obj1");
            Intrinsics.checkNotNullParameter(obj25, "obj2");
            if (obj14.length() == obj25.length()) {
                Iterator<String> itKeys = obj14.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (obj25.has(next)) {
                        if (!LIZ(obj14.get(next), obj25.get(next))) {
                        }
                    }
                }
                return true;
            }
        } else if (Intrinsics.areEqual(obj, obj2) || Intrinsics.areEqual(obj.toString(), obj2.toString())) {
            return true;
        }
        return false;
    }
}
