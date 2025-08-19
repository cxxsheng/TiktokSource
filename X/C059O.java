package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.059O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C059O {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C059O(Function0<Unit> onCancelClick, Function0<Unit> onConfirmClick) {
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        this.LIZ = onCancelClick;
        this.LIZIZ = onConfirmClick;
    }
}
