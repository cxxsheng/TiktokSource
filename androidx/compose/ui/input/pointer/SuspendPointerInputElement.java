package androidx.compose.ui.input.pointer;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C372220Ebp;
import X.InterfaceC371230EaE;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SuspendPointerInputElement extends AbstractC389240F7v<SuspendingPointerInputModifierNodeImpl> {
    public final Object LIZIZ;
    public final Object LIZJ;
    public final Object[] LIZLLL;
    public final Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> LJ;

    public SuspendPointerInputElement() {
        throw null;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new SuspendingPointerInputModifierNodeImpl(this.LJ);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        Object obj = this.LIZIZ;
        int iHashCode3 = 0;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Object obj2 = this.LIZJ;
        if (obj2 != null) {
            iHashCode2 = obj2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Object[] objArr = this.LIZLLL;
        if (objArr != null) {
            iHashCode3 = Arrays.hashCode(objArr);
        }
        return i2 + iHashCode3;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) c0fk7;
        Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> function2 = this.LJ;
        suspendingPointerInputModifierNodeImpl.LJJIJL();
        suspendingPointerInputModifierNodeImpl.n = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!Intrinsics.areEqual(this.LIZIZ, suspendPointerInputElement.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, suspendPointerInputElement.LIZJ)) {
            return false;
        }
        Object[] objArr = this.LIZLLL;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.LIZLLL;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.LIZLLL != null) {
            return false;
        }
        return true;
    }

    public SuspendPointerInputElement(Object obj, C372220Ebp c372220Ebp, Function2 function2, int i) {
        obj = (i & 1) != 0 ? null : obj;
        c372220Ebp = (i & 2) != 0 ? null : c372220Ebp;
        this.LIZIZ = obj;
        this.LIZJ = c372220Ebp;
        this.LIZLLL = null;
        this.LJ = function2;
    }
}
