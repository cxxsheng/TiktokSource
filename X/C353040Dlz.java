package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353040Dlz {
    public final C0E62 LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C357050DsS LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C353040Dlz(C0E62 input, Function1<? super String, Unit> toastAction, C357050DsS c357050DsS) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(toastAction, "toastAction");
        this.LIZ = input;
        this.LIZIZ = toastAction;
        this.LIZJ = c357050DsS;
    }
}
