package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0LXD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXD {
    public final String LIZ = "MsgReachDataManager";
    public final Map<String, C1021510ca2> LIZIZ = new LinkedHashMap();

    public static String LIZ(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1021510ca2 c1021510ca2 = (C1021510ca2) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('<');
            sb.append(c1021510ca2.LIZIZ);
            sb.append(", ");
            sb.append(c1021510ca2.LIZ);
            sb.append('>');
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList.toString();
    }
}
