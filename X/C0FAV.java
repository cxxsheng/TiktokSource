package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAV, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FAV {
    public final List<C0FAZ> LIZ;
    public final boolean LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0FAV) && Intrinsics.areEqual(this.LIZ, ((C0FAV) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C0FAV(C0FAZ... c0fazArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C0FAZ c0faz : c0fazArr) {
            String strLIZJ = c0faz.LIZJ();
            Object arrayList = linkedHashMap.get(strLIZJ);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strLIZJ, arrayList);
            }
            ((List) arrayList).add(c0faz);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, list);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\'');
                sb.append(str);
                sb.append("' must be unique. Actual [ [");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.LIZ = arrayList3;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            ((C0FAZ) arrayList3.get(i)).LIZIZ();
        }
        this.LIZIZ = false;
    }
}
