package androidx.compose.foundation;

import X.C0EYX;
import X.C0FK7;
import X.C370580EYb;
import X.C373510Edu;
import X.InterfaceC370670EYk;
import X.InterfaceC373440Edn;
import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class HoverableNode extends C0FK7 implements InterfaceC373440Edn {
    public InterfaceC370670EYk n;
    public C370580EYb o;

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
        LJJJJI();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
        LJJJJI();
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
        LLFII();
    }

    @Override // X.C0FK7
    public final void LJZ() {
        LLFII();
    }

    public final void LLFII() {
        C370580EYb c370580EYb = this.o;
        if (c370580EYb != null) {
            this.n.LIZ(new C0EYX(c370580EYb));
            this.o = null;
        }
    }

    public HoverableNode(InterfaceC370670EYk interfaceC370670EYk) {
        this.n = interfaceC370670EYk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLFF(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.HoverableNode$emitEnter$1
            if (r0 == 0) goto L4c
            r5 = r7
            androidx.compose.foundation.HoverableNode$emitEnter$1 r5 = (androidx.compose.foundation.HoverableNode$emitEnter$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2f
            if (r0 != r2) goto L52
            java.lang.Object r1 = r5.L$1
            X.0EYb r1 = (X.C370580EYb) r1
            java.lang.Object r0 = r5.L$0
            androidx.compose.foundation.HoverableNode r0 = (androidx.compose.foundation.HoverableNode) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            r0.o = r1
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0EYb r0 = r6.o
            if (r0 != 0) goto L2c
            X.0EYb r1 = new X.0EYb
            r1.<init>()
            X.0EYk r0 = r6.n
            r5.L$0 = r6
            r5.L$1 = r1
            r5.label = r2
            java.lang.Object r0 = r0.LIZJ(r1, r5)
            if (r0 != r3) goto L4a
            return r3
        L4a:
            r0 = r6
            goto L2a
        L4c:
            androidx.compose.foundation.HoverableNode$emitEnter$1 r5 = new androidx.compose.foundation.HoverableNode$emitEnter$1
            r5.<init>(r6, r7)
            goto L12
        L52:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableNode.LLFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLFFF(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.HoverableNode$emitExit$1
            if (r0 == 0) goto L47
            r5 = r7
            androidx.compose.foundation.HoverableNode$emitExit$1 r5 = (androidx.compose.foundation.HoverableNode$emitExit$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L47
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2c
            if (r0 != r2) goto L4d
            java.lang.Object r1 = r5.L$0
            androidx.compose.foundation.HoverableNode r1 = (androidx.compose.foundation.HoverableNode) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            r0 = 0
            r1.o = r0
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0EYb r0 = r6.o
            if (r0 == 0) goto L29
            X.0EYX r1 = new X.0EYX
            r1.<init>(r0)
            X.0EYk r0 = r6.n
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r0 = r0.LIZJ(r1, r5)
            if (r0 != r3) goto L45
            return r3
        L45:
            r1 = r6
            goto L26
        L47:
            androidx.compose.foundation.HoverableNode$emitExit$1 r5 = new androidx.compose.foundation.HoverableNode$emitExit$1
            r5.<init>(r6, r7)
            goto L12
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableNode.LLFFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        boolean z;
        if (pointerEventPass == PointerEventPass.Main) {
            int i = c373510Edu.LIZJ;
            if (i == 4) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (i != 5) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3, null);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3, null);
        }
    }
}
