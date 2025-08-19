package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OKC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OKC {
    public static int LIZIZ(C0OJO c0ojo) {
        Map map;
        Map map2;
        Double d;
        Intrinsics.checkNotNullParameter(c0ojo, "<this>");
        Object obj = c0ojo.LIZ.get("etag_data");
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map == null) {
            return 0;
        }
        Object obj2 = map.get("etag_raw_data");
        if (!(obj2 instanceof Map) || (map2 = (Map) obj2) == null) {
            return 0;
        }
        Object obj3 = map2.get("width");
        if (!(obj3 instanceof Double) || (d = (Double) obj3) == null) {
            return 0;
        }
        return (int) d.doubleValue();
    }

    public static String LIZ(C0OJO c0ojo) {
        Map map;
        Map map2;
        Map map3;
        String str;
        Intrinsics.checkNotNullParameter(c0ojo, "<this>");
        Object obj = c0ojo.LIZ.get("etag_data");
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (map == null) {
            return "";
        }
        Object obj2 = map.get("etag_raw_data");
        if (!(obj2 instanceof Map) || (map2 = (Map) obj2) == null) {
            return "";
        }
        Object obj3 = map2.get("fields");
        if (!(obj3 instanceof Map) || (map3 = (Map) obj3) == null) {
            return "";
        }
        Object obj4 = map3.get("tag_name");
        if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
            return "";
        }
        return str;
    }
}
