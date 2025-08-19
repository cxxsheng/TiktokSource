package androidx.compose.foundation.gestures;

import X.AbstractC371440EaZ;
import X.C0EYM;
import X.C0FKA;
import X.C370940EZl;
import X.C370980EZp;
import X.C371410EaW;
import X.C371510Eag;
import X.C371570Eam;
import X.C373230EdS;
import X.C373240EdT;
import X.C373510Edu;
import X.InterfaceC370670EYk;
import X.InterfaceC371220EaD;
import X.InterfaceC371400EaV;
import X.InterfaceC371480Ead;
import X.InterfaceC372170Ebk;
import X.InterfaceC373440Edn;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes54.dex */
public abstract class AbstractDraggableNode extends C0FKA implements InterfaceC373440Edn, InterfaceC372170Ebk {
    public final InterfaceC371480Ead A;
    public final Channel<AbstractC371440EaZ> B;
    public C370980EZp C;
    public Function1<? super C373240EdT, Boolean> p;
    public boolean q;
    public InterfaceC370670EYk r;
    public Function0<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public Function3<? super CoroutineScope, ? super C0EYM, ? super Continuation<? super Unit>, ? extends Object> f5062t;
    public Function3<? super CoroutineScope, ? super C371510Eag, ? super Continuation<? super Unit>, ? extends Object> u;
    public boolean v = false;
    public final Function1<C373240EdT, Boolean> w = new ALambdaS892S0100000_8(this, 13);
    public final Function0<Boolean> x = new ALambdaS839S0100000_8(this, 14);
    public final C371570Eam y = new C371570Eam();
    public boolean z;

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    public abstract Object LLFII(Function2<? super InterfaceC371220EaD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);

    public abstract Unit LLFZ(InterfaceC371220EaD interfaceC371220EaD, C371410EaW c371410EaW);

