package X;

import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0E3W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3W {
    public static final List LIZ(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Object objLIZIZ = null;
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map != null) {
                    objLIZIZ = LIZIZ(i, map);
                }
                arrayList.add(objLIZIZ);
            } else if (obj instanceof List) {
                List list2 = (List) obj;
                if (list2 != null) {
                    objLIZIZ = LIZ(i, list2);
                }
                arrayList.add(objLIZIZ);
            } else if (obj instanceof C0E3X) {
                arrayList.add(((C0E3X) obj).LIZJ(i));
            } else {
                if (obj != null && !(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean)) {
                    YaTaLog yaTaLog = YaTaLog.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("List.deepCopy暂不支持这种类型");
                    sb.append(Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName());
                    String strRelease = StringBuilderCache.release(sb);
                    yaTaLog.getClass();
                    YaTaLog.LIZIZ("List.deepCopy", strRelease);
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Map LIZIZ(int i, Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            Object objLIZIZ = null;
            if (value instanceof Map) {
                Object key = entry.getKey();
                Map map3 = (Map) value;
                if (map3 != null) {
                    objLIZIZ = LIZIZ(i, map3);
                }
                map2.put(key, objLIZIZ);
            } else if (value instanceof List) {
                Object key2 = entry.getKey();
                List list = (List) value;
                if (list != null) {
                    objLIZIZ = LIZ(i, list);
                }
                map2.put(key2, objLIZIZ);
            } else if (value instanceof C0E3X) {
                Object key3 = entry.getKey();
                C0E3X c0e3x = (C0E3X) value;
                if (c0e3x != null) {
                    objLIZIZ = c0e3x.LIZJ(i);
                }
                map2.put(key3, objLIZIZ);
            } else {
                if (value != null && !(value instanceof String) && !(value instanceof Number) && !(value instanceof Boolean)) {
                    YaTaLog yaTaLog = YaTaLog.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Map.deepCopy暂不支持这种类型");
                    sb.append(Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName());
                    String strRelease = StringBuilderCache.release(sb);
                    yaTaLog.getClass();
                    YaTaLog.LIZIZ("Map.deepCopy", strRelease);
                }
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        return map2;
    }
}
