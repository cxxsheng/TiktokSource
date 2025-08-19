package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fa1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313301Fa1 implements InterfaceC2313331Fa4 {
    public Function1<? super InterfaceC701290RWa, Unit> LIZ;
    public Function1<? super InterfaceC701290RWa, Unit> LIZIZ;
    public Function1<? super C0S1Y, Unit> LIZJ;
    public Function1<? super InterfaceC2313331Fa4, Unit> LIZLLL;

    public final void LIZLLL() {
        if (this.LIZLLL != null) {
            synchronized (this) {
                Function1<? super InterfaceC2313331Fa4, Unit> function1 = this.LIZLLL;
                if (function1 != null) {
                    Intrinsics.checkNotNull(function1);
                    function1.invoke(this);
                }
                this.LIZLLL = null;
            }
        }
    }

    @Override // X.InterfaceC2313331Fa4
    public final void LIZ(C2313401FaB mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.LIZ = mapper;
    }

    @Override // X.InterfaceC2313331Fa4
    public final void LIZIZ(C2313421FaD configBuilder) {
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        this.LIZJ = configBuilder;
    }

    @Override // X.InterfaceC2313331Fa4
    public final void LIZJ(C2313411FaC mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.LIZIZ = mapper;
    }
}
