package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKC<T> extends C0XK5<T> {
    public final List<T> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0XKC(List<? extends T> oldItems) {
        super(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        this.LIZJ = oldItems;
    }
}
