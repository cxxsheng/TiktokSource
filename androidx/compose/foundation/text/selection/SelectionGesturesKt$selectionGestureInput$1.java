package androidx.compose.foundation.text.selection;

import X.C371270EaI;
import X.InterfaceC371230EaE;
import X.InterfaceC371240EaF;
import X.InterfaceC371340EaP;
import X.InterfaceC371350EaQ;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", f = "SelectionGestures.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SelectionGesturesKt$selectionGestureInput$1 extends SuspendLambda implements Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC371350EaQ $mouseSelectionObserver;
    public final /* synthetic */ InterfaceC371340EaP $textDragObserver;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$selectionGestureInput$1(InterfaceC371350EaQ interfaceC371350EaQ, InterfaceC371340EaP interfaceC371340EaP, Continuation<? super SelectionGesturesKt$selectionGestureInput$1> continuation) {
        super(2, continuation);
        this.$mouseSelectionObserver = interfaceC371350EaQ;
        this.$textDragObserver = interfaceC371340EaP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(this.$mouseSelectionObserver, this.$textDragObserver, continuation);
        selectionGesturesKt$selectionGestureInput$1.L$0 = obj;
        return selectionGesturesKt$selectionGestureInput$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371230EaE interfaceC371230EaE, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371230EaE, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC371230EaE interfaceC371230EaE = (InterfaceC371230EaE) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mouseSelectionObserver, new C371270EaI(interfaceC371230EaE.getViewConfiguration()), this.$textDragObserver, null);
            this.label = 1;
            if (ForEachGestureKt.LIZIZ(interfaceC371230EaE, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", i = {0}, l = {100, 106, 108}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
    /* renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<InterfaceC371240EaF, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C371270EaI $clicksCounter;
        public final /* synthetic */ InterfaceC371350EaQ $mouseSelectionObserver;
        public final /* synthetic */ InterfaceC371340EaP $textDragObserver;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC371350EaQ interfaceC371350EaQ, C371270EaI c371270EaI, InterfaceC371340EaP interfaceC371340EaP, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mouseSelectionObserver = interfaceC371350EaQ;
            this.$clicksCounter = c371270EaI;
            this.$textDragObserver = interfaceC371340EaP;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mouseSelectionObserver, this.$clicksCounter, this.$textDragObserver, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC371240EaF interfaceC371240EaF, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(interfaceC371240EaF, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r8 = 3
                r7 = 2
                r0 = 1
                if (r1 == 0) goto L19
                if (r1 == r0) goto L2b
                if (r1 == r7) goto L7d
                if (r1 == r8) goto L7d
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L19:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r6 = r9.L$0
                X.0EaF r6 = (X.InterfaceC371240EaF) r6
                r9.L$0 = r6
                r9.label = r0
                java.lang.Object r10 = androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZ(r6, r9)
                if (r10 != r4) goto L32
                return r4
            L2b:
                java.lang.Object r6 = r9.L$0
                X.0EaF r6 = (X.InterfaceC371240EaF) r6
                kotlin.ResultKt.throwOnFailure(r10)
            L32:
                X.0Edu r10 = (X.C373510Edu) r10
                boolean r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZIZ(r10)
                r5 = 0
                if (r0 == 0) goto L6a
                int r0 = r10.LIZIZ
                r0 = r0 & 33
                if (r0 == 0) goto L6a
                java.util.List<X.0EdT> r3 = r10.LIZ
                int r2 = r3.size()
                r1 = 0
            L48:
                if (r1 >= r2) goto L5b
                java.lang.Object r0 = r3.get(r1)
                X.0EdT r0 = (X.C373240EdT) r0
                boolean r0 = r0.LIZIZ()
                r0 = r0 ^ 1
                if (r0 == 0) goto L6a
                int r1 = r1 + 1
                goto L48
            L5b:
                X.0EaQ r1 = r9.$mouseSelectionObserver
                X.0EaI r0 = r9.$clicksCounter
                r9.L$0 = r5
                r9.label = r7
                java.lang.Object r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZJ(r6, r1, r0, r10, r9)
                if (r0 != r4) goto L80
                return r4
            L6a:
                boolean r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.LIZIZ(r10)
                if (r0 != 0) goto L80
                X.0EaP r0 = r9.$textDragObserver
                r9.L$0 = r5
                r9.label = r8
                java.lang.Object r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.LJ(r6, r0, r10, r9)
                if (r0 != r4) goto L80
                return r4
            L7d:
                kotlin.ResultKt.throwOnFailure(r10)
            L80:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
