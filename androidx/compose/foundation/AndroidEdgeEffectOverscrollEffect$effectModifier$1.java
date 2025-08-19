package androidx.compose.foundation;

import X.InterfaceC371230EaE;
import X.InterfaceC371240EaF;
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

@DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1", f = "AndroidOverscroll.android.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AndroidEdgeEffectOverscrollEffect$effectModifier$1 extends SuspendLambda implements Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AndroidEdgeEffectOverscrollEffect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEdgeEffectOverscrollEffect$effectModifier$1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Continuation<? super AndroidEdgeEffectOverscrollEffect$effectModifier$1> continuation) {
        super(2, continuation);
        this.this$0 = androidEdgeEffectOverscrollEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidEdgeEffectOverscrollEffect$effectModifier$1 androidEdgeEffectOverscrollEffect$effectModifier$1 = new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this.this$0, continuation);
        androidEdgeEffectOverscrollEffect$effectModifier$1.L$0 = obj;
        return androidEdgeEffectOverscrollEffect$effectModifier$1;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (ForEachGestureKt.LIZIZ(interfaceC371230EaE, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1$1", f = "AndroidOverscroll.android.kt", i = {0, 1}, l = {321, 325}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
    /* renamed from: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<InterfaceC371240EaF, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ AndroidEdgeEffectOverscrollEffect this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = androidEdgeEffectOverscrollEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
        /* JADX WARN: Path cross not found for [B:23:0x0061, B:25:0x0069], limit reached: 47 */
        /* JADX WARN: Path cross not found for [B:25:0x0069, B:23:0x0061], limit reached: 47 */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00cc A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x005c A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ca -> B:7:0x0016). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r13.label
                r1 = 0
                r5 = 2
                r0 = 1
                if (r2 == 0) goto L8d
                if (r2 == r0) goto La3
                if (r2 != r5) goto Lcd
                java.lang.Object r4 = r13.L$0
                X.0EaF r4 = (X.InterfaceC371240EaF) r4
                kotlin.ResultKt.throwOnFailure(r14)
            L16:
                X.0Edu r14 = (X.C373510Edu) r14
                java.util.List<X.0EdT> r8 = r14.LIZ
                java.util.ArrayList r7 = new java.util.ArrayList
                int r0 = r8.size()
                r7.<init>(r0)
                int r3 = r8.size()
                r2 = 0
            L28:
                if (r2 >= r3) goto L3b
                java.lang.Object r1 = r8.get(r2)
                r0 = r1
                X.0EdT r0 = (X.C373240EdT) r0
                boolean r0 = r0.LIZLLL
                if (r0 == 0) goto L38
                r7.add(r1)
            L38:
                int r2 = r2 + 1
                goto L28
            L3b:
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r12 = r13.this$0
                int r11 = r7.size()
                r10 = 0
            L42:
                if (r10 >= r11) goto L5c
                java.lang.Object r8 = r7.get(r10)
                r0 = r8
                X.0EdT r0 = (X.C373240EdT) r0
                long r2 = r0.LIZ
                X.0Ea1 r1 = r12.LJIIZILJ
                boolean r0 = r1 instanceof X.C371100Ea1
                if (r0 == 0) goto L59
                long r0 = r1.LIZ
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 == 0) goto L5d
            L59:
                int r10 = r10 + 1
                goto L42
            L5c:
                r8 = 0
            L5d:
                X.0EdT r8 = (X.C373240EdT) r8
                if (r8 != 0) goto L69
                java.lang.Object r8 = kotlin.collections.CollectionsKt.firstOrNull(r7)
                X.0EdT r8 = (X.C373240EdT) r8
                if (r8 == 0) goto L7d
            L69:
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r3 = r13.this$0
                long r0 = r8.LIZ
                X.0Ea1 r2 = new X.0Ea1
                r2.<init>(r0)
                r3.LJIIZILJ = r2
                long r0 = r8.LIZJ
                X.0EYM r2 = new X.0EYM
                r2.<init>(r0)
                r3.LIZIZ = r2
            L7d:
                boolean r0 = r7.isEmpty()
                r0 = r0 ^ 1
                if (r0 != 0) goto Lc0
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r1 = r13.this$0
                r0 = 0
                r1.LJIIZILJ = r0
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L8d:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r4 = r13.L$0
                X.0EaF r4 = (X.InterfaceC371240EaF) r4
                r13.L$0 = r4
                r13.label = r0
                kotlin.jvm.functions.Function3<X.0EZu, X.0EYM, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = androidx.compose.foundation.gestures.TapGestureDetectorKt.LIZ
                androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r14 = androidx.compose.foundation.gestures.TapGestureDetectorKt.LIZ(r4, r1, r0, r13)
                if (r14 != r6) goto Laa
                return r6
            La3:
                java.lang.Object r4 = r13.L$0
                X.0EaF r4 = (X.InterfaceC371240EaF) r4
                kotlin.ResultKt.throwOnFailure(r14)
            Laa:
                X.0EdT r14 = (X.C373240EdT) r14
                androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r3 = r13.this$0
                long r1 = r14.LIZ
                X.0Ea1 r0 = new X.0Ea1
                r0.<init>(r1)
                r3.LJIIZILJ = r0
                long r1 = r14.LIZJ
                X.0EYM r0 = new X.0EYM
                r0.<init>(r1)
                r3.LIZIZ = r0
            Lc0:
                r13.L$0 = r4
                r13.label = r5
                androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r14 = r4.LJJJJ(r0, r13)
                if (r14 != r6) goto L16
                return r6
            Lcd:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
