package X;

import X.InterfaceC845510WzS;
import android.view.View;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0WzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845450WzM<CV extends InterfaceC845510WzS, V extends View, P extends KProperty1<CV, ? extends V>> {
    public final CV LIZ;
    public final Composer<CV, V, P> LIZIZ;

    public final void LIZ() {
        Composer<CV, V, P> composer = this.LIZIZ;
        composer.getClass();
        Composer.TaskType[] taskTypeArrValues = Composer.TaskType.values();
        ArrayList arrayList = new ArrayList(taskTypeArrValues.length);
        for (Composer.TaskType taskType : taskTypeArrValues) {
            arrayList.add(Integer.valueOf(taskType.getPriority()));
        }
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02BX
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) t2).intValue()), Integer.valueOf(((Number) t3).intValue()));
            }
        }).iterator();
        while (it.hasNext()) {
            List<Runnable> list = composer.LIZIZ.get(((Number) it.next()).intValue());
            if (list != null && !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
            }
        }
    }

    public C845450WzM(CV container, P property) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZ = container;
        this.LIZIZ = new Composer<>(container, property);
    }
}
