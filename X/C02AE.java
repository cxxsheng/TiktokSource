package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.02AE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AE {
    public static List LIZ(List sourceTab, Map dynamicTabSort) {
        Object next;
        Intrinsics.checkNotNullParameter(sourceTab, "sourceTab");
        Intrinsics.checkNotNullParameter(dynamicTabSort, "dynamicTabSort");
        List listSynchronizedList = Collections.synchronizedList(new ArrayList(sourceTab));
        List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(dynamicTabSort.entrySet(), new Comparator() { // from class: X.02BC
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getKey(), (Integer) ((Map.Entry) t3).getKey());
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
        for (Map.Entry entry : listSortedWith) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getKey()).intValue()), entry.getValue());
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            try {
                Intrinsics.checkNotNull(listSynchronizedList);
                Iterator it = listSynchronizedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(entry2.getValue(), ((TabFeedModel) next).tabType)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TabFeedModel tabFeedModel = (TabFeedModel) next;
                if (tabFeedModel != null) {
                    listSynchronizedList.remove(tabFeedModel);
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    if (iIntValue > listSynchronizedList.size()) {
                        iIntValue = listSynchronizedList.size();
                    }
                    listSynchronizedList.add(iIntValue, tabFeedModel);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fra1.tab19.del.sor", "gsorli", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new ArrayList(listSynchronizedList);
    }
}
