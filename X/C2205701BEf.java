package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205701BEf implements InterfaceC2203121B4h {
    public static final Aweme b = new Aweme();
    public final C2FeedAbsFlow<?, ?, ?> a;

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554440Li3());
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (size() <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        List<Aweme> listNl1;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null && (listNl1 = c2FeedAbsFlow.nl1()) != null) {
            return ((ArrayList) listNl1).size();
        }
        return 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<Aweme> iterator() {
        MutableLiveData<?> mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        ListIterator listIterator;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null && (mutableLiveDataOl1 = c2FeedAbsFlow.ol1()) != null && (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) != null && (listIterator = ((ArrayList) c554370Lhw.LIZIZ).listIterator()) != null) {
            return listIterator;
        }
        return new C2205731BEi();
    }

    @Override // java.util.List
    public final ListIterator<Aweme> listIterator() {
        MutableLiveData<?> mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        ListIterator<Aweme> listIterator;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (mutableLiveDataOl1 = c2FeedAbsFlow.ol1()) == null || (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) == null || (listIterator = ((ArrayList) c554370Lhw.LIZIZ).listIterator()) == null) {
            return new C2205711BEg();
        }
        return listIterator;
    }

    public C2205701BEf(C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow) {
        this.a = c2FeedAbsFlow;
    }

    @Override // X.InterfaceC2203121B4h
    public final boolean LIZIZ(List<Aweme> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554420Li1(elements));
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object element) {
        Intrinsics.checkNotNullParameter(element, "element");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554400Lhz(size(), CollectionsKt__CollectionsKt.mutableListOf(element)));
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object element) {
        List<Aweme> listNl1;
        if (!(element instanceof Aweme)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (listNl1 = c2FeedAbsFlow.nl1()) == null) {
            return false;
        }
        return ((ArrayList) listNl1).contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        List<Aweme> listNl1;
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null && (listNl1 = c2FeedAbsFlow.nl1()) != null) {
            return listNl1.containsAll(elements);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    @Override // java.util.List
    public final Aweme get(int i) {
        List<Aweme> listNl1;
        ?? r0;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (listNl1 = c2FeedAbsFlow.nl1()) == null || (r0 = ((ArrayList) listNl1).get(i)) == 0) {
            return b;
        }
        return r0;
    }

    @Override // java.util.List
    public final int indexOf(Object element) {
        List<Aweme> listNl1;
        if (!(element instanceof Aweme)) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (listNl1 = c2FeedAbsFlow.nl1()) == null) {
            return -1;
        }
        return ((ArrayList) listNl1).indexOf(element);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object element) {
        List<Aweme> listNl1;
        if (!(element instanceof Aweme)) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (listNl1 = c2FeedAbsFlow.nl1()) == null) {
            return -1;
        }
        return ((ArrayList) listNl1).lastIndexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object element) {
        if (!(element instanceof Aweme)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        int iIndexOf = indexOf(element);
        if (iIndexOf < 0) {
            return false;
        }
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554340Lht(iIndexOf));
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554330Lhs(CollectionsKt___CollectionsKt.toMutableList((Collection) elements)));
            return true;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554430Li2(CollectionsKt___CollectionsKt.toMutableList((Collection) elements)));
            return true;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends Aweme> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554400Lhz(size(), CollectionsKt___CollectionsKt.toMutableList((Collection) elements)));
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.Aweme remove(int r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow<?, ?, ?> r0 = r3.a
            if (r0 == 0) goto L12
            java.util.List r0 = r0.nl1()
            if (r0 == 0) goto L12
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r4)
            if (r2 != 0) goto L14
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = X.C2205701BEf.b
        L14:
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow<?, ?, ?> r1 = r3.a
            if (r1 == 0) goto L20
            X.0Lht r0 = new X.0Lht
            r0.<init>(r4)
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.El1(r1, r0)
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2205701BEf.remove(int):java.lang.Object");
    }

    @Override // java.util.List
    public final ListIterator<Aweme> listIterator(int i) {
        MutableLiveData<?> mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        ListIterator<Aweme> listIterator;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (mutableLiveDataOl1 = c2FeedAbsFlow.ol1()) == null || (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) == null || (listIterator = ((ArrayList) c554370Lhw.LIZIZ).listIterator(i)) == null) {
            return new C2205721BEh();
        }
        return listIterator;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    @Override // java.util.List
    public final Aweme set(int i, Aweme aweme) {
        Aweme element = aweme;
        Intrinsics.checkNotNullParameter(element, "element");
        ?? Remove = remove(i);
        add(i, element);
        return Remove;
    }

    @Override // java.util.List
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void add(int i, Aweme element) {
        Intrinsics.checkNotNullParameter(element, "element");
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554400Lhz(i, CollectionsKt__CollectionsKt.mutableListOf(element)));
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends Aweme> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            BaseDataFlowViewModel.El1(c2FeedAbsFlow, new C554400Lhz(i, CollectionsKt___CollectionsKt.toMutableList((Collection) elements)));
            return true;
        }
        return true;
    }

    @Override // java.util.List
    public final List<Aweme> subList(int i, int i2) {
        MutableLiveData<?> mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        Collection collection;
        List listSubList;
        List<Aweme> mutableList;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow == null || (mutableLiveDataOl1 = c2FeedAbsFlow.ol1()) == null || (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) == null || (collection = c554370Lhw.LIZIZ) == null || (listSubList = ((ArrayList) collection).subList(i, i2)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSubList)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.InterfaceC2203121B4h
    public final boolean LJJIIJ(int i, Aweme aweme) {
        String eventType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int i2 = i + 6;
        for (int i3 = i - 6; i3 < i2; i3++) {
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this, i3);
            if ((aweme2 != null && aweme2.getAwemeType() == 145) || C1BKR.LIZIZ.LJIIZILJ(aweme)) {
                IC2CardService.LIZ.getClass();
                IC2CardService iC2CardServiceLIZ = IC2CardService.Companion.LIZ();
                C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
                if (c2FeedAbsFlow == null || (eventType = c2FeedAbsFlow.getEventType()) == null) {
                    eventType = "";
                }
                iC2CardServiceLIZ.LJIIIIZZ(aweme, eventType);
                return false;
            }
        }
        add(i, aweme);
        return true;
    }

    @Override // X.InterfaceC2203121B4h
    public final void LJIILIIL(List<Aweme> list, boolean z, boolean z2) {
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = this.a;
        if (c2FeedAbsFlow != null) {
            c2FeedAbsFlow.pl1(list, true, false);
        }
    }
}
