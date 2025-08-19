package X;

import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.priority.config.SkeletonNestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yW2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864710yW2<T extends RipsUI<?, ?>> extends AbstractC1864760yW7<SkeletonNestedRipsUI> {
    public final int d;
    public final C1721260umf<T> e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1864710yW2(int i, C1721260umf<? extends T> pageContent) {
        Intrinsics.checkNotNullParameter(pageContent, "pageContent");
        final List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(pageContent);
        new C1721260umf<T>(listListOfNotNull) { // from class: X.0yW7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((RipsNode) null, (List<? extends InterfaceC1721300umj>) listListOfNotNull);
                Intrinsics.checkNotNullParameter(listListOfNotNull, "children");
            }
        };
        this.d = i;
        this.e = pageContent;
    }
}
