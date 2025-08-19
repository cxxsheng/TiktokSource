package X;

import Y.AObjectS521S0100000_43;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20978116wK implements InterfaceC20979516wY {
    public final Function0<Unit> LIZ;
    public final Function0<AbstractC20975316vs> LIZIZ;

    @Override // X.InterfaceC20979516wY
    public final void requestLayout() {
        this.LIZ.invoke();
    }

    @Override // X.InterfaceC20979516wY
    public final AbstractC20975316vs getUiLayout() {
        return this.LIZIZ.invoke();
    }

    public C20978116wK(Function0 requestLayout, AObjectS521S0100000_43 uiLayoutGetter) {
        Intrinsics.checkNotNullParameter(requestLayout, "requestLayout");
        Intrinsics.checkNotNullParameter(uiLayoutGetter, "uiLayoutGetter");
        this.LIZ = requestLayout;
        this.LIZIZ = uiLayoutGetter;
    }
}
