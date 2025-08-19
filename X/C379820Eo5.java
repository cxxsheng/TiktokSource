package X;

import X.AbstractC380560EpH;
import X.InterfaceC379220En7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379820Eo5<M extends InterfaceC379220En7, E extends AbstractC380560EpH> implements InterfaceC379550Ene<M, E> {
    public final C379840Eo7<M> LIZ = new C379840Eo7<>();
    public final C379790Eo2<M> LIZIZ = new C379790Eo2<>();
    public final C379830Eo6<E> LIZJ = new C379830Eo6<>();
    public final C379790Eo2<E> LIZLLL = new C379790Eo2<>();
    public final C379850Eo8<E> LJ = (C379850Eo8<E>) new InterfaceC378680EmF<E>() { // from class: X.0Eo8
        @Override // X.InterfaceC378680EmF
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC378680EmF
        public final boolean LIZIZ(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return false;
        }
    };

    @Override // X.InterfaceC379550Ene
    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC379550Ene
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC379550Ene
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.InterfaceC379550Ene
    public final String getTargetUid() {
        return "";
    }

    @Override // X.InterfaceC379550Ene
    public final void release() {
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC378680EmF<E> LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379390EnO<E> LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379560Enf<M> LJFF() {
        return this.LIZ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379390EnO<E> LJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<M> LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<E> LIZJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.LIZLLL;
    }

    @Override // X.InterfaceC379550Ene
    public final InterfaceC379770Eo0<E> LIZLLL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.LIZLLL;
    }
}
