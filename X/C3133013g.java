package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("bind_phone_http_interceptor_path")
/* renamed from: X.013g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3133013g {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, String> LIZ;
    public static final Map<String, String> LIZIZ;

    static {
        Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LIZ = mapEmptyMap;
        Map<String, String> mapEmptyMap2 = (Map) ABManager.getInstance().getValueSafely(true, "bind_phone_http_interceptor_path", 31744, Map.class, mapEmptyMap);
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        LIZIZ = mapEmptyMap2;
    }
}
