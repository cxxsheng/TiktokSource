package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1248604np {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C1248604np(Function0<Unit> onCancelClick, Function0<Unit> onConfirmClick) {
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        this.LIZ = onCancelClick;
        this.LIZIZ = onConfirmClick;
    }
}
