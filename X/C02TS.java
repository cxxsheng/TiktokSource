package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02TS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TS {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Object LIZ(int i, List list, Map map) {
        if (list != null && !list.isEmpty()) {
            if (i >= list.size()) {
                return null;
            }
            String str = (String) list.get(i);
            Object obj = map;
            if (str.length() != 0) {
                if (map != null) {
                    obj = map.get(str);
                } else {
                    obj = null;
                }
            }
            if (i == list.size() - 1) {
                if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
                    return null;
                }
                return obj;
            }
            if (obj == null || !(obj instanceof Map)) {
                return null;
            }
            return LIZ(i + 1, list, (Map) obj);
        }
        return map;
    }
}
