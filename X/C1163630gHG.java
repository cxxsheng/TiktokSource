package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163630gHG<T> {
    public final Function2<T, T, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1163630gHG(Function2<? super T, ? super T, Unit> onChangedAction) {
        Intrinsics.checkNotNullParameter(onChangedAction, "onChangedAction");
        this.LIZ = onChangedAction;
    }
}
