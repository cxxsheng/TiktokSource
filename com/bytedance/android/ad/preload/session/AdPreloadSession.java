package com.bytedance.android.ad.preload.session;

import X.C1561240qcZ;
import X.C1561420qcr;
import X.C1569840qqR;
import X.C1569930qqa;
import X.InterfaceC1561150qcQ;
import X.InterfaceC1570070qqo;
import Y.ARunnableS163S0200000_31;
import com.bytedance.android.ad.preload.gecko.GeckoDelegate;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1;
import com.bytedance.android.ad.preload.session.AdPreloadSession$clear$clearRunnable$1$1;
import com.bytedance.android.ad.preload.session.AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1;
import com.bytedance.android.ad.preload.session.AdPreloadSession$release$releaseRunnable$1$1;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.ConflatedBroadcastChannel;

/* loaded from: classes26.dex */
public final class AdPreloadSession implements InterfaceC1570070qqo, CoroutineScope {
    public static final /* synthetic */ int n = 0;
    public final String a;
    public final C1569930qqa b;
    public final String c;
    public CoroutineContext d;
    public CompletableJob e;
    public final ConflatedBroadcastChannel<Integer> f;
    public final ConflatedBroadcastChannel<Integer> g;
    public final C1569840qqR h;
    public GeckoDelegate i;
    public final Lazy j;
    public final Lazy k;
    public PthreadHandlerThreadV2 l;

    /* renamed from: m, reason: collision with root package name */
    public TransmitHandler f5255m;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    public final InterfaceC1561150qcQ LIZIZ() {
        return (InterfaceC1561150qcQ) this.j.getValue();
    }

