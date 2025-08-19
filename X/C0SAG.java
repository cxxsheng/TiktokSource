package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAG, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAG implements InterfaceC680210QfQ, InterfaceC2397861In7 {
    public final ObjectContainer a;
    public final C705340Rer<Unit> b;
    public final Function0<Unit> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC2397861In7
    public final InterfaceC2397781Imz LIZ() {
        return (InterfaceC2397781Imz) this.i.getValue();
    }

    @Override // X.InterfaceC2397861In7
    public final InterfaceC2397871In8 LIZIZ() {
        return (InterfaceC2397871In8) this.h.getValue();
    }

    @Override // X.InterfaceC2397861In7
    public final InterfaceC2397821In3 LIZJ() {
        return (InterfaceC2397821In3) this.f.getValue();
    }

    @Override // X.InterfaceC2397861In7
    public final InterfaceC2397851In6 LIZLLL() {
        return (InterfaceC2397851In6) this.g.getValue();
    }

    public /* synthetic */ C0SAG(ObjectContainer objectContainer, C694510R5y c694510R5y) {
        this(objectContainer, c694510R5y, AFLambdaS315S0000000_17.get$arr$(292));
    }

    public C0SAG(ObjectContainer diContainer, C694510R5y hostComponentDestroyed, Function0 beforeActivityFinish) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(hostComponentDestroyed, "hostComponentDestroyed");
        Intrinsics.checkNotNullParameter(beforeActivityFinish, "beforeActivityFinish");
        this.a = diContainer;
        this.b = hostComponentDestroyed;
        this.c = beforeActivityFinish;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 577));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 576));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 573));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 572));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 575));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 574));
    }
}
