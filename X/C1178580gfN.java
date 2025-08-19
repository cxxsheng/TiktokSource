package X;

import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178580gfN {
    public static final C1178580gfN LIZ = new C1178580gfN();
    public static final ConcurrentLinkedDeque<Pair<Integer, ISearchCommonMobParamProvider>> LIZIZ = new ConcurrentLinkedDeque<>();

    public final ISearchCommonMobParamProvider LIZ() {
        Pair<Integer, ISearchCommonMobParamProvider> pairPeekFirst = LIZIZ.peekFirst();
        if (pairPeekFirst != null && pairPeekFirst.getSecond() != null) {
            return pairPeekFirst.getSecond();
        }
        return null;
    }

    public final ISearchCommonMobParamProvider LIZIZ(int i) {
        ConcurrentLinkedDeque<Pair<Integer, ISearchCommonMobParamProvider>> concurrentLinkedDeque = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<Pair<Integer, ISearchCommonMobParamProvider>> it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            Pair<Integer, ISearchCommonMobParamProvider> next = it.next();
            Pair<Integer, ISearchCommonMobParamProvider> pair = next;
            if (pair != null && i == pair.getFirst().intValue() && pair.getSecond() != null) {
                arrayList.add(next);
            }
        }
        Pair pair2 = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (pair2 != null) {
            return (ISearchCommonMobParamProvider) pair2.getSecond();
        }
        return null;
    }

    public final void LIZJ(int i) {
        ConcurrentLinkedDeque<Pair<Integer, ISearchCommonMobParamProvider>> concurrentLinkedDeque = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<Pair<Integer, ISearchCommonMobParamProvider>> it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            Pair<Integer, ISearchCommonMobParamProvider> next = it.next();
            Pair<Integer, ISearchCommonMobParamProvider> pair = next;
            if (pair != null && i == pair.getFirst().intValue() && pair.getSecond() != null) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            LIZIZ.remove(pair2);
            ((ISearchCommonMobParamProvider) pair2.getSecond()).clearParams();
        }
    }

    public final void LIZLLL(int i, C1189170gwS searchMobParamProvider) {
        Intrinsics.checkNotNullParameter(searchMobParamProvider, "searchMobParamProvider");
        ConcurrentLinkedDeque<Pair<Integer, ISearchCommonMobParamProvider>> concurrentLinkedDeque = LIZIZ;
        Pair<Integer, ISearchCommonMobParamProvider> pairPeekFirst = concurrentLinkedDeque.peekFirst();
        if (pairPeekFirst != null && i == pairPeekFirst.getFirst().intValue() && pairPeekFirst.getSecond() != null) {
            concurrentLinkedDeque.removeFirst();
        }
        concurrentLinkedDeque.addFirst(new Pair<>(Integer.valueOf(i), searchMobParamProvider));
    }
}