    @Override // X.InterfaceC1570070qqo
    public final void clear() {
        C1561420qcr config;
        LIZJ("clear");
        Runnable runnable = new Runnable() { // from class: X.0qqS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                Object obj2 = null;
                BuildersKt__BuildersKt.runBlocking$default(null, new AdPreloadSession$clear$clearRunnable$1$1(this.a, null), 1, null);
                HashMap<String, Object> map = this.a.b.LJI;
                if (map == null) {
                    obj = null;
                } else {
                    obj = map.get("disable_unselect_clear_res");
                }
                if (obj instanceof Boolean) {
                    obj2 = obj;
                }
                if (!Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                    C1555400qT9.LIZ(this.a.a);
                    C1555400qT9.LIZIZ(this.a.b.LIZ.LJIIJJI);
                }
                this.a.g.offer(0);
            }
        };
        InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = LIZIZ();
        if (interfaceC1561150qcQLIZIZ != null && (config = interfaceC1561150qcQLIZIZ.getConfig()) != null && config.LJFF) {
            TransmitHandler transmitHandler = this.f5255m;
            if (transmitHandler != null) {
                transmitHandler.post(runnable);
                return;
            }
            return;
        }
        runnable.run();
    }

    @Override // X.InterfaceC1570070qqo
    public final void release() {
        C1561420qcr config;
        LIZJ(BuildConfig.BUILD_TYPE);
        Runnable runnable = new Runnable() { // from class: X.0qqT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BuildersKt__BuildersKt.runBlocking$default(null, new AdPreloadSession$release$releaseRunnable$1$1(this.a.d, null), 1, null);
                C1555400qT9.LIZ(this.a.a);
                C1555400qT9.LIZIZ(this.a.b.LIZ.LJIIJJI);
                this.a.f.offer(0);
                AdPreloadSession adPreloadSession = this.a;
                adPreloadSession.b.LIZIZ.invoke(adPreloadSession.h);
            }
        };
        InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = LIZIZ();
        if (interfaceC1561150qcQLIZIZ != null && (config = interfaceC1561150qcQLIZIZ.getConfig()) != null && config.LJFF) {
            TransmitHandler transmitHandler = this.f5255m;
            if (transmitHandler != null) {
                transmitHandler.post(new ARunnableS163S0200000_31(runnable, this, 0));
                return;
            }
            return;
        }
        runnable.run();
    }

    @Override // X.InterfaceC1570070qqo
    public final void LIZ() {
        C1561420qcr config;
        Integer valueOrNull = this.f.getValueOrNull();
        if (valueOrNull == null || (valueOrNull.intValue() != 1 && valueOrNull.intValue() != 2)) {
            LIZJ("loadFromDisk return diskState is not updating or disk");
            return;
        }
        Integer valueOrNull2 = this.g.getValueOrNull();
        if (valueOrNull2 != null && valueOrNull2.intValue() == 0) {
            this.g.offer(3);
            Runnable runnable = new Runnable() { // from class: X.0qqU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CompletableJob completableJobSupervisorJob = SupervisorKt.SupervisorJob((Job) this.a.d.get(Job.Key));
                    AdPreloadSession adPreloadSession = this.a;
                    adPreloadSession.e = completableJobSupervisorJob;
                    adPreloadSession.LIZJ("loadFromDisk");
                    AdPreloadSession adPreloadSession2 = this.a;
                    BuildersKt__Builders_commonKt.launch$default(adPreloadSession2, adPreloadSession2.d.plus(completableJobSupervisorJob), null, new AdPreloadSession$loadFromDisk$loadFromDiskJobRunnable$1$1(this.a, null), 2, null);
                }
            };
            InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = LIZIZ();
            if (interfaceC1561150qcQLIZIZ != null && (config = interfaceC1561150qcQLIZIZ.getConfig()) != null && config.LJFF) {
                TransmitHandler transmitHandler = this.f5255m;
                if (transmitHandler != null) {
                    transmitHandler.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
            return;
        }
        LIZJ("loadFromDisk return memoryState is not idle");
    }

    @Override // X.InterfaceC1570070qqo
    public final void checkUpdate() {
        C1561420qcr config;
        Integer valueOrNull = this.f.getValueOrNull();
        if (valueOrNull != null && valueOrNull.intValue() == 0) {
            if (GeckoGlobalManager.inst().getGlobalConfig() != null) {
                this.f.offer(1);
                Runnable runnable = new Runnable() { // from class: X.0qqV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ("checkUpdate to updating state");
                        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
                        AdPreloadSession adPreloadSession = this.a;
                        CoroutineContext coroutineContextPlus = adPreloadSession.d.plus(completableJobSupervisorJob$default);
                        Intrinsics.checkNotNullParameter(coroutineContextPlus, "<set-?>");
                        adPreloadSession.d = coroutineContextPlus;
                        AdPreloadSession adPreloadSession2 = this.a;
                        BuildersKt__Builders_commonKt.launch$default(adPreloadSession2, null, null, new AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1(adPreloadSession2, null), 3, null);
                    }
                };
                InterfaceC1561150qcQ interfaceC1561150qcQLIZIZ = LIZIZ();
                if (interfaceC1561150qcQLIZIZ != null && (config = interfaceC1561150qcQLIZIZ.getConfig()) != null && config.LJFF) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(Intrinsics.stringPlus("AdPreloadSession.", this.a));
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "AdPreloadSession_checkUpdate_handler");
                    TransmitHandler transmitHandler2 = transmitHandler;
                    this.f5255m = transmitHandler2;
                    this.l = pthreadHandlerThreadV2;
                    if (transmitHandler2 != null) {
                        transmitHandler2.post(runnable);
                        return;
                    }
                    return;
                }
                runnable.run();
                return;
            }
            LIZJ("checkUpdate return gecko is not available");
            return;
        }
        LIZJ("checkUpdate return state is not idle");
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(this.a);
        sb.append("}.STATE(");
        sb.append(this.f.getValueOrNull());
        sb.append(',');
        sb.append(this.g.getValueOrNull());
        sb.append(") ");
        sb.append(str);
        C1561240qcZ.LIZ("AdPreloadSession", StringBuilderCache.release(sb));
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0046 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object LIZLLL(kotlinx.coroutines.channels.ConflatedBroadcastChannel<T> r7, T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.bytedance.android.ad.preload.session.AdPreloadSession$waitForState$1
            if (r0 == 0) goto L49
            r5 = r9
            com.bytedance.android.ad.preload.session.AdPreloadSession$waitForState$1 r5 = (com.bytedance.android.ad.preload.session.AdPreloadSession$waitForState$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L35
            if (r0 != r2) goto L4f
            java.lang.Object r1 = r5.L$1
            kotlinx.coroutines.channels.ReceiveChannel r1 = (kotlinx.coroutines.channels.ReceiveChannel) r1
            java.lang.Object r8 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r8)
            if (r0 == 0) goto L3c
            r0 = 0
            kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.cancel$default(r1, r0, r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.channels.ReceiveChannel r1 = r7.openSubscription()
        L3c:
            r5.L$0 = r8
            r5.L$1 = r1
            r5.label = r2
            java.lang.Object r4 = r1.receive(r5)
            if (r4 != r3) goto L28
            return r3
        L49:
            com.bytedance.android.ad.preload.session.AdPreloadSession$waitForState$1 r5 = new com.bytedance.android.ad.preload.session.AdPreloadSession$waitForState$1
            r5.<init>(r6, r9)
            goto L12
        L4f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.session.AdPreloadSession.LIZLLL(kotlinx.coroutines.channels.ConflatedBroadcastChannel, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AdPreloadSession(java.lang.String r5, X.C1569930qqa r6, kotlinx.coroutines.MainCoroutineDispatcher r7, int r8) {
        /*
            r4 = this;
            r0 = r8 & 4
            r3 = 0
            if (r0 == 0) goto L64
            X.0qqW r1 = r6.LIZ
            X.0qco r0 = r1.LJIIIZ
            if (r0 != 0) goto L64
            java.lang.String r1 = r1.LIZ()
        Lf:
            r0 = r8 & 8
            if (r0 == 0) goto L17
            kotlinx.coroutines.CoroutineDispatcher r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
        L17:
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4.<init>()
            r4.a = r5
            r4.b = r6
            r4.c = r1
            r4.d = r7
            kotlinx.coroutines.channels.ConflatedBroadcastChannel r2 = new kotlinx.coroutines.channels.ConflatedBroadcastChannel
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1)
            r4.f = r2
            kotlinx.coroutines.channels.ConflatedBroadcastChannel r0 = new kotlinx.coroutines.channels.ConflatedBroadcastChannel
            r0.<init>(r1)
            r4.g = r0
            X.0qqR r0 = new X.0qqR
            r0.<init>(r5, r3)
            r4.h = r0
            kotlin.jvm.internal.ALambdaS862S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS862S0100000_31
            r0 = 2
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.j = r0
            kotlin.jvm.internal.ALambdaS862S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS862S0100000_31
            r0 = 3
            r1.<init>(r4, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.k = r0
            return
        L64:
            r1 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.session.AdPreloadSession.<init>(java.lang.String, X.0qqa, kotlinx.coroutines.MainCoroutineDispatcher, int):void");
    }
}
