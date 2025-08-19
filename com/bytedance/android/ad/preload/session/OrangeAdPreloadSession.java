package com.bytedance.android.ad.preload.session;

import X.C1555400qT9;
import X.C1561240qcZ;
import X.C1561400qcp;
import X.C1561420qcr;
import X.C1569840qqR;
import X.C1569930qqa;
import X.C1570030qqk;
import X.InterfaceC1561150qcQ;
import X.InterfaceC1570070qqo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.ConflatedBroadcastChannel;

/* loaded from: classes26.dex */
public final class OrangeAdPreloadSession implements InterfaceC1570070qqo, CoroutineScope {
    public final String a;
    public final List<C1561400qcp> b;
    public final C1569930qqa c;
    public CoroutineContext d;
    public CompletableJob e;
    public final ConflatedBroadcastChannel<Integer> f;
    public final ConflatedBroadcastChannel<Integer> g;
    public final C1569840qqR h;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // X.InterfaceC1570070qqo
    public final void clear() {
        LIZIZ("clear");
        BuildersKt__BuildersKt.runBlocking$default(null, new C2427601(null), 1, null);
        C1555400qT9.LIZ(this.a);
        C1555400qT9.LIZIZ(this.c.LIZ.LJIIJJI);
        this.g.offer(0);
    }

    @Override // X.InterfaceC1570070qqo
    public final void release() {
        LIZIZ(BuildConfig.BUILD_TYPE);
        BuildersKt__BuildersKt.runBlocking$default(null, new C2427611(this.d, null), 1, null);
        this.f.offer(0);
        this.c.LIZIZ.invoke(this.h);
    }

    @Override // X.InterfaceC1570070qqo
    public final void LIZ() {
        Integer valueOrNull = this.f.getValueOrNull();
        if (valueOrNull == null || (valueOrNull.intValue() != 1 && valueOrNull.intValue() != 2)) {
            LIZIZ("loadFromDisk return diskState is not updating or disk");
            return;
        }
        Integer valueOrNull2 = this.g.getValueOrNull();
        if (valueOrNull2 != null && valueOrNull2.intValue() == 0) {
            this.g.offer(3);
            CompletableJob completableJobSupervisorJob = SupervisorKt.SupervisorJob((Job) this.d.get(Job.Key));
            this.e = completableJobSupervisorJob;
            LIZIZ("loadFromDisk");
            BuildersKt__Builders_commonKt.launch$default(this, this.d.plus(completableJobSupervisorJob), null, new OrangeAdPreloadSession$loadFromDisk$2(this, null), 2, null);
            return;
        }
        LIZIZ("loadFromDisk return memoryState is not idle");
    }

    @Override // X.InterfaceC1570070qqo
    public final void checkUpdate() {
        Integer valueOrNull = this.f.getValueOrNull();
        if (valueOrNull != null && valueOrNull.intValue() == 0) {
            this.f.offer(1);
            LIZIZ("checkUpdate to updating state");
            CoroutineContext coroutineContextPlus = this.d.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
            Intrinsics.checkNotNullParameter(coroutineContextPlus, "<set-?>");
            this.d = coroutineContextPlus;
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        LIZIZ("checkUpdate return state is not idle");
    }

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$clear$1", f = "OrangeAdPreloadSession.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$clear$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2427601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2427601(Continuation<? super C2427601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrangeAdPreloadSession.this.new C2427601(continuation);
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
                CompletableJob completableJob = OrangeAdPreloadSession.this.e;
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

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$release$1", f = "OrangeAdPreloadSession.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$release$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2427611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CoroutineContext>, Object> {
        public final /* synthetic */ CoroutineContext $adPreloadSessionCoroutineContext;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2427611(CoroutineContext coroutineContext, Continuation<? super C2427611> continuation) {
            super(2, continuation);
            this.$adPreloadSessionCoroutineContext = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2427611(this.$adPreloadSessionCoroutineContext, continuation);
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
        sb.append(this.f.getValueOrNull());
        sb.append(',');
        sb.append(this.g.getValueOrNull());
        sb.append(") ");
        sb.append(str);
        C1561240qcZ.LIZ("ItemsAdPreloadSession", StringBuilderCache.release(sb));
    }

    @DebugMetadata(c = "com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$checkUpdate$1", f = "OrangeAdPreloadSession.kt", i = {0, 0}, l = {57, 72}, m = "invokeSuspend", n = {"$this$launch", "networkChecker"}, s = {"L$0", "L$1"})
    /* renamed from: com.bytedance.android.ad.preload.session.OrangeAdPreloadSession$checkUpdate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OrangeAdPreloadSession.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Integer numBoxInt;
            C1561420qcr config;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        OrangeAdPreloadSession.this.f.offer(Boxing.boxInt(2));
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                InterfaceC1561150qcQ interfaceC1561150qcQ = OrangeAdPreloadSession.this.c.LJ;
                if (interfaceC1561150qcQ != null && (config = interfaceC1561150qcQ.getConfig()) != null) {
                    numBoxInt = Boxing.boxInt(config.LIZIZ);
                } else {
                    numBoxInt = null;
                }
                C1570030qqk c1570030qqk = new C1570030qqk(numBoxInt);
                this.L$0 = coroutineScope;
                this.L$1 = c1570030qqk;
                this.label = 1;
                obj = c1570030qqk.LIZ();
                obj2 = c1570030qqk;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!((Boolean) obj).booleanValue()) {
                OrangeAdPreloadSession.this.LIZIZ("network is too bad");
                OrangeAdPreloadSession.this.f.offer(Boxing.boxInt(0));
                C1569840qqR c1569840qqR = OrangeAdPreloadSession.this.h;
                obj2.getClass();
                c1569840qqR.LJII(11);
                return Unit.INSTANCE;
            }
            OrangeAdPreloadSession orangeAdPreloadSession = OrangeAdPreloadSession.this;
            List<C1561400qcp> list = orangeAdPreloadSession.b;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OrangeAdPreloadSession$checkUpdate$1$1$1((C1561400qcp) it.next(), orangeAdPreloadSession, null), 3, null));
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            OrangeAdPreloadSession.this.f.offer(Boxing.boxInt(2));
            return Unit.INSTANCE;
        }
    }

    public OrangeAdPreloadSession(String key, List list, C1569930qqa config) {
        CoroutineDispatcher dispatcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.a = key;
        this.b = list;
        this.c = config;
        this.d = dispatcher;
        this.f = new ConflatedBroadcastChannel<>(0);
        this.g = new ConflatedBroadcastChannel<>(0);
        this.h = new C1569840qqR(key, null);
    }
}
