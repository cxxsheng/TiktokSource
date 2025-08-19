package androidx.compose.ui.input.nestedscroll;

import X.AbstractC372100Ebd;
import X.C0EYM;
import X.C0FK7;
import X.C372040EbX;
import X.C372050EbY;
import X.C372070Eba;
import X.C390070FBa;
import X.InterfaceC372020EbV;
import X.InterfaceC372140Ebh;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class NestedScrollNode extends C0FK7 implements InterfaceC372140Ebh, InterfaceC372020EbV {
    public InterfaceC372020EbV n;
    public NestedScrollDispatcher o;
    public final C372050EbY p;

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return this.p;
    }

    @Override // X.C0FK7
    public final void LJZ() {
        NestedScrollDispatcher nestedScrollDispatcher = this.o;
        if (nestedScrollDispatcher.LIZ == this) {
            nestedScrollDispatcher.LIZ = null;
        }
    }

    public final InterfaceC372020EbV LLFFF() {
        if (this.f1548m) {
            return (InterfaceC372020EbV) C390070FBa.LIZ(this, NestedScrollNodeKt.LIZ);
        }
        return null;
    }

    @Override // X.C0FK7
    public final void LJLZ() {
        NestedScrollDispatcher nestedScrollDispatcher = this.o;
        nestedScrollDispatcher.LIZ = this;
        nestedScrollDispatcher.LIZIZ = new ALambdaS839S0100000_8(this, 42);
        this.o.LIZJ = LJLLJ();
    }

    public final CoroutineScope LLFF() {
        NestedScrollNode nestedScrollNode;
        if (this.f1548m && (nestedScrollNode = (NestedScrollNode) C390070FBa.LIZ(this, NestedScrollNodeKt.LIZ)) != null) {
            return nestedScrollNode.LLFF();
        }
        CoroutineScope coroutineScope = this.o.LIZJ;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public NestedScrollNode(InterfaceC372020EbV interfaceC372020EbV, NestedScrollDispatcher nestedScrollDispatcher) {
        this.n = interfaceC372020EbV;
        this.o = nestedScrollDispatcher == null ? new NestedScrollDispatcher() : nestedScrollDispatcher;
        this.p = C372040EbX.LIZ(TuplesKt.to(NestedScrollNodeKt.LIZ, this));
    }

    @Override // X.InterfaceC372020EbV
    public final long LJJLIIIJL(int i, long j) {
        long jLJJLIIIJL;
        InterfaceC372020EbV interfaceC372020EbVLLFFF = LLFFF();
        if (interfaceC372020EbVLLFFF != null) {
            jLJJLIIIJL = interfaceC372020EbVLLFFF.LJJLIIIJL(i, j);
        } else {
            int i2 = C0EYM.LJ;
            jLJJLIIIJL = C0EYM.LIZIZ;
        }
        return C0EYM.LJII(jLJJLIIIJL, this.n.LJJLIIIJL(i, C0EYM.LJI(j, jLJJLIIIJL)));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // X.InterfaceC372020EbV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLIL(long r10, kotlin.coroutines.Continuation<? super X.C371510Eag> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L74
            r7 = r12
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r7 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 2
            r1 = 1
            if (r0 == 0) goto L3f
            if (r0 == r1) goto L35
            if (r0 != r6) goto L7a
            long r3 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            X.0Eag r2 = (X.C371510Eag) r2
            long r0 = r2.LIZ
            long r1 = X.C371510Eag.LJ(r3, r0)
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L35:
            long r10 = r7.J$0
            java.lang.Object r0 = r7.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r0
            kotlin.ResultKt.throwOnFailure(r2)
            goto L5c
        L3f:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0EbV r0 = r9.LLFFF()
            if (r0 == 0) goto L55
            r7.L$0 = r9
            r7.J$0 = r10
            r7.label = r1
            java.lang.Object r2 = r0.LJLIL(r10, r7)
            if (r2 != r8) goto L5b
            return r8
        L55:
            int r0 = X.C371510Eag.LIZJ
            long r3 = X.C371510Eag.LIZIZ
            r0 = r9
            goto L60
        L5b:
            r0 = r9
        L5c:
            X.0Eag r2 = (X.C371510Eag) r2
            long r3 = r2.LIZ
        L60:
            X.0EbV r5 = r0.n
            long r1 = X.C371510Eag.LIZLLL(r10, r3)
            r0 = 0
            r7.L$0 = r0
            r7.J$0 = r3
            r7.label = r6
            java.lang.Object r2 = r5.LJLIL(r1, r7)
            if (r2 != r8) goto L27
            return r8
        L74:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r7 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            r7.<init>(r9, r12)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.LJLIL(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC372020EbV
    public final long LJJLIIIJLLLLLLLZ(int i, long j, long j2) {
        long jLJJLIIIJLLLLLLLZ;
        long jLJJLIIIJLLLLLLLZ2 = this.n.LJJLIIIJLLLLLLLZ(i, j, j2);
        InterfaceC372020EbV interfaceC372020EbVLLFFF = LLFFF();
        if (interfaceC372020EbVLLFFF != null) {
            jLJJLIIIJLLLLLLLZ = interfaceC372020EbVLLFFF.LJJLIIIJLLLLLLLZ(i, C0EYM.LJII(j, jLJJLIIIJLLLLLLLZ2), C0EYM.LJI(j2, jLJJLIIIJLLLLLLLZ2));
        } else {
            int i2 = C0EYM.LJ;
            jLJJLIIIJLLLLLLLZ = C0EYM.LIZIZ;
        }
        return C0EYM.LJII(jLJJLIIIJLLLLLLLZ2, jLJJLIIIJLLLLLLLZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    @Override // X.InterfaceC372020EbV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLJJL(long r12, long r14, kotlin.coroutines.Continuation<? super X.C371510Eag> r16) {
        /*
            r11 = this;
            r3 = r16
            r6 = r12
            r8 = r14
            boolean r0 = r3 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            if (r0 == 0) goto L7f
            r10 = r3
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r10 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7f
            int r2 = r2 - r1
            r10.label = r2
        L16:
            java.lang.Object r5 = r10.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L45
            if (r1 == r0) goto L39
            if (r1 != r2) goto L85
            long r0 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r5)
        L2b:
            X.0Eag r5 = (X.C371510Eag) r5
            long r2 = r5.LIZ
        L2f:
            long r1 = X.C371510Eag.LJ(r0, r2)
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            return r0
        L39:
            long r8 = r10.J$1
            long r6 = r10.J$0
            java.lang.Object r4 = r10.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r4 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5a
        L45:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0EbV r5 = r11.n
            r10.L$0 = r11
            r10.J$0 = r6
            r10.J$1 = r8
            r10.label = r0
            java.lang.Object r5 = r5.LJLJJL(r6, r8, r10)
            if (r5 != r3) goto L59
            return r3
        L59:
            r4 = r11
        L5a:
            X.0Eag r5 = (X.C371510Eag) r5
            long r0 = r5.LIZ
            X.0EbV r5 = r4.LLFFF()
            if (r5 == 0) goto L7a
            long r6 = X.C371510Eag.LJ(r6, r0)
            long r8 = X.C371510Eag.LIZLLL(r8, r0)
            r4 = 0
            r10.L$0 = r4
            r10.J$0 = r0
            r10.label = r2
            java.lang.Object r5 = r5.LJLJJL(r6, r8, r10)
            if (r5 != r3) goto L2b
            return r3
        L7a:
            int r2 = X.C371510Eag.LIZJ
            long r2 = X.C371510Eag.LIZIZ
            goto L2f
        L7f:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r10 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            r10.<init>(r11, r3)
            goto L16
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.LJLJJL(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
