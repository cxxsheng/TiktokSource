package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0XKA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKA<T> extends C0XK5<T> {
    public final IntRange LIZJ;
    public final List<T> LIZLLL;
    public final IntRange LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0XKA(List<? extends T> data, IntRange replaceRange, List<? extends T> oldItems, IntRange intRange) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(replaceRange, "replaceRange");
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        this.LIZJ = replaceRange;
        this.LIZLLL = oldItems;
        this.LJ = intRange;
    }
}
