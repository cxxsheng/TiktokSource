package X;

import com.lynx.tasm.LynxGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595800NIh {
    public static final Map<String, LynxGroup> LIZ = new ConcurrentHashMap(3);
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();

    public static LynxGroup LIZ(String str, boolean z, boolean z2, Boolean bool) {
        if (bool == null) {
            LynxGroup lynxGroupCreate = LynxGroup.Create(str, (String[]) null, false, z, z2);
            Intrinsics.checkExpressionValueIsNotNull(lynxGroupCreate, "LynxGroup.Create(groupNa…leCanvas,enableDynamicV8)");
            return lynxGroupCreate;
        }
        LynxGroup lynxGroupCreate2 = LynxGroup.Create(str, (String[]) null, false, z, z2, bool.booleanValue());
        Intrinsics.checkExpressionValueIsNotNull(lynxGroupCreate2, "LynxGroup.Create(groupNa…enableCanvasOptimization)");
        return lynxGroupCreate2;
    }

    public static LynxGroup LIZIZ(Boolean bool, String str, boolean z, boolean z2, boolean z3) {
        if (!z) {
            return LIZ(str, z2, z3, bool);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        LynxGroup lynxGroup = (LynxGroup) concurrentHashMap.get(str);
        Map<String, Integer> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = 0;
            linkedHashMap.put(str, obj);
        }
        map.put(str, Integer.valueOf(((Number) obj).intValue() + 1));
        if (lynxGroup != null) {
            if (lynxGroup.enableCanvas() != z2) {
                return LIZ(str, z2, z3, bool);
            }
            return lynxGroup;
        }
        LynxGroup lynxGroupLIZ = LIZ(str, z2, z3, bool);
        concurrentHashMap.put(str, lynxGroupLIZ);
        return lynxGroupLIZ;
    }
}
