package X;

import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxStorageGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595810NIi {
    public static final Object LIZ = new Object();
    public static final Map<String, LynxGroup> LIZIZ = new LinkedHashMap();
    public static final Map<String, Integer> LIZJ = new LinkedHashMap();

    public static void LIZ(String str) {
        int iIntValue;
        Map<String, Integer> map = LIZJ;
        Integer num = (Integer) ((LinkedHashMap) map).get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(str, Integer.valueOf(iIntValue + 1));
    }

    public static void LJFF(String str) {
        LynxStorageGroup lynxStorageGroup;
        synchronized (LIZ) {
            if (str.length() == 0) {
                return;
            }
            Map<String, Integer> map = LIZJ;
            Integer num = (Integer) ((LinkedHashMap) map).get(str);
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    LynxGroup lynxGroupRemove = LIZIZ.remove(str);
                    if ((lynxGroupRemove instanceof LynxStorageGroup) && (lynxStorageGroup = (LynxStorageGroup) lynxGroupRemove) != null) {
                        lynxStorageGroup.destroy();
                    }
                    map.remove(str);
                } else {
                    map.put(str, Integer.valueOf(iIntValue - 1));
                }
            }
        }
    }

    public static LynxGroup LIZJ(String groupName, boolean z, boolean z2, String[] strArr) {
        LynxGroup lynxGroup;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        synchronized (LIZ) {
            LIZ(groupName);
            Map<String, LynxGroup> map = LIZIZ;
            lynxGroup = (LynxGroup) ((LinkedHashMap) map).get(groupName);
            if (lynxGroup == null) {
                lynxGroup = LynxGroup.Create(groupName, strArr, false, z, z2);
                Intrinsics.checkNotNullExpressionValue(lynxGroup, "lynxGroup");
                map.put(groupName, lynxGroup);
            }
        }
        return lynxGroup;
    }

    public static LynxGroup LIZIZ(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4) {
        boolean z5;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        boolean z6 = true;
        if (z) {
            if (!z2 && !z4) {
                z5 = false;
            } else {
                z5 = true;
            }
            LynxGroup lynxGroupCreate = LynxGroup.Create(groupName, groupName, strArr, false, z5, z3);
            Intrinsics.checkNotNullExpressionValue(lynxGroupCreate, "{\n            LynxGroup.…8\n            )\n        }");
            return lynxGroupCreate;
        }
        if (!z2 && !z4) {
            z6 = false;
        }
        LynxGroup lynxGroupCreate2 = LynxGroup.Create(groupName, strArr, false, z6, z3);
        Intrinsics.checkNotNullExpressionValue(lynxGroupCreate2, "{\n            LynxGroup.…8\n            )\n        }");
        return lynxGroupCreate2;
    }

    public static LynxGroup LIZLLL(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4) {
        LynxGroup lynxGroup;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        synchronized (LIZ) {
            LIZ(groupName);
            Map<String, LynxGroup> map = LIZIZ;
            lynxGroup = (LynxGroup) ((LinkedHashMap) map).get(groupName);
            if (lynxGroup == null) {
                if (z4) {
                    LynxStorageGroup.LynxStorageGroupBuilder lynxStorageGroupBuilder = new LynxStorageGroup.LynxStorageGroupBuilder();
                    lynxStorageGroupBuilder.setGroupName(groupName);
                    lynxStorageGroupBuilder.setID(groupName);
                    lynxStorageGroupBuilder.setPreloadJSPaths(strArr);
                    boolean z5 = false;
                    lynxStorageGroupBuilder.setUseProviderJsEnv(false);
                    if (z || z3) {
                        z5 = true;
                    }
                    lynxStorageGroupBuilder.setEnableCanvas(z5);
                    lynxStorageGroupBuilder.setEnableDynamicV8(z2);
                    lynxGroup = lynxStorageGroupBuilder.build();
                } else {
                    lynxGroup = LynxGroup.Create(groupName, strArr, false, z, z2, z3);
                }
                Intrinsics.checkNotNullExpressionValue(lynxGroup, "lynxGroup");
                map.put(groupName, lynxGroup);
            }
        }
        return lynxGroup;
    }
}
