package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.ALambdaS185S0101000_41;
import kotlin.jvm.internal.ALambdaS40S1201000_41;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14SY, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SY {
    public final IYaTaInstance LIZ;

    public C14SY(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    public static boolean LIZ(int i, List list, Map map, Map map2) {
        boolean z;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YaTaLog.INSTANCE.d("uplink_ComposeYataParamStep", new ALambdaS185S0101000_41(i, list, 0));
            return false;
        }
        if (i >= list.size()) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS185S0101000_41 aLambdaS185S0101000_41 = new ALambdaS185S0101000_41(i, list, 1);
            yaTaLog.getClass();
            YaTaLog.LIZJ("uplink_ComposeYataParamStep", aLambdaS185S0101000_41);
            return false;
        }
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Object obj = map.get(str);
            if (i == list.size() - 1) {
                if (map.containsKey(str)) {
                    map2.put(str, obj);
                    YaTaLog.INSTANCE.d("uplink_ComposeYataParamStep", new ALambdaS40S1201000_41(i, list, str, obj, 0));
                    return true;
                }
                YaTaLog.INSTANCE.d("uplink_ComposeYataParamStep", new ALambdaS40S1201000_41(i, list, str, obj, 1));
                return true;
            }
            boolean z2 = obj instanceof Map;
            Object obj2 = null;
            if (z2 && obj != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!z2) {
                    obj = null;
                }
                if (LIZ(i + 1, list, (Map) obj, linkedHashMap)) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
                    if (linkedHashMap2.get(str) == null) {
                        map2.put(str, new LinkedHashMap());
                    }
                    Object obj3 = linkedHashMap2.get(str);
                    if (TypeIntrinsics.isMutableMap(obj3)) {
                        obj2 = obj3;
                    }
                    Map map3 = (Map) obj2;
                    if (map3 != null) {
                        C512901sS.LIZ(map3, linkedHashMap);
                    }
                    YaTaLog.INSTANCE.d("uplink_ComposeYataParamStep", new ALambdaS185S0101000_41(i, list, 3));
                    return true;
                }
                YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
                ALambdaS185S0101000_41 aLambdaS185S0101000_412 = new ALambdaS185S0101000_41(i, list, 4);
                yaTaLog2.getClass();
                YaTaLog.LIZJ("uplink_ComposeYataParamStep", aLambdaS185S0101000_412);
                return false;
            }
            YaTaLog yaTaLog3 = YaTaLog.INSTANCE;
            ALambdaS129S0201000_41 aLambdaS129S0201000_41 = new ALambdaS129S0201000_41(i, list, obj, 0);
            yaTaLog3.getClass();
            YaTaLog.LIZJ("uplink_ComposeYataParamStep", aLambdaS129S0201000_41);
            return false;
        }
        YaTaLog yaTaLog4 = YaTaLog.INSTANCE;
        ALambdaS185S0101000_41 aLambdaS185S0101000_413 = new ALambdaS185S0101000_41(i, list, 2);
        yaTaLog4.getClass();
        YaTaLog.LIZJ("uplink_ComposeYataParamStep", aLambdaS185S0101000_413);
        return LIZ(i + 1, list, map, map2);
    }
}
