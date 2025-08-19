package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10JF, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10JF extends AbstractC1331840keZ<C10JB> {
    public C10J9 B;
    public boolean C;

    public abstract C10JG LLLZL(int i, ViewGroup viewGroup);

    public abstract void LLLZLZ(List<? extends Aweme> list);

    public abstract void LLLZZ(List<? extends Aweme> list);

    public abstract void submitList(List<? extends Aweme> list);

    public boolean LLLZLL() {
        if (LLLZIIL().size() >= 50) {
            return true;
        }
        return false;
    }

    public final void LLLZI() {
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view)) {
                InterfaceC1512505pI interfaceC1512505pI = this.o;
                if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                    Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                    ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
                }
            }
        }
    }

    public final List<Aweme> getItems() {
        Collection collection = this.mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((C10JB) it.next()).LIZ);
        }
        return arrayList;
    }

    public final List<Aweme> LLLZIIL() {
        List mutableList;
        Collection collection = this.mItems;
        if (collection != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mutableList) {
                if (((C10JB) obj).LIZIZ) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C10JB) it.next()).LIZ);
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LLLZIL(int i) {
        int size;
        List<T> list;
        C10JB c10jb;
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (i >= size || (list = this.mItems) == 0 || (c10jb = (C10JB) list.get(i)) == null || !c10jb.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        Object objLLLZL;
        if (viewGroup != null) {
            objLLLZL = LLLZL(i, viewGroup);
        } else {
            objLLLZL = null;
        }
        Intrinsics.checkNotNull(objLLLZL, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return (RecyclerView.ViewHolder) objLLLZL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10JA] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        C10JG c10jg;
        if ((viewHolder instanceof C10JG) && (c10jg = (C10JG) viewHolder) != 0) {
            c10jg.s0(new InterfaceC1460705gw() { // from class: X.10JA
                @Override // X.InterfaceC1460705gw
                public final void LIZ() {
                    C10J9 c10j9;
                    if (this.LIZ.LLLZLL() && (c10j9 = this.LIZ.B) != null) {
                        c10j9.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1460705gw
                public final boolean Za() {
                    if (this.LIZ.LLLZLL() && !this.LIZ.LLLZIL(i)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1460705gw
                public final void LIZIZ(String id, boolean z) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    C10JF c10jf = this.LIZ;
                    Collection collection = c10jf.mItems;
                    Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C10JB) it.next()).LIZ.getAid());
                    }
                    int iIndexOf = arrayList.indexOf(id);
                    Collection collection2 = c10jf.mItems;
                    if (collection2 != null && !collection2.isEmpty() && iIndexOf >= 0 && iIndexOf < c10jf.mItems.size()) {
                        List<T> list = c10jf.mItems;
                        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                        C10JB c10jb = (C10JB) CollectionsKt___CollectionsKt.getOrNull(list, iIndexOf);
                        if (c10jb != null) {
                            c10jb.LIZIZ = z;
                        }
                        C10J9 c10j9 = c10jf.B;
                        if (c10j9 != null) {
                            c10j9.LIZ(c10jf.LLLZIIL());
                        }
                    }
                }
            });
        }
    }
}
