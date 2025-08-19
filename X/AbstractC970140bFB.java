package X;

import Y.AActionS586S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC970140bFB<T> implements InterfaceC969610bEK<T> {
    public final C970990bGY<T> LIZ;
    public T LIZIZ;
    public boolean LIZJ = true;

    @Override // X.InterfaceC969610bEK
    public final T LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC969610bEK
    public final void LIZIZ(T t2) {
        this.LIZIZ = t2;
    }

    public AbstractC970140bFB(C970990bGY c970990bGY) throws Throwable {
        this.LIZ = c970990bGY;
        this.LIZIZ = c970990bGY.LIZLLL;
        c970990bGY.LIZ.subscribe(new AActionS586S0100000_23(this, 1));
    }

    @Override // X.InterfaceC969610bEK
    public final void setValue(T next) {
        if (this.LIZJ) {
            this.LIZIZ = next;
            Intrinsics.checkNotNullParameter(next, "next");
            ((C969210bDg) this).LJ.LIZLLL(next);
        }
    }
}
