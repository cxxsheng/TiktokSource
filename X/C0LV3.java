package X;

import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0LV3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LV3 {
    public final CopyOnWriteArrayList<IWTOTask> LIZ;
    public final boolean LIZIZ;
    public final Map<Integer, IWTOTask> LIZJ;
    public final Map<Integer, Set<Integer>> LIZLLL;
    public final Map<Integer, Set<Integer>> LJ;

    public C0LV3(CopyOnWriteArrayList tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.LIZ = tasks;
        this.LIZIZ = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(tasks, 10)), 16));
        Iterator it = tasks.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(Integer.valueOf(((IWTOTask) next).taskID()), next);
        }
        this.LIZJ = linkedHashMap;
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = this.LIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10)), 16));
        Iterator<IWTOTask> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = TuplesKt.to(Integer.valueOf(it2.next().taskID()), new LinkedHashSet());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        this.LIZLLL = linkedHashMap2;
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList2 = this.LIZ;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10)), 16));
        Iterator<IWTOTask> it3 = copyOnWriteArrayList2.iterator();
        while (it3.hasNext()) {
            Pair pair2 = TuplesKt.to(Integer.valueOf(it3.next().taskID()), new LinkedHashSet());
            linkedHashMap3.put(pair2.getFirst(), pair2.getSecond());
        }
        this.LJ = linkedHashMap3;
        Iterator<IWTOTask> it4 = this.LIZ.iterator();
        while (it4.hasNext()) {
            IWTOTask next2 = it4.next();
            if (next2 instanceof IWTOSingleTask) {
                IWTOSingleTask iWTOSingleTask = (IWTOSingleTask) next2;
                Set set = (Set) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(iWTOSingleTask.taskID()));
                if (set != null) {
                    set.addAll(iWTOSingleTask.taskDependencies());
                }
                Iterator<T> it5 = iWTOSingleTask.taskDependencies().iterator();
                while (it5.hasNext()) {
                    int iIntValue = ((Number) it5.next()).intValue();
                    Set set2 = (Set) ((LinkedHashMap) this.LJ).get(Integer.valueOf(iIntValue));
                    if (set2 != null) {
                        set2.add(Integer.valueOf(iWTOSingleTask.taskID()));
                    }
                }
            }
        }
    }

    public final boolean LIZ(IWTOTask iWTOTask, Set<Integer> set, List<Integer> list, List<Integer> list2) {
        Iterator itListIterator;
        set.add(Integer.valueOf(iWTOTask.taskID()));
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(Integer.valueOf(iWTOTask.taskID()));
        ArrayList arrayList2 = (ArrayList) list2;
        arrayList2.add(Integer.valueOf(iWTOTask.taskID()));
        Set set2 = (Set) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(iWTOTask.taskID()));
        if (set2 == null || (itListIterator = set2.iterator()) == null) {
            itListIterator = new ArrayList().listIterator();
        }
        while (itListIterator.hasNext()) {
            int iIntValue = ((Number) itListIterator.next()).intValue();
            if (!set.contains(Integer.valueOf(iIntValue))) {
                IWTOTask iWTOTask2 = (IWTOTask) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(iIntValue));
                if (iWTOTask2 != null) {
                    if (LIZ(iWTOTask2, set, list, list2)) {
                        return true;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iWTOTask.taskID());
                    sb.append(" 依赖的任务(");
                    sb.append(iIntValue);
                    sb.append(")不存在");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else if (arrayList.contains(Integer.valueOf(iIntValue))) {
                arrayList2.add(Integer.valueOf(iIntValue));
                return true;
            }
        }
        arrayList.remove(Integer.valueOf(iWTOTask.taskID()));
        if (arrayList2.size() > 0 && list2 != null) {
            list2.remove(list2.size() - 1).intValue();
        }
        return false;
    }
}
