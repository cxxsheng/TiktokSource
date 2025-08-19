package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0XK9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XK9<T> extends C0XK5<T> {
    public final IntRange LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XK9(List<? extends T> data, IntRange insertRange) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(insertRange, "insertRange");
        this.LIZJ = insertRange;
    }
}
