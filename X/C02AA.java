package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AA {
    public static final List LIZ(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i < 0) {
            i = 0;
        }
        if (i2 >= list.size()) {
            i2 = list.size();
        }
        if (i2 <= 0) {
            return new ArrayList();
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(i, i2));
    }

    public static final <T> void LIZIZ(List<T> list, int i, Function1<? super T, Boolean> condition) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(condition, "condition");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (T t2 : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (condition.invoke(t2).booleanValue()) {
                    arrayList.add(TuplesKt.to(Integer.valueOf(i2), t2));
                } else {
                    arrayList2.add(t2);
                }
                i2 = i3;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            List<Pair> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02BD
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t3, T t4) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getFirst(), (Integer) ((Pair) t4).getFirst());
                }
            });
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            for (Pair pair : listSortedWith) {
                int iIntValue = ((Number) pair.getFirst()).intValue();
                mutableList.add(Math.min(iIntValue + i, mutableList.size()), pair.getSecond());
            }
            list.clear();
            list.addAll(mutableList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ListExtKt", "repositionElement", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
