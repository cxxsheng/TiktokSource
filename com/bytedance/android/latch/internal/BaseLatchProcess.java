package com.bytedance.android.latch.internal;

import X.AbstractC1517550pU6;
import X.AbstractC1537130pzg;
import X.AbstractC1537740q0f;
import X.C1516680pSh;
import X.C1537070pza;
import X.C1537080pzb;
import X.C1537140pzh;
import X.C1537160pzj;
import X.C1537200pzn;
import X.C1537400q07;
import X.C607202Ih;
import X.InterfaceC1527470pk6;
import X.InterfaceC618002Ml;
import Y.AConsumerS118S0100000_31;
import Y.AConsumerS282S0200000_31;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.jsb.module.LatchInternalModule;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.JsWorker;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS607S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseLatchProcess extends AbsLatchProcess {
    public final Context j;
    public final CompositeDisposable k;
    public final LatchStateHolder l;

    /* renamed from: m, reason: collision with root package name */
    public final JsWorker f5555m;
    public final BehaviorSubject<AbstractC1537130pzg> n;
    public final AtomicBoolean o;
    public final Lazy<BaseLatchProcess$lynxModuleCreation$1$1> p;
    public final Lazy q;

    public void LJFF(JsWorker jsWorker) {
        Intrinsics.checkNotNullParameter(jsWorker, "<this>");
    }

    public abstract void LJI(JSModuleManager jSModuleManager);

    @Override // com.bytedance.android.latch.internal.AbsLatchProcess, X.InterfaceC1527580pkH
    public final List<InterfaceC1527470pk6> LLJJIII() {
        List<InterfaceC1527470pk6> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.p.getValue());
        listMutableListOf.addAll(super.LLJJIII());
        return listMutableListOf;
    }

    @Override // X.AbstractC1537010pzU
    public void LIZLLL() {
        Function0<Unit> function0;
        if (this.p.isInitialized() && (function0 = ((C1516680pSh) this.p.getValue().getParams()).LIZLLL) != null) {
            function0.invoke();
        }
        this.k.dispose();
        this.f5555m.terminate();
    }

    public final void LJII(AbstractC1537130pzg abstractC1537130pzg) {
        AbstractC1537130pzg value = this.n.getValue();
        if (value != null) {
            if (value instanceof C1537140pzh) {
                return;
            }
            this.n.onNext(abstractC1537130pzg);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJ(Function1<? super JSONObject, Unit> updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        C607202Ih.LIZLLL(this.l.k.filter(new Predicate() { // from class: X.0pze
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return this.a.o.get();
            }
        }).subscribe(new AConsumerS282S0200000_31(this, updateListener, 1)), this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLatchProcess(Context context, final LatchOptions options, final String pageUrl, InterfaceC618002Ml dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions, AbstractC1517550pU6 methodListenerStore) {
        super(options, pageUrl, "vmsdk", perfMetric, methodListenerStore, processOptions);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        this.j = context;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        LatchStateHolder latchStateHolder = new LatchStateHolder(methodListenerStore, new ALambdaS862S0100000_31(this, 63), new ALambdaS862S0100000_31(this, 64), new ALambdaS915S0100000_31(this, 38), new ALambdaS862S0100000_31(this, 65), perfMetric, this.e);
        C607202Ih.LIZLLL(latchStateHolder, compositeDisposable);
        this.l = latchStateHolder;
        C1537200pzn c1537200pzn = this.g;
        JSModuleManager jSModuleManager = new JSModuleManager(context);
        LJI(jSModuleManager);
        jSModuleManager.registerModule("latch", LatchInternalModule.class, new C1537070pza(latchStateHolder, dataHolder, c1537200pzn));
        JsWorker jsWorker = new JsWorker(jSModuleManager, JsWorker.EngineType.QUICKJS, null, false, "latch");
        LJFF(jsWorker);
        jsWorker.setOnMessageCallback(new IWorkerCallback() { // from class: com.bytedance.android.latch.internal.BaseLatchProcess$createJsWorker$3$1
            @Override // com.bytedance.vmsdk.worker.IWorkerCallback
            public final void execute(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                BaseLatchProcess baseLatchProcess = this.LIZ;
                C1537400q07 c1537400q07 = baseLatchProcess.e.LIZLLL;
                if (c1537400q07 != null) {
                    c1537400q07.LIZJ(baseLatchProcess, new C1537080pzb(p0, 0, 6));
                }
            }
        });
        jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.bytedance.android.latch.internal.BaseLatchProcess$createJsWorker$3$2
            @Override // com.bytedance.vmsdk.worker.IWorkerCallback
            public final void execute(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.g.LIZLLL(-1, p0, MapsKt__MapsKt.emptyMap());
            }
        });
        this.f5555m = jsWorker;
        BehaviorSubject<AbstractC1537130pzg> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C1537160pzj.LIZ);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(State.Loading)");
        this.n = behaviorSubjectCreateDefault;
        this.o = new AtomicBoolean(false);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 66));
        this.q = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.latch.internal.BaseLatchProcess$pageCachePrefix$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                Uri uri = Uri.parse(pageUrl);
                return new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
            }
        });
        C1537200pzn c1537200pzn2 = this.g;
        LatchPerfMetricCollector.LIZ(c1537200pzn2.LJ, LatchPerfMetricCollector.PerfPoints.WORKER_READY, null, null, 0L, 14);
        c1537200pzn2.LJII(102);
        c1537200pzn2.LJI(new C1537080pzb("workerReady", 0, 6));
        C607202Ih.LIZLLL(Single.zip(Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.latch.internal.BaseLatchProcess.1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                LatchOptions latchOptions = options;
                BaseLatchProcess baseLatchProcess = this;
                final String str = pageUrl;
                try {
                    latchOptions.LIZ.LIZ(baseLatchProcess.j, new AbstractC1537740q0f(str) { // from class: X.0q0g
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str);
                            Intrinsics.checkNotNullParameter(str, "pageUrl");
                        }
                    }, new ALambdaS968S0100000_31(new ALambdaS913S0100000_29(emitter, (SingleEmitter<Object>) 19), (Function1<? super String, Unit>) 2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.lat.in.BaseLatchProcess$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (!emitter.isDisposed()) {
                        emitter.onError(th);
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).onErrorReturn(new Function() { // from class: X.02MK
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "";
            }
        }), Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.latch.internal.BaseLatchProcess.3
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                LatchOptions latchOptions = options;
                BaseLatchProcess baseLatchProcess = this;
                final String str = pageUrl;
                try {
                    latchOptions.LIZ.LIZ(baseLatchProcess.j, new AbstractC1537740q0f(str) { // from class: X.0q0h
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str);
                            Intrinsics.checkNotNullParameter(str, "pageUrl");
                        }
                    }, new ALambdaS607S0200000_31((Function1) new ALambdaS913S0100000_29(emitter, (SingleEmitter<Object>) 19), (Function1<? super String, Unit>) baseLatchProcess, (BaseLatchProcess) 2));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.lat.in.BaseLatchProcess$3", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (!emitter.isDisposed()) {
                        emitter.onError(th);
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).onErrorReturn(new Function() { // from class: X.02ML
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "";
            }
        }), new BiFunction() { // from class: X.0pzd
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                String t1 = (String) obj;
                String t2 = (String) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                if (!StringsKt__StringsKt.isBlank(t1)) {
                    if (!StringsKt__StringsKt.isBlank(t2)) {
                        return new Pair(t1, t2);
                    }
                    Pair pair = new Pair(-1002, "failed to load prefetch script");
                    throw new LatchException(((Number) pair.getFirst()).intValue(), (String) pair.getSecond(), null);
                }
                Pair pair2 = new Pair(-1001, "failed to load init script");
                throw new LatchException(((Number) pair2.getFirst()).intValue(), (String) pair2.getSecond(), null);
            }
        }).subscribe(new AConsumerS118S0100000_31(this, 11), new AConsumerS282S0200000_31(this, processOptions, 0)), compositeDisposable);
    }
}
