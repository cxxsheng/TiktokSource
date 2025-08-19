package X;

import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2244731Cmi<T> {
    public final List<? extends InterfaceC983603mB<T>> LIZ;
    public final Map<String, C0O4J<T>> LIZIZ;
    public final List<C0O4J<T>> LIZJ;
    public final List<AbstractC786000Ulf<T>> LIZLLL;
    public Object LJ;

    public AbstractC2244731Cmi(List<? extends InterfaceC983603mB<T>> componentGroups) {
        Intrinsics.checkNotNullParameter(componentGroups, "componentGroups");
        this.LIZ = componentGroups;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
        this.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(new C785830UlO());
    }

    public static void LIZIZ(C2244701Cmf c2244701Cmf) {
        for (C0O4I<T> c0o4i : c2244701Cmf.LIZ) {
            c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, c2244701Cmf.LIZIZ, c2244701Cmf.LIZLLL, c2244701Cmf.LJ, c2244701Cmf.LIZJ);
        }
    }

    public final List<C0O4I<T>> LIZ(T t2, boolean z) {
        T t3;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C0O4J c0o4j = (C0O4J) it.next();
            Collection<C0O4K<T>> componentMessages = c0o4j.getComponentMessages();
            if (componentMessages != null) {
                ArrayList arrayList2 = new ArrayList();
                for (T t4 : componentMessages) {
                    C0O4K c0o4k = (C0O4K) t4;
                    if (Intrinsics.areEqual(c0o4k.LIZ, t2) && (!z || (c0o4j instanceof C0O4H) || c0o4k.LIZLLL)) {
                        arrayList2.add(t4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C0O4I((C0O4K) it2.next(), c0o4j));
                }
                arrayList.addAll(arrayList3);
            }
        }
        List<AbstractC786000Ulf<T>> list = this.LIZLLL;
        if (list != null && !list.isEmpty()) {
            for (AbstractC786000Ulf<T> abstractC786000Ulf : this.LIZLLL) {
                if (Intrinsics.areEqual(abstractC786000Ulf.LIZ, t2) || (t3 = abstractC786000Ulf.LIZ) == State.NULL || t3 == null) {
                    arrayList = (List<C0O4I<T>>) CollectionsKt___CollectionsKt.toMutableList((Collection) abstractC786000Ulf.LIZ(arrayList));
                }
            }
        }
        return arrayList;
    }
}
