package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1203350hJK implements InterfaceC895730YyG {
    public static final /* synthetic */ int LIZJ = 0;
    public C1202560hI3 LIZ;
    public InterfaceC1202680hIF LIZIZ;

    public abstract void LIZJ();

    public abstract C1205260hMP LIZLLL();

    public abstract Object LJI(boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation);

    public abstract boolean LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    public final InterfaceC1202680hIF LJ() {
        InterfaceC1202680hIF interfaceC1202680hIF = this.LIZIZ;
        if (interfaceC1202680hIF != null) {
            return interfaceC1202680hIF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ability");
        return null;
    }

    public final C1202560hI3 LJFF() {
        C1202560hI3 c1202560hI3 = this.LIZ;
        if (c1202560hI3 != null) {
            return c1202560hI3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }
}
