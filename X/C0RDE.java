package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RDE implements C0RDD {
    public final Function0<Unit> LIZ;

    @Override // X.C0RDD
    public final void LIZ() {
        this.LIZ.invoke();
    }

    @Override // X.C0RDD
    public final void LIZIZ() {
        this.LIZ.invoke();
    }

    public C0RDE(Function0<Unit> changeCallback) {
        Intrinsics.checkNotNullParameter(changeCallback, "changeCallback");
        this.LIZ = changeCallback;
    }

    @Override // X.C0RDD
    public final void LIZLLL(C685330Qng item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ.invoke();
    }

    @Override // X.C0RDD
    public final void LIZJ(List<? extends C685330Qng> oldItems, List<? extends C685330Qng> newItems) {
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.LIZ.invoke();
    }
}
