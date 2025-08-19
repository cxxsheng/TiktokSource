package X;

import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxStorageGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595790NIg {
    public static final Map<String, LynxGroup> LIZ = new ConcurrentHashMap(3);
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();

    public static LynxGroup LIZ(String groupName, boolean z, boolean z2, boolean z3) {
        boolean z4;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        LynxStorageGroup.LynxStorageGroupBuilder lynxStorageGroupBuilder = new LynxStorageGroup.LynxStorageGroupBuilder();
        lynxStorageGroupBuilder.setID(groupName);
        lynxStorageGroupBuilder.setGroupName(groupName);
        if (!z && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        lynxStorageGroupBuilder.setEnableCanvas(z4);
        lynxStorageGroupBuilder.setEnableDynamicV8(z2);
        lynxStorageGroupBuilder.setPreloadJSPaths(null);
        return lynxStorageGroupBuilder.build();
    }

    public static LynxGroup LIZIZ(String groupName, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        if (!z) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C587430MuA.LIZIZ, "不开启shareData,不支持创建白板");
            return LIZ(groupName, z2, z3, z4);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        LynxGroup lynxGroup = (LynxGroup) concurrentHashMap.get(groupName);
        Map<String, Integer> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(groupName);
        if (obj == null) {
            obj = 0;
            linkedHashMap.put(groupName, obj);
        }
        map.put(groupName, Integer.valueOf(((Number) obj).intValue() + 1));
        if (lynxGroup != null) {
            if (lynxGroup.enableCanvas() != z2) {
                return LIZ(groupName, z2, z3, z4);
            }
            return lynxGroup;
        }
        LynxGroup lynxGroupLIZ = LIZ(groupName, z2, z3, z4);
        if (lynxGroupLIZ != null) {
            concurrentHashMap.put(groupName, lynxGroupLIZ);
            return lynxGroupLIZ;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZIZ(C587430MuA.LIZIZ, "白板LynxGroup创建失败");
        return null;
    }
}
