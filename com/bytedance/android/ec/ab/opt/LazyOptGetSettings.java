package com.bytedance.android.ec.ab.opt;

import X.C0GCM;
import X.C0GCO;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes17.dex */
public abstract class LazyOptGetSettings<Config> implements ReadOnlyProperty<Object, Config> {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public long b;
    public Config c;

    public abstract Config LIZIZ();

    public abstract C0GCM<Config> LIZJ();

    public abstract Function2<Config, Continuation<? super Unit>, Object> LIZLLL();

    public abstract Config LJ();

    public abstract boolean LJFF();

    public abstract Function0<Boolean> LJI();

    @DebugMetadata(c = "com.bytedance.android.ec.ab.opt.LazyOptGetSettings$getValue$1", f = "LazyOptSettings.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ec.ab.opt.LazyOptGetSettings$getValue$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LazyOptGetSettings<Config> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LazyOptGetSettings<Config> lazyOptGetSettings, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lazyOptGetSettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Config configLJ = this.this$0.LJ();
                if (configLJ == this.this$0.LIZIZ()) {
                    this.this$0.a.compareAndSet(true, false);
                    this.this$0.b = System.currentTimeMillis();
                    if (this.this$0.LJFF()) {
                        LazyOptGetSettings<Config> lazyOptGetSettings = this.this$0;
                        this.label = 1;
                        if (lazyOptGetSettings.LIZ(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    LazyOptGetSettings<Config> lazyOptGetSettings2 = this.this$0;
                    lazyOptGetSettings2.c = configLJ;
                    Function2<Config, Continuation<? super Unit>, Object> function2LIZLLL = lazyOptGetSettings2.LIZLLL();
                    if (function2LIZLLL != null) {
                        this.label = 2;
                        if (function2LIZLLL.invoke(configLJ, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.bytedance.android.ec.ab.opt.LazyOptGetSettings$defaultLocalConfigInit$1
            if (r0 == 0) goto L20
            r4 = r6
            com.bytedance.android.ec.ab.opt.LazyOptGetSettings$defaultLocalConfigInit$1 r4 = (com.bytedance.android.ec.ab.opt.LazyOptGetSettings$defaultLocalConfigInit$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L26
            goto L42
        L20:
            com.bytedance.android.ec.ab.opt.LazyOptGetSettings$defaultLocalConfigInit$1 r4 = new com.bytedance.android.ec.ab.opt.LazyOptGetSettings$defaultLocalConfigInit$1
            r4.<init>(r5, r6)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0GCM r0 = r5.LIZJ()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L40
            r4.label = r1     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r0 = r0.LIZ(r4)     // Catch: java.lang.Throwable -> L4b
            if (r0 != r2) goto L45
            return r2
        L40:
            r0 = 0
            goto L47
        L42:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L4b
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
        L47:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4b
            goto L5e
        L4b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.ab.op.LazyOptGetSettings"
            java.lang.String r2 = "defaultLocalConfigInit"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.ab.opt.LazyOptGetSettings.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Config getValue(Object thisRef, KProperty<?> property) {
        C0GCM<Config> c0gcmLIZJ;
        CoroutineDispatcher unconfined;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Config config = null;
        if (this.c == null && LJI().invoke().booleanValue() && System.currentTimeMillis() - this.b > 1000) {
            boolean z = false;
            if (this.a.compareAndSet(false, true)) {
                CoroutineScope coroutineScope = C0GCO.LIZ;
                if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    z = true;
                }
                if (z) {
                    unconfined = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                } else {
                    unconfined = Dispatchers.getUnconfined();
                }
                BuildersKt__Builders_commonKt.launch$default(C0GCO.LIZ, unconfined, null, new AnonymousClass1(this, null), 2, null);
            }
        }
        Config config2 = this.c;
        if (config2 == null) {
            boolean zBooleanValue = LJI().invoke().booleanValue();
            try {
                boolean zLJFF = LJFF();
                if (zBooleanValue && zLJFF && (c0gcmLIZJ = LIZJ()) != null) {
                    config = c0gcmLIZJ.LIZIZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.ab.op.LazyOptGetSettings", "tryGetDefaultLocalConfig", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (config == null) {
                return LIZIZ();
            }
            return config;
        }
        return config2;
    }
}