    public abstract InterfaceC371400EaV LLI();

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
        this.A.LJJJJI();
    }

    @Override // X.C0FK7
    public final void LJZ() {
        this.z = false;
        LLFFF();
    }

    public final void LLFFF() {
        C370980EZp c370980EZp = this.C;
        if (c370980EZp != null) {
            InterfaceC370670EYk interfaceC370670EYk = this.r;
            if (interfaceC370670EYk != null) {
                interfaceC370670EYk.LIZ(new C370940EZl(c370980EZp));
            }
            this.C = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLIFFJFJJ(kotlinx.coroutines.CoroutineScope r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            if (r0 == 0) goto L6d
            r6 = r10
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r6 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L33
            if (r0 == r3) goto L29
            if (r0 != r7) goto L73
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r9 = r6.L$1
            java.lang.Object r0 = r6.L$0
            androidx.compose.foundation.gestures.AbstractDraggableNode r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L53
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0EZp r2 = r8.C
            if (r2 == 0) goto L50
            X.0EYk r1 = r8.r
            if (r1 == 0) goto L52
            X.0EZl r0 = new X.0EZl
            r0.<init>(r2)
            r6.L$0 = r8
            r6.L$1 = r9
            r6.label = r3
            java.lang.Object r0 = r1.LIZJ(r0, r6)
            if (r0 != r5) goto L52
            return r5
        L50:
            r0 = r8
            goto L55
        L52:
            r0 = r8
        L53:
            r0.C = r4
        L55:
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super X.0Eag, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3 = r0.u
            int r0 = X.C371510Eag.LIZJ
            long r1 = X.C371510Eag.LIZIZ
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            r6.L$0 = r4
            r6.L$1 = r4
            r6.label = r7
            java.lang.Object r0 = r3.invoke(r9, r0, r6)
            if (r0 != r5) goto L26
            return r5
        L6d:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1 r6 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragCancel$1
            r6.<init>(r8, r10)
            goto L12
        L73:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.LLIFFJFJJ(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        this.A.LJJLI(c373510Edu, pointerEventPass, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLII(kotlinx.coroutines.CoroutineScope r9, X.C371420EaX r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            if (r0 == 0) goto La1
            r6 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r6 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 3
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L39
            if (r0 == r3) goto L2b
            if (r0 == r4) goto L73
            if (r0 != r7) goto La8
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r10 = r6.L$2
            X.0EaX r10 = (X.C371420EaX) r10
            java.lang.Object r9 = r6.L$1
            java.lang.Object r2 = r6.L$0
            androidx.compose.foundation.gestures.AbstractDraggableNode r2 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L59
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0EZp r2 = r8.C
            if (r2 == 0) goto L58
            X.0EYk r1 = r8.r
            if (r1 == 0) goto L58
            X.0EZl r0 = new X.0EZl
            r0.<init>(r2)
            r6.L$0 = r8
            r6.L$1 = r9
            r6.L$2 = r10
            r6.label = r3
            java.lang.Object r0 = r1.LIZJ(r0, r6)
            if (r0 != r5) goto L58
            return r5
        L58:
            r2 = r8
        L59:
            X.0EZp r0 = new X.0EZp
            r0.<init>()
            X.0EYk r1 = r2.r
            if (r1 == 0) goto L84
            r6.L$0 = r2
            r6.L$1 = r9
            r6.L$2 = r10
            r6.L$3 = r0
            r6.label = r4
            java.lang.Object r1 = r1.LIZJ(r0, r6)
            if (r1 != r5) goto L84
            return r5
        L73:
            java.lang.Object r0 = r6.L$3
            X.0EZp r0 = (X.C370980EZp) r0
            java.lang.Object r10 = r6.L$2
            X.0EaX r10 = (X.C371420EaX) r10
            java.lang.Object r9 = r6.L$1
            java.lang.Object r2 = r6.L$0
            androidx.compose.foundation.gestures.AbstractDraggableNode r2 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L84:
            r2.C = r0
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super X.0EYM, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4 = r2.f5062t
            long r2 = r10.LIZ
            X.0EYM r1 = new X.0EYM
            r1.<init>(r2)
            r0 = 0
            r6.L$0 = r0
            r6.L$1 = r0
            r6.L$2 = r0
            r6.L$3 = r0
            r6.label = r7
            java.lang.Object r0 = r4.invoke(r9, r1, r6)
            if (r0 != r5) goto L28
            return r5
        La1:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1 r6 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStart$1
            r6.<init>(r8, r11)
            goto L12
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.LLII(kotlinx.coroutines.CoroutineScope, X.0EaX, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLIIII(kotlinx.coroutines.CoroutineScope r9, X.C371450Eaa r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            if (r0 == 0) goto L73
            r6 = r11
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r6 = (androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L37
            if (r0 == r3) goto L29
            if (r0 != r7) goto L79
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r10 = r6.L$2
            X.0Eaa r10 = (X.C371450Eaa) r10
            java.lang.Object r9 = r6.L$1
            java.lang.Object r0 = r6.L$0
            androidx.compose.foundation.gestures.AbstractDraggableNode r0 = (androidx.compose.foundation.gestures.AbstractDraggableNode) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L59
        L37:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0EZp r2 = r8.C
            if (r2 == 0) goto L56
            X.0EYk r1 = r8.r
            if (r1 == 0) goto L58
            X.0EZm r0 = new X.0EZm
            r0.<init>(r2)
            r6.L$0 = r8
            r6.L$1 = r9
            r6.L$2 = r10
            r6.label = r3
            java.lang.Object r0 = r1.LIZJ(r0, r6)
            if (r0 != r5) goto L58
            return r5
        L56:
            r0 = r8
            goto L5b
        L58:
            r0 = r8
        L59:
            r0.C = r4
        L5b:
            kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super X.0Eag, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3 = r0.u
            long r1 = r10.LIZ
            X.0Eag r0 = new X.0Eag
            r0.<init>(r1)
            r6.L$0 = r4
            r6.L$1 = r4
            r6.L$2 = r4
            r6.label = r7
            java.lang.Object r0 = r3.invoke(r9, r0, r6)
            if (r0 != r5) goto L26
            return r5
        L73:
            androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1 r6 = new androidx.compose.foundation.gestures.AbstractDraggableNode$processDragStop$1
            r6.<init>(r8, r11)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractDraggableNode.LLIIII(kotlinx.coroutines.CoroutineScope, X.0Eaa, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AbstractDraggableNode(Function1 function1, boolean z, InterfaceC370670EYk interfaceC370670EYk, Function0 function0, Function3 function3, Function3 function32) {
        this.p = function1;
        this.q = z;
        this.r = interfaceC370670EYk;
        this.s = function0;
        this.f5062t = function3;
        this.u = function32;
        AbstractDraggableNode$pointerInputNode$1 abstractDraggableNode$pointerInputNode$1 = new AbstractDraggableNode$pointerInputNode$1(this, null);
        C373510Edu c373510Edu = C373230EdS.LIZ;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(abstractDraggableNode$pointerInputNode$1);
        LLFF(suspendingPointerInputModifierNodeImpl);
        this.A = suspendingPointerInputModifierNodeImpl;
        this.B = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
    }
}
