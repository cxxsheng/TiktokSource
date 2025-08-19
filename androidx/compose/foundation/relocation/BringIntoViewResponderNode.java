package androidx.compose.foundation.relocation;

import X.AbstractC371980EbR;
import X.AbstractC372100Ebd;
import X.C0EX3;
import X.C370530EXw;
import X.C372040EbX;
import X.C372050EbY;
import X.InterfaceC371960EbP;
import X.InterfaceC371970EbQ;
import X.InterfaceC372210Ebo;
import androidx.compose.foundation.gestures.ContentInViewNode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class BringIntoViewResponderNode extends AbstractC371980EbR implements InterfaceC371970EbQ {
    public final InterfaceC371960EbP p;
    public final C372050EbY q = C372040EbX.LIZ(TuplesKt.to(BringIntoViewKt.LIZ, this));

    @Override // X.AbstractC371980EbR, X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return this.q;
    }

    public BringIntoViewResponderNode(ContentInViewNode contentInViewNode) {
        this.p = contentInViewNode;
    }

    @Override // X.InterfaceC371970EbQ
    public final Object LJJLIIIIJ(InterfaceC372210Ebo interfaceC372210Ebo, Function0<C370530EXw> function0, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new BringIntoViewResponderNode$bringChildIntoView$2(this, interfaceC372210Ebo, function0, new ALambdaS282S0300000_8(this, (BringIntoViewResponderNode) interfaceC372210Ebo, (InterfaceC372210Ebo) function0, (Function0<C370530EXw>) 1), null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }

    public static final C370530EXw LLFFF(BringIntoViewResponderNode bringIntoViewResponderNode, InterfaceC372210Ebo interfaceC372210Ebo, Function0<C370530EXw> function0) {
        C370530EXw c370530EXwInvoke;
        InterfaceC372210Ebo interfaceC372210EboLLFF = bringIntoViewResponderNode.LLFF();
        if (interfaceC372210EboLLFF == null || !interfaceC372210Ebo.isAttached() || (c370530EXwInvoke = function0.invoke()) == null) {
            return null;
        }
        C370530EXw c370530EXwLJJIIJ = interfaceC372210EboLLFF.LJJIIJ(interfaceC372210Ebo, false);
        return c370530EXwInvoke.LIZLLL(C0EX3.LIZ(c370530EXwLJJIIJ.LIZ, c370530EXwLJJIIJ.LIZIZ));
    }
}
