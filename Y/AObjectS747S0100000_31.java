package Y;

import X.C1516290pS4;
import X.C600502Fs;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AObjectS747S0100000_31 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS747S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public final Object LIZ$0(ReadableMap sourceReadableMap, Class<?> cls) {
        if (sourceReadableMap.hasKey("data") && sourceReadableMap.getDynamic("data").getType() == ReadableType.Map) {
            sourceReadableMap = sourceReadableMap.getMap("data");
        }
        LynxPlatformDataProcessor lynxPlatformDataProcessor = (LynxPlatformDataProcessor) this.l0;
        Intrinsics.checkNotNullExpressionValue(sourceReadableMap, "sourceReadableMap");
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.IDLXBridgeMethod>");
        Map<String, Object> mapTransformPlatformDataToMap = lynxPlatformDataProcessor.transformPlatformDataToMap(sourceReadableMap, cls);
        if (mapTransformPlatformDataToMap == null) {
            return new LinkedHashMap();
        }
        return mapTransformPlatformDataToMap;
    }

    public static final Object invoke$1(AObjectS747S0100000_31 aObjectS747S0100000_31, Object params, Object obj) {
        Class<? extends IDLXBridgeMethod> bridgeClass = (Class) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeClass, "bridgeClass");
        return ((LynxPlatformDataProcessor) aObjectS747S0100000_31.l0).transformMapToPlatformData((Map) params, bridgeClass);
    }

    public static final Object invoke$3(AObjectS747S0100000_31 aObjectS747S0100000_31, Object params, Object obj) {
        Class<? extends IDLXBridgeMethod> bridgeClass = (Class) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeClass, "bridgeClass");
        return ((WebPlatformDataProcessor) aObjectS747S0100000_31.l0).transformMapToPlatformData((Map) params, bridgeClass);
    }

    public static final Object invoke$0(AObjectS747S0100000_31 aObjectS747S0100000_31, Object params, Object obj) {
        Class<?> bridgeClass = (Class) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeClass, "bridgeClass");
        if (params instanceof ReadableMap) {
            return aObjectS747S0100000_31.LIZ$0((ReadableMap) params, bridgeClass);
        }
        if (params instanceof JSONObject) {
            return aObjectS747S0100000_31.LIZ$0(C1516290pS4.LIZIZ(C600502Fs.LIZIZ((JSONObject) params)), bridgeClass);
        }
        return new LinkedHashMap();
    }

    public static final Object invoke$2(AObjectS747S0100000_31 aObjectS747S0100000_31, Object params, Object obj) {
        Class<? extends IDLXBridgeMethod> bridgeClass = (Class) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeClass, "bridgeClass");
        if (params instanceof JSONObject) {
            Map<String, Object> mapTransformPlatformDataToMap = ((WebPlatformDataProcessor) aObjectS747S0100000_31.l0).transformPlatformDataToMap(params, bridgeClass);
            if (mapTransformPlatformDataToMap == null) {
                return new LinkedHashMap();
            }
            return mapTransformPlatformDataToMap;
        }
        return new LinkedHashMap();
    }
}
