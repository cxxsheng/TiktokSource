package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948850agq<T> {
    public final Function0<? extends ArrayList<Object[]>> LIZ;
    public final Function2<? super Function0<? extends T>, ? super Function0<Integer>, ? extends InterfaceC500170Jci> LIZIZ;

    public C948850agq(Function0<? extends ArrayList<Object[]>> items, Function2<? super Function0<? extends T>, ? super Function0<Integer>, ? extends InterfaceC500170Jci> renderItem) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        this.LIZ = items;
        this.LIZIZ = renderItem;
    }
}
