package com.bytedance.android.ad.preload.session.generic;

import X.C1561240qcZ;
import X.C1569840qqR;
import X.C1569940qqb;
import X.C1570030qqk;
import X.C1570090qqq;
import X.InterfaceC1570070qqo;
import X.InterfaceC1570080qqp;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.feed.shop.AdGoodsDetailPreloadSessionConfig;
import com.xiaomi.push.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.ConflatedBroadcastChannel;

/* loaded from: classes26.dex */
public final class GenericAdPreloadSession implements InterfaceC1570070qqo, CoroutineScope {
    public final String a;
    public final C1569940qqb b;
    public CoroutineContext c;
    public CompletableJob d;
    public final ConflatedBroadcastChannel<Integer> e;
    public final ConflatedBroadcastChannel<Integer> f;
    public final C1569840qqR g;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    @Override // X.InterfaceC1570070qqo
    public final void clear() {
        LIZIZ("clear");
        BuildersKt__BuildersKt.runBlocking$default(null, new C2427621(null), 1, null);
        this.b.LJI.invoke();
        this.f.offer(0);
    }

    @Override // X.InterfaceC1570070qqo
    public final void release() {
        LIZIZ(BuildConfig.BUILD_TYPE);
        BuildersKt__BuildersKt.runBlocking$default(null, new C2427631(this.c, null), 1, null);
        this.b.LJII.invoke();
        this.e.offer(0);
        this.b.LIZIZ.invoke(this.g);
    }

    @Override // X.InterfaceC1570070qqo
    public final void LIZ() {
        Integer valueOrNull = this.e.getValueOrNull();
        if (valueOrNull == null || (valueOrNull.intValue() != 1 && valueOrNull.intValue() != 2)) {
            LIZIZ("loadFromDisk return diskState is not updating or disk");
            return;
        }
        Integer valueOrNull2 = this.f.getValueOrNull();
        if (valueOrNull2 != null && valueOrNull2.intValue() == 0) {
            this.f.offer(3);
            CompletableJob completableJobSupervisorJob = SupervisorKt.SupervisorJob((Job) this.c.get(Job.Key));
            this.d = completableJobSupervisorJob;
            LIZIZ("loadFromDisk");
            BuildersKt__Builders_commonKt.launch$default(this, this.c.plus(completableJobSupervisorJob), null, new GenericAdPreloadSession$loadFromDisk$2(this, null), 2, null);
            return;
        }
        LIZIZ("loadFromDisk return memoryState is not idle");
    }

    @Override // X.InterfaceC1570070qqo
    public final void checkUpdate() {
        Integer valueOrNull = this.e.getValueOrNull();
        if (valueOrNull != null && valueOrNull.intValue() == 0) {
            this.e.offer(1);
            LIZIZ("checkUpdate to updating state");
            CoroutineContext coroutineContextPlus = this.c.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
            Intrinsics.checkNotNullParameter(coroutineContextPlus, "<set-?>");
            this.c = coroutineContextPlus;
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        LIZIZ("checkUpdate return state is not idle");
    }

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$clear$1", f = "GenericAdPreloadSession.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$clear$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2427621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2427621(Continuation<? super C2427621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GenericAdPreloadSession.this.new C2427621(continuation);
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
                CompletableJob completableJob = GenericAdPreloadSession.this.d;
                if (completableJob == null) {
                    return null;
                }
                this.label = 1;
                if (JobKt.cancelAndJoin(completableJob, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$release$1", f = "GenericAdPreloadSession.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$release$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2427631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CoroutineContext>, Object> {
        public final /* synthetic */ CoroutineContext $adPreloadSessionCoroutineContext;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427631(CoroutineContext coroutineContext, Continuation<? super C2427631> continuation) {
            super(2, continuation);
            this.$adPreloadSessionCoroutineContext = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2427631(this.$adPreloadSessionCoroutineContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CoroutineContext> continuation) {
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
                Job job = (Job) this.$adPreloadSessionCoroutineContext.get(Job.Key);
                if (job != null) {
                    this.label = 1;
                    if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return this.$adPreloadSessionCoroutineContext.minusKey(Job.Key);
        }
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(this.a);
        sb.append("}.STATE(");
        sb.append(this.e.getValueOrNull());
        sb.append(',');
        sb.append(this.f.getValueOrNull());
        sb.append(") ");
        sb.append(str);
        C1561240qcZ.LIZ("AdPreloadSession", StringBuilderCache.release(sb));
    }

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$checkUpdate$1", f = "GenericAdPreloadSession.kt", i = {0}, l = {48, 54}, m = "invokeSuspend", n = {"networkChecker"}, s = {"L$0"})
    /* renamed from: com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$checkUpdate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GenericAdPreloadSession.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            C1570090qqq config;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        ((Job) obj).invokeOnCompletion(new ALambdaS915S0100000_31(GenericAdPreloadSession.this, 1));
                        GenericAdPreloadSession.this.LIZIZ("checkUpdate done");
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                ResultKt.throwOnFailure(obj);
                InterfaceC1570080qqp interfaceC1570080qqp = GenericAdPreloadSession.this.b.LIZLLL;
                if (interfaceC1570080qqp != null && (config = interfaceC1570080qqp.getConfig()) != null) {
                    numBoxInt = Boxing.boxInt(config.LIZIZ);
                } else {
                    numBoxInt = null;
                }
                C1570030qqk c1570030qqk = new C1570030qqk(numBoxInt);
                this.L$0 = c1570030qqk;
                this.label = 1;
                obj = c1570030qqk.LIZ();
                obj2 = c1570030qqk;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                GenericAdPreloadSession.this.LIZIZ("network is too bad");
                GenericAdPreloadSession.this.e.offer(Boxing.boxInt(0));
                C1569840qqR c1569840qqR = GenericAdPreloadSession.this.g;
                obj2.getClass();
                c1569840qqR.LJII(11);
                return Unit.INSTANCE;
            }
            Function1<Continuation<? super Deferred<Unit>>, Object> function1 = GenericAdPreloadSession.this.b.LJ;
            this.L$0 = null;
            this.label = 2;
            obj = function1.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ((Job) obj).invokeOnCompletion(new ALambdaS915S0100000_31(GenericAdPreloadSession.this, 1));
            GenericAdPreloadSession.this.LIZIZ("checkUpdate done");
            return Unit.INSTANCE;
        }
    }

    public GenericAdPreloadSession(String key, AdGoodsDetailPreloadSessionConfig config) {
        CoroutineDispatcher dispatcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.a = key;
        this.b = config;
        this.c = dispatcher;
        this.e = new ConflatedBroadcastChannel<>(0);
        this.f = new ConflatedBroadcastChannel<>(0);
        this.g = new C1569840qqR(key, null);
    }
}
