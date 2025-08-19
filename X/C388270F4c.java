package X;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0F4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388270F4c implements InterfaceC388290F4e<C0FAO>, C0FAO {
    public static final C388330F4i LJI = new C0FAQ() { // from class: X.0F4i
        @Override // X.C0FAQ
        public final boolean LIZ() {
            return false;
        }
    };
    public final InterfaceC388320F4h LIZIZ;
    public final C0F2I LIZJ;
    public final boolean LIZLLL;
    public final LayoutDirection LJ;
    public final Orientation LJFF;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    @Override // X.InterfaceC388290F4e
    public final C388270F4c getValue() {
        return this;
    }

    @Override // X.InterfaceC388290F4e
    public final C372070Eba<C0FAO> getKey() {
        return BeyondBoundsLayoutKt.LIZ;
    }

    public final boolean LJIL(int i) {
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i == 5) {
                return this.LIZLLL;
            }
            if (i == 6) {
                if (this.LIZLLL) {
                    return false;
                }
                return true;
            }
            if (i == 3) {
                int i2 = C388300F4f.LIZ[this.LJ.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (this.LIZLLL) {
                            return false;
                        }
                        return true;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return this.LIZLLL;
            }
            if (i == 4) {
                int i3 = C388300F4f.LIZ[this.LJ.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        return this.LIZLLL;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (this.LIZLLL) {
                    return false;
                }
                return true;
            }
            "Lazy list does not support beyond bounds layout for the specified direction".toString();
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        return true;
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final boolean LJIJJLI(C0F2H c0f2h, int i) {
        if (i != 5 && i != 6) {
            if (i != 3 && i != 4) {
                if (i != 1 && i != 2) {
                    "Lazy list does not support beyond bounds layout for the specified direction".toString();
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                }
            } else if (this.LJFF == Orientation.Vertical) {
                return false;
            }
        } else if (this.LJFF == Orientation.Horizontal) {
            return false;
        }
        if (LJIL(i)) {
            if (c0f2h.LIZIZ < this.LIZIZ.getItemCount() - 1) {
                return true;
            }
            return false;
        }
        if (c0f2h.LIZ > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0FAO
    public final <T> T LJIILJJIL(final int i, Function1<? super C0FAQ, ? extends T> function1) {
        int iLIZLLL;
        if (this.LIZIZ.getItemCount() > 0 && this.LIZIZ.LIZJ()) {
            if (LJIL(i)) {
                iLIZLLL = this.LIZIZ.LIZIZ();
            } else {
                iLIZLLL = this.LIZIZ.LIZLLL();
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C0F2I c0f2i = this.LIZJ;
            c0f2i.getClass();
            T t2 = (T) new C0F2H(iLIZLLL, iLIZLLL);
            c0f2i.LIZ.LIZIZ(t2);
            objectRef.element = t2;
            T tInvoke = null;
            while (LJIJJLI((C0F2H) objectRef.element, i)) {
                C0F2H c0f2h = (C0F2H) objectRef.element;
                int i2 = c0f2h.LIZ;
                int i3 = c0f2h.LIZIZ;
                if (LJIL(i)) {
                    i3++;
                } else {
                    i2--;
                }
                C0F2I c0f2i2 = this.LIZJ;
                c0f2i2.getClass();
                T t3 = (T) new C0F2H(i2, i3);
                c0f2i2.LIZ.LIZIZ(t3);
                this.LIZJ.LIZ.LJIIJJI(objectRef.element);
                objectRef.element = t3;
                this.LIZIZ.LIZ();
                tInvoke = function1.invoke(new C0FAQ() { // from class: X.0F4g
                    @Override // X.C0FAQ
                    public final boolean LIZ() {
                        return this.LIZ.LJIJJLI(objectRef.element, i);
                    }
                });
                if (tInvoke != null) {
                    break;
                }
            }
            this.LIZJ.LIZ.LJIIJJI(objectRef.element);
            this.LIZIZ.LIZ();
            return tInvoke;
        }
        return function1.invoke(LJI);
    }

    public C388270F4c(InterfaceC388320F4h interfaceC388320F4h, C0F2I c0f2i, boolean z, LayoutDirection layoutDirection, Orientation orientation) {
        this.LIZIZ = interfaceC388320F4h;
        this.LIZJ = c0f2i;
        this.LIZLLL = z;
        this.LJ = layoutDirection;
        this.LJFF = orientation;
    }
}
