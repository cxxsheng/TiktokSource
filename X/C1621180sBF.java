package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621180sBF extends AbstractC1620920sAp {
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC1620920sAp
    public final String LIZ() {
        return "LocalTestProducer";
    }

    @Override // X.InterfaceC1620830sAg
    public final void launch() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1621180sBF(AbstractC1620850sAi context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(19));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(18));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 27));
    }
}
