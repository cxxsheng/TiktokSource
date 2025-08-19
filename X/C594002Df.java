package X;

import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.02Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C594002Df {
    public static final int LIZIZ(List<? extends KPerfFrameTraceData> list, Function1<? super KPerfFrameTraceData, Integer> function1) {
        if (((ArrayList) list).isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<? extends KPerfFrameTraceData> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return (int) CollectionsKt___CollectionsKt.averageOfInt(arrayList);
    }

    public static final int LIZ(List<? extends KPerfFrameTraceData> list, Function1<? super KPerfFrameTraceData, Integer> function1) {
        if (((ArrayList) list).isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<? extends KPerfFrameTraceData> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).intValue() > 0) {
                arrayList2.add(next);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            return 0;
        }
        return (int) CollectionsKt___CollectionsKt.averageOfInt(arrayList2);
    }
}
