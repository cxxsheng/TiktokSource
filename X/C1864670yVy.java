package X;

import X.InterfaceC1863990yUs;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864670yVy<T extends NestedRipsUI<?, ?> & InterfaceC1863990yUs> extends AbstractC1864720yW3<T> {
    public final List<C1864710yW2<?>> d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0yUs] */
    @Override // X.C1721260umf, X.InterfaceC1721300umj
    public final void LIZIZ(NestedRipsUI<?, ?> parent) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.LIZIZ(parent);
        T tLIZ = LIZ();
        List<C1864710yW2<?>> list = this.d;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1864710yW2 c1864710yW2 = (C1864710yW2) it.next();
                EmptyList.add(new C1863970yUq(c1864710yW2.e.LIZ(), c1864710yW2.d));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        tLIZ.setupTabPageList(EmptyList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1864670yVy(final RipsNode<? extends T> self, List<? extends C1864710yW2<?>> list) {
        final List listEmptyList;
        Intrinsics.checkNotNullParameter(self, "self");
        if (list == 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        new C1721260umf<T>(self, listEmptyList) { // from class: X.0yW3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(self, listEmptyList);
                Intrinsics.checkNotNullParameter(self, "self");
                Intrinsics.checkNotNullParameter(listEmptyList, "children");
            }
        };
        this.d = list;
    }
}
