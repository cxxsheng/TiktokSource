package X;

import com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ajV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950500ajV {
    public static final WebPlatformDataProcessor LIZ = new WebPlatformDataProcessor();

    public static final Map<String, Object> LIZ(Class<? extends IDLXBridgeMethod> clazz, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> mapTransformPlatformDataToMap = LIZ.transformPlatformDataToMap(clazz, new JSONObject(params));
        if (mapTransformPlatformDataToMap == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapTransformPlatformDataToMap;
    }
}
