package X;

import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865130yWi<T extends NestedRipsUI<?, ?>> extends AbstractC1865140yWj<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1865130yWi(C1721260umf c1721260umf, C1721260umf c1721260umf2, C1721260umf c1721260umf3, C1721260umf c1721260umf4, InterfaceC1721300umj interfaceC1721300umj, InterfaceC1721300umj interfaceC1721300umj2, InterfaceC1721300umj interfaceC1721300umj3, InterfaceC1721300umj interfaceC1721300umj4, int i) {
        final List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new InterfaceC1721300umj[]{null, c1721260umf, c1721260umf2, c1721260umf3, null, c1721260umf4, interfaceC1721300umj, null, null, interfaceC1721300umj2, (i & 2048) != 0 ? null : interfaceC1721300umj3, (i & 4096) != 0 ? null : interfaceC1721300umj4});
        new C1721260umf<NestedRipsUI<?, ?>>(listListOfNotNull) { // from class: X.0yWj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((RipsNode) null, (List<? extends InterfaceC1721300umj>) listListOfNotNull);
                Intrinsics.checkNotNullParameter(listListOfNotNull, "children");
            }
        };
    }
}
