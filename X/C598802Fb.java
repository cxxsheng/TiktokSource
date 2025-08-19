package X;

import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C598802Fb {
    public static volatile boolean LIZ;
    public static volatile JSONObject LIZIZ;

    @JvmStatic
    public static final boolean LIZ(Object obj, Object obj2) {
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            JSONObject obj1 = (JSONObject) obj;
            JSONObject obj22 = (JSONObject) obj2;
            Intrinsics.checkNotNullParameter(obj1, "obj1");
            Intrinsics.checkNotNullParameter(obj22, "obj2");
            if (obj1.length() == obj22.length()) {
                Iterator<String> itKeys = obj1.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "obj1.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = obj1.opt(next);
                    Intrinsics.checkNotNull(objOpt);
                    if (!LIZ(objOpt, obj22.opt(next))) {
                    }
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
            JSONArray arr1 = (JSONArray) obj;
            JSONArray arr2 = (JSONArray) obj2;
            Intrinsics.checkNotNullParameter(arr1, "arr1");
            Intrinsics.checkNotNullParameter(arr2, "arr2");
            if (arr1.length() != arr2.length()) {
                return false;
            }
            int length = arr1.length();
            for (int i = 0; i < length; i++) {
                if (!LIZ(arr1.opt(i), arr2.opt(i))) {
                    return false;
                }
            }
            return true;
        }
        return Intrinsics.areEqual(obj, obj2);
    }
}
