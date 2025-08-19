package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897680zND {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C1897680zND(Function0<Unit> cancelClickAction, Function0<Unit> confirmClickAction) {
        Intrinsics.checkNotNullParameter(cancelClickAction, "cancelClickAction");
        Intrinsics.checkNotNullParameter(confirmClickAction, "confirmClickAction");
        this.LIZ = cancelClickAction;
        this.LIZIZ = confirmClickAction;
    }
}
