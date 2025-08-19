package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851000XJv<T> extends C0XK5<T> {
    public final List<Integer> LIZJ;
    public final List<T> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C851000XJv(List<? extends T> data, List<Integer> removeIndexes, List<? extends T> removedItems) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(removeIndexes, "removeIndexes");
        Intrinsics.checkNotNullParameter(removedItems, "removedItems");
        this.LIZJ = removeIndexes;
        this.LIZLLL = removedItems;
    }
}
