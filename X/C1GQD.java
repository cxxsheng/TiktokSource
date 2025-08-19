package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GQD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GQD extends C1GQ4 {
    public final long LJI;

    @Override // X.C1GQ4
    public final long LIZ() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GQD(Function0<Unit> widgetsLoadDone) {
        super("p1_widgets_load", widgetsLoadDone);
        Intrinsics.checkNotNullParameter(widgetsLoadDone, "widgetsLoadDone");
        this.LJI = C284470Ayg.LJFF().LIZLLL();
    }
}
