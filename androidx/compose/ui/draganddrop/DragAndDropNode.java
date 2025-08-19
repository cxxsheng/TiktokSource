package androidx.compose.ui.draganddrop;

import X.C0FK7;
import X.C0FKP;
import X.C0FLR;
import X.C0FLY;
import X.C0FLZ;
import X.InterfaceC392490FKi;
import X.InterfaceC392670FLa;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class DragAndDropNode extends C0FK7 implements InterfaceC392490FKi, InterfaceC392670FLa {
    public final Function1<C0FLY, C0FLR> n;
    public final C0FLZ o = C0FLZ.LIZ;
    public InterfaceC392670FLa p;
    public C0FLR q;

    @Override // X.InterfaceC392490FKi
    public final Object LJJJLZIJ() {
        return this.o;
    }

    @Override // X.C0FK7
    public final void LJZ() {
        this.q = null;
        this.p = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropNode(Function1<? super C0FLY, ? extends C0FLR> function1) {
        this.n = function1;
    }

    @Override // X.C0FLR
    public final void LJJIJIIJI(C0FLY c0fly) {
        C0FLR c0flr = this.q;
        if (c0flr == null) {
            InterfaceC392670FLa interfaceC392670FLa = this.p;
            if (interfaceC392670FLa != null) {
                interfaceC392670FLa.LJJIJIIJI(c0fly);
                return;
            }
            return;
        }
        c0flr.LJJIJIIJI(c0fly);
    }

    @Override // X.C0FLR
    public final void LJJJJL(C0FLY c0fly) {
        C0FLR c0flr = this.q;
        if (c0flr == null) {
            InterfaceC392670FLa interfaceC392670FLa = this.p;
            if (interfaceC392670FLa != null) {
                interfaceC392670FLa.LJJJJL(c0fly);
                return;
            }
            return;
        }
        c0flr.LJJJJL(c0fly);
    }

    @Override // X.C0FLR
    public final void LJIILL(C0FLY c0fly) {
        if (!this.a.f1548m) {
            return;
        }
        C0FKP.LIZIZ(this, new ALambdaS892S0100000_8(c0fly, 55));
        C0FLR c0flr = this.q;
        if (c0flr != null) {
            c0flr.LJIILL(c0fly);
        }
        this.q = null;
        this.p = null;
    }

    @Override // X.C0FLR
    public final void LJJJJLL(C0FLY c0fly) {
        C0FLR c0flr = this.q;
        if (c0flr != null) {
            c0flr.LJJJJLL(c0fly);
        }
        InterfaceC392670FLa interfaceC392670FLa = this.p;
        if (interfaceC392670FLa != null) {
            interfaceC392670FLa.LJJJJLL(c0fly);
        }
        this.p = null;
    }

    @Override // X.C0FLR
    public final boolean LJJJJZI(C0FLY c0fly) {
        InterfaceC392670FLa interfaceC392670FLa = this.p;
        if (interfaceC392670FLa == null) {
            C0FLR c0flr = this.q;
            if (c0flr != null) {
                return c0flr.LJJJJZI(c0fly);
            }
            return false;
        }
        return interfaceC392670FLa.LJJJJZI(c0fly);
    }

    public final boolean LLFF(C0FLY c0fly) {
        if (!this.f1548m) {
            return false;
        }
        if (this.q == null) {
            this.q = this.n.invoke(c0fly);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C0FKP.LIZIZ(this, new ALambdaS231S0300000_8(booleanRef, c0fly, this, 10));
            if (!booleanRef.element && this.q == null) {
                return false;
            }
            return true;
        }
        "DragAndDropTarget self reference must be null at the start of a drag and drop session".toString();
        throw new IllegalStateException("DragAndDropTarget self reference must be null at the start of a drag and drop session");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[PHI: r0
      0x0047: PHI (r0v33 X.0FLa) = (r0v32 X.0FLa), (r0v35 X.0FLa) binds: [B:18:0x0037, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0FLp] */
    @Override // X.C0FLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(X.C0FLY r15) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.draganddrop.DragAndDropNode.LJJIIJ(X.0FLY):void");
    }
}
