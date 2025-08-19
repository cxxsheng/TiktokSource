package X;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546910LQg<DATA> implements InterfaceC546950LQk<DATA> {
    public final int LIZ;
    public final Function1<Integer, Unit> LIZIZ;

    public C546910LQg(Function1 onMinCountNotSatisfied) {
        Intrinsics.checkNotNullParameter(onMinCountNotSatisfied, "onMinCountNotSatisfied");
        this.LIZ = 1;
        this.LIZIZ = onMinCountNotSatisfied;
    }

    @Override // X.InterfaceC546950LQk
    public final Object check(List list) {
        if (list.size() < this.LIZ) {
            this.LIZIZ.invoke(Boxing.boxInt(list.size()));
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(true);
    }
}
