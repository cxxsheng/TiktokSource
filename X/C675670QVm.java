package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675670QVm {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public C675670QVm(Function0<Unit> onClickSave, Function0<Unit> onClickCancel) {
        Intrinsics.checkNotNullParameter(onClickSave, "onClickSave");
        Intrinsics.checkNotNullParameter(onClickCancel, "onClickCancel");
        this.LIZ = onClickSave;
        this.LIZIZ = onClickCancel;
    }
}
