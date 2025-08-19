package X;

import com.bytedance.android.ec.core.utils.StringUtilsKt;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0CmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327890CmW {
    public static C327900CmX LIZ(Map map) {
        Object obj;
        String str;
        Map mapEmptyMap;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("event_name");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
        if (strTakeIfNotEmpty == null) {
            return null;
        }
        if (map != null) {
            obj2 = map.get("event_params");
        }
        if (!(obj2 instanceof Map) || (mapEmptyMap = (Map) obj2) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return new C327900CmX(strTakeIfNotEmpty, mapEmptyMap);
    }
}
