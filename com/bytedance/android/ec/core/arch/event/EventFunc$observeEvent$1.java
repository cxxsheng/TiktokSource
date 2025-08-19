package com.bytedance.android.ec.core.arch.event;

import X.C2332908yK;
import X.C2333208yN;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.arch.event.EventFunc$observeEvent$1", f = "EventFunc.kt", i = {}, l = {BaseNotice.CREATOR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EventFunc$observeEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $block;
    public final /* synthetic */ CoroutineContext $dispatcher;
    public final /* synthetic */ LifecycleOwner $lifecycleOwnerNotNull;
    public final /* synthetic */ C2332908yK $sharedFlow;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventFunc$observeEvent$1(LifecycleOwner lifecycleOwner, C2332908yK c2332908yK, CoroutineContext coroutineContext, Function1<Object, Unit> function1, Continuation<? super EventFunc$observeEvent$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwnerNotNull = lifecycleOwner;
        this.$sharedFlow = c2332908yK;
        this.$dispatcher = coroutineContext;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventFunc$observeEvent$1(this.$lifecycleOwnerNotNull, this.$sharedFlow, this.$dispatcher, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.ec.core.arch.event.EventFunc$observeEvent$1$1", f = "EventFunc.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ec.core.arch.event.EventFunc$observeEvent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Object, Unit> $block;
        public final /* synthetic */ CoroutineContext $dispatcher;
        public final /* synthetic */ C2332908yK $sharedFlow;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C2332908yK c2332908yK, CoroutineContext coroutineContext, Function1<Object, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sharedFlow = c2332908yK;
            this.$dispatcher = coroutineContext;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sharedFlow, this.$dispatcher, this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                C2332908yK c2332908yK = this.$sharedFlow;
                Intrinsics.checkNotNull(c2332908yK);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.$dispatcher, null, new EventFunc$collect$1(c2332908yK, this.$block, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            LifecycleOwner lifecycleOwner = this.$lifecycleOwnerNotNull;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sharedFlow, this.$dispatcher, this.$block, null);
            this.label = 1;
            if (C2333208yN.LIZ(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
