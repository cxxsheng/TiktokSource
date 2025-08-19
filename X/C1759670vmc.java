package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759670vmc implements InterfaceC1756310vhC {
    public final /* synthetic */ Function1 LIZ;

    public C1759670vmc(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // X.InterfaceC1756310vhC
    public final /* synthetic */ void LIZ(int i) {
        this.LIZ.invoke(Integer.valueOf(i));
    }
}
