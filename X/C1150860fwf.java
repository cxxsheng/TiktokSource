package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150860fwf {
    public static final HashMap<String, Object> LIZ(XReadableMap xReadableMap, String key) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, key, null);
        if (xReadableMapOptMap != null) {
            map = xReadableMapOptMap.toMap();
        } else {
            map = null;
        }
        if (!(map instanceof HashMap) || map == null) {
            return null;
        }
        return (HashMap) map;
    }
}
