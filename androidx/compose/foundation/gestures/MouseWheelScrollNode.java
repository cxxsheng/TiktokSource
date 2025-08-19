package androidx.compose.foundation.gestures;

import X.C0FKA;
import X.C371110Ea2;
import X.C373230EdS;
import X.C373510Edu;
import X.InterfaceC371230EaE;
import X.InterfaceC371240EaF;
import X.InterfaceC372170Ebk;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class MouseWheelScrollNode extends C0FKA implements InterfaceC372170Ebk {
    public final ScrollingLogic p;
    public C371110Ea2 q;

    @Override // X.C0FK7
    public final void LJLZ() {
        this.q = C371110Ea2.LIZ;
    }

    public MouseWheelScrollNode(ScrollingLogic scrollingLogic) {
        this.p = scrollingLogic;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        C373510Edu c373510Edu = C373230EdS.LIZ;
        LLFF(new SuspendingPointerInputModifierNodeImpl(anonymousClass1));
    }

    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1", f = "Scrollable.kt", i = {}, l = {669}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MouseWheelScrollNode.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
                C00031 c00031 = new C00031(MouseWheelScrollNode.this, null);
                this.label = 1;
                if (interfaceC371230EaE.LJJL(c00031, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1", f = "Scrollable.kt", i = {0}, l = {671}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        /* renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00031 extends RestrictedSuspendLambda implements Function2<InterfaceC371240EaF, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ MouseWheelScrollNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00031(MouseWheelScrollNode mouseWheelScrollNode, Continuation<? super C00031> continuation) {
                super(2, continuation);
                this.this$0 = mouseWheelScrollNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00031 c00031 = new C00031(this.this$0, continuation);
                c00031.L$0 = obj;
                return c00031;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC371240EaF interfaceC371240EaF, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(interfaceC371240EaF, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00a9 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x002f A[EDGE_INSN: B:23:0x002f->B:11:0x002f BREAK  A[LOOP:0: B:7:0x001c->B:10:0x002c], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a7 -> B:6:0x0012). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r14.label
                    r6 = 1
                    if (r0 == 0) goto L98
                    if (r0 != r6) goto Laa
                    java.lang.Object r5 = r14.L$0
                    X.0EaF r5 = (X.InterfaceC371240EaF) r5
                    kotlin.ResultKt.throwOnFailure(r15)
                L12:
                    X.0Edu r15 = (X.C373510Edu) r15
                    java.util.List<X.0EdT> r3 = r15.LIZ
                    int r2 = r3.size()
                    r4 = 0
                    r1 = 0
                L1c:
                    if (r1 >= r2) goto L2f
                    java.lang.Object r0 = r3.get(r1)
                    X.0EdT r0 = (X.C373240EdT) r0
                    boolean r0 = r0.LIZIZ()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L9f
                    int r1 = r1 + 1
                    goto L1c
                L2f:
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r0 = r14.this$0
                    X.0Ea2 r0 = r0.q
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    androidx.compose.foundation.gestures.MouseWheelScrollNode r8 = r14.this$0
                    r5.LIZ()
                    r0.getClass()
                    java.util.List<X.0EdT> r9 = r15.LIZ
                    long r0 = X.C0EYM.LIZIZ
                    X.0EYM r2 = new X.0EYM
                    r2.<init>(r0)
                    int r11 = r9.size()
                    r10 = 0
                L4c:
                    if (r10 >= r11) goto L64
                    java.lang.Object r0 = r9.get(r10)
                    X.0EdT r0 = (X.C373240EdT) r0
                    long r2 = r2.LIZ
                    long r0 = r0.LJIIIZ
                    long r0 = X.C0EYM.LJII(r2, r0)
                    X.0EYM r2 = new X.0EYM
                    r2.<init>(r0)
                    int r10 = r10 + 1
                    goto L4c
                L64:
                    long r0 = r2.LIZ
                    r2 = 64
                    float r2 = (float) r2
                    float r2 = r5.LJJLIIIJJIZ(r2)
                    float r2 = -r2
                    long r0 = X.C0EYM.LJIIIIZZ(r2, r0)
                    androidx.compose.foundation.gestures.ScrollingLogic r2 = r8.p
                    kotlinx.coroutines.CoroutineScope r8 = r8.LJLLJ()
                    r9 = 0
                    androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1 r11 = new androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1
                    r11.<init>(r2, r0, r9)
                    r12 = 3
                    r10 = r9
                    r13 = r9
                    kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
                    java.util.List<X.0EdT> r2 = r15.LIZ
                    int r1 = r2.size()
                L8a:
                    if (r4 >= r1) goto L9f
                    java.lang.Object r0 = r2.get(r4)
                    X.0EdT r0 = (X.C373240EdT) r0
                    r0.LIZ()
                    int r4 = r4 + 1
                    goto L8a
                L98:
                    kotlin.ResultKt.throwOnFailure(r15)
                    java.lang.Object r5 = r14.L$0
                    X.0EaF r5 = (X.InterfaceC371240EaF) r5
                L9f:
                    r14.L$0 = r5
                    r14.label = r6
                    java.lang.Object r15 = androidx.compose.foundation.gestures.ScrollableKt.LIZ(r5, r14)
                    if (r15 != r7) goto L12
                    return r7
                Laa:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollNode.AnonymousClass1.C00031.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }
}
