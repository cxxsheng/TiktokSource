package X;

import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C376201Rl {
    public final boolean LIZ;
    public final Map<String, Map<String, Boolean>> LIZIZ = new LinkedHashMap();

    public C376201Rl() {
        boolean zBooleanValue;
        Boolean bool;
        boolean zBooleanValue2;
        Boolean bool2;
        Boolean bool3;
        this.LIZ = true;
        Map<String, Object> nestedScrollV2EnableByScene = AwemeDitoSettings.LIZ().getNestedScrollV2EnableByScene();
        if (nestedScrollV2EnableByScene != null) {
            for (Map.Entry<String, Object> entry : nestedScrollV2EnableByScene.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (Intrinsics.areEqual(key, "default")) {
                    Object value2 = entry.getValue();
                    if ((value2 instanceof Boolean) && (bool = (Boolean) value2) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    this.LIZ = zBooleanValue;
                } else if (value instanceof Map) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : ((Map) value).entrySet()) {
                        Object key2 = entry2.getKey();
                        Object value3 = entry2.getValue();
                        if (Intrinsics.areEqual(key2, "default")) {
                            if ((value3 instanceof Boolean) && (bool2 = (Boolean) value3) != null) {
                                zBooleanValue2 = bool2.booleanValue();
                            } else {
                                zBooleanValue2 = this.LIZ;
                            }
                            linkedHashMap.put("default", Boolean.valueOf(zBooleanValue2));
                        } else if ((key2 instanceof String) && (value3 instanceof Boolean) && (bool3 = (Boolean) value3) != null) {
                            linkedHashMap.put(key2, Boolean.valueOf(bool3.booleanValue()));
                        }
                    }
                    this.LIZIZ.put(key, linkedHashMap);
                }
            }
        }
    }
}
