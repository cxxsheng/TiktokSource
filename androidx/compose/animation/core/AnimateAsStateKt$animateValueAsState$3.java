package androidx.compose.animation.core;

import X.C0EV9;
import X.C386310EyY;
import X.InterfaceC386000Ey3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3", f = "AnimateAsState.kt", i = {0}, l = {419}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class AnimateAsStateKt$animateValueAsState$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0EV9<InterfaceC386000Ey3<T>> $animSpec$delegate;
    public final /* synthetic */ Animatable<T, V> $animatable;
    public final /* synthetic */ Channel<T> $channel;
    public final /* synthetic */ C0EV9<Function1<T, Unit>> $listener$delegate;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimateAsStateKt$animateValueAsState$3(Channel<T> channel, Animatable<T, V> animatable, C0EV9<? extends InterfaceC386000Ey3<T>> c0ev9, C0EV9<? extends Function1<? super T, Unit>> c0ev92, Continuation<? super AnimateAsStateKt$animateValueAsState$3> continuation) {
        super(2, continuation);
        this.$channel = channel;
        this.$animatable = animatable;
        this.$animSpec$delegate = c0ev9;
        this.$listener$delegate = c0ev92;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnimateAsStateKt$animateValueAsState$3 animateAsStateKt$animateValueAsState$3 = new AnimateAsStateKt$animateValueAsState$3(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
        animateAsStateKt$animateValueAsState$3.L$0 = obj;
        return animateAsStateKt$animateValueAsState$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0EV9<InterfaceC386000Ey3<T>> $animSpec$delegate;
        public final /* synthetic */ Animatable<T, V> $animatable;
        public final /* synthetic */ C0EV9<Function1<T, Unit>> $listener$delegate;
        public final /* synthetic */ T $newTarget;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(T t2, Animatable<T, V> animatable, C0EV9<? extends InterfaceC386000Ey3<T>> c0ev9, C0EV9<? extends Function1<? super T, Unit>> c0ev92, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$newTarget = t2;
            this.$animatable = animatable;
            this.$animSpec$delegate = c0ev9;
            this.$listener$delegate = c0ev92;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$newTarget, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (!Intrinsics.areEqual(this.$newTarget, this.$animatable.LJ.getValue())) {
                    Animatable<T, V> animatable = this.$animatable;
                    T t2 = this.$newTarget;
                    C0EV9<InterfaceC386000Ey3<T>> c0ev9 = this.$animSpec$delegate;
                    C386310EyY<Float> c386310EyY = AnimateAsStateKt.LIZ;
                    InterfaceC386000Ey3 interfaceC386000Ey3 = (InterfaceC386000Ey3) c0ev9.getValue();
                    this.label = 1;
                    if (Animatable.LIZ(animatable, t2, interfaceC386000Ey3, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            C0EV9<Function1<T, Unit>> c0ev92 = this.$listener$delegate;
            C386310EyY<Float> c386310EyY2 = AnimateAsStateKt.LIZ;
            Function1 function1 = (Function1) c0ev92.getValue();
            if (function1 != null) {
                function1.invoke(this.$animatable.LIZLLL());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:6:0x001a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r18
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r4 = r17
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L55
            if (r0 != r2) goto L66
            java.lang.Object r0 = r4.L$1
            kotlinx.coroutines.channels.ChannelIterator r0 = (kotlinx.coroutines.channels.ChannelIterator) r0
            java.lang.Object r11 = r4.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            kotlin.ResultKt.throwOnFailure(r1)
        L1a:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L63
            java.lang.Object r6 = r0.next()
            kotlinx.coroutines.channels.Channel<T> r1 = r4.$channel
            java.lang.Object r1 = r1.mo3518tryReceivePtdJZtk()
            java.lang.Object r1 = kotlinx.coroutines.channels.ChannelResult.m3529getOrNullimpl(r1)
            if (r1 == 0) goto L33
            r6 = r1
        L33:
            r10 = 0
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r5 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
            androidx.compose.animation.core.Animatable<T, V> r7 = r4.$animatable
            X.0EV9<X.0Ey3<T>> r8 = r4.$animSpec$delegate
            X.0EV9<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r9 = r4.$listener$delegate
            r5.<init>(r6, r7, r8, r9, r10)
            r15 = 3
            r12 = r10
            r13 = r10
            r14 = r5
            r16 = r10
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
        L48:
            r4.L$0 = r11
            r4.L$1 = r0
            r4.label = r2
            java.lang.Object r1 = r0.hasNext(r4)
            if (r1 != r3) goto L1a
            return r3
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r11 = r4.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            kotlinx.coroutines.channels.Channel<T> r0 = r4.$channel
            kotlinx.coroutines.channels.ChannelIterator r0 = r0.iterator()
            goto L48
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
