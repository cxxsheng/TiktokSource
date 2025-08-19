package androidx.compose.foundation;

import X.AbstractC372100Ebd;
import X.C0FKA;
import X.C371020EZt;
import X.C372060EbZ;
import X.C372070Eba;
import X.C373230EdS;
import X.C373510Edu;
import X.C390070FBa;
import X.InterfaceC370670EYk;
import X.InterfaceC371230EaE;
import X.InterfaceC371480Ead;
import X.InterfaceC372140Ebh;
import X.InterfaceC372170Ebk;
import X.InterfaceC373440Edn;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public abstract class AbstractClickablePointerInputNode extends C0FKA implements InterfaceC372140Ebh, InterfaceC372170Ebk, InterfaceC373440Edn {
    public boolean p;
    public InterfaceC370670EYk q;
    public Function0<Unit> r;
    public final C371020EZt s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Boolean> f5059t = new ALambdaS839S0100000_8(this, 5);
    public final InterfaceC371480Ead u;

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    public abstract Object LLFFF(InterfaceC371230EaE interfaceC371230EaE, Continuation<? super Unit> continuation);

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
        LJJJJI();
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return C372060EbZ.LIZ;
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
        LJJJJI();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
        this.u.LJJJJI();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        this.u.LJJLI(c373510Edu, pointerEventPass, j);
    }

    public AbstractClickablePointerInputNode(boolean z, InterfaceC370670EYk interfaceC370670EYk, Function0 function0, C371020EZt c371020EZt) {
        this.p = z;
        this.q = interfaceC370670EYk;
        this.r = function0;
        this.s = c371020EZt;
        AbstractClickablePointerInputNode$pointerInputNode$1 abstractClickablePointerInputNode$pointerInputNode$1 = new AbstractClickablePointerInputNode$pointerInputNode$1(this, null);
        C373510Edu c373510Edu = C373230EdS.LIZ;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(abstractClickablePointerInputNode$pointerInputNode$1);
        LLFF(suspendingPointerInputModifierNodeImpl);
        this.u = suspendingPointerInputModifierNodeImpl;
    }
}
