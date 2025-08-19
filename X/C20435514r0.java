package X;

import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20435514r0 extends C20436214r7 {
    public final InterfaceC20437014rF LIZIZ;
    public final LinkedList<Integer> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Function1<Boolean, Unit> LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20435514r0(C20435414qz pigeonExtendContext) {
        super(pigeonExtendContext);
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
        this.LIZIZ = pigeonExtendContext;
        this.LIZJ = new LinkedList<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 142));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 141));
        this.LJII = new ALambdaS925S0100000_41(this, 26);
    }
}
