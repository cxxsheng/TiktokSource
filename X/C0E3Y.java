package X;

import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0E3Y, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3Y {
    public static final Object LIZ(Object obj) {
        if (obj != null) {
            if ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number)) {
                return obj;
            }
            if (obj instanceof List) {
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(LIZ(it.next()));
                }
                return arrayList;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), LIZ(entry.getValue()));
                }
                return linkedHashMap;
            }
            if (obj instanceof C0E3X) {
                return ((C0E3X) obj).LIZLLL();
            }
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertToBase this data is not supported ");
            sb.append(obj.getClass().getSimpleName());
            String strRelease = StringBuilderCache.release(sb);
            yaTaLog.getClass();
            YaTaLog.LIZIZ("convertToBase", strRelease);
            return obj;
        }
        return null;
    }
}
