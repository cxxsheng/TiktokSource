package com.bytedance.android.ec.sdk.initalizer;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class ECBizInitializer$Companion$toInitRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CoroutineContext a;
    public final /* synthetic */ ECBizInitializer[] b;

    public ECBizInitializer$Companion$toInitRunnable$1(CoroutineContext coroutineContext, ECBizInitializer[] eCBizInitializerArr) {
        this.a = coroutineContext;
        this.b = eCBizInitializerArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        CoroutineContext coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = this.a;
        if (coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault == null) {
            coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, null, new AnonymousClass1(this.b, null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$Companion$toInitRunnable$1$1", f = "ECBizInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$Companion$toInitRunnable$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ECBizInitializer[] $this_toInitRunnable;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ECBizInitializer[] eCBizInitializerArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_toInitRunnable = eCBizInitializerArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_toInitRunnable, continuation);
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
                for (ECBizInitializer eCBizInitializer : this.$this_toInitRunnable) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ECBizInitializer$Companion$toInitRunnable$1$1$1$1(eCBizInitializer, null), 3, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
