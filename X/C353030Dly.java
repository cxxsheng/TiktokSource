package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353030Dly {
    public final C0E62 LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C349920Dgx LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C353030Dly(C0E62 input, Function1<? super String, Unit> toastAction, C349920Dgx c349920Dgx) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(toastAction, "toastAction");
        this.LIZ = input;
        this.LIZIZ = toastAction;
        this.LIZJ = c349920Dgx;
    }
}
