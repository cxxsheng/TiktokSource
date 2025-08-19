package com.bytedance.android.ec.hybrid.data.network;

import X.C582800Mmh;
import X.C588560Mvz;
import X.InterfaceC591810N2y;
import X.RunnableC592290N4u;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS34S1100100_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridNetworkTask {
    public static final Lazy<Executor> LJIIIIZZ = LazyKt__LazyJVMKt.lazy((ECHybridNetworkTask$Companion$networkExecutor$2) new Function0<Executor>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$Companion$networkExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Executor invoke() {
            return new Executor() { // from class: X.02HJ
                public static final /* synthetic */ int b = 0;
                public final TransmitHandler a;

                {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ECHybridNetworkExecutor");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "ECHybridNetworkExecutor_<init>_executeHandler");
                    this.a = transmitHandler;
                }

                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    if (runnable != null) {
                        this.a.post(runnable);
                    }
                }
            };
        }
    });
    public static final Lazy<Integer> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(75));
    public final String LIZ;
    public final ECHybridNetworkVO LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public volatile boolean LJ;
    public String LJFF;
    public final Lazy LJI;
    public Disposable LJII;

    public interface Callback {
        void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z);

        void LIZJ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z);

        void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z);

        void LJ(String str, Throwable th, ECHybridNetworkVO eCHybridNetworkVO, boolean z);
    }

    public final CallbackList LIZIZ() {
        return (CallbackList) this.LJI.getValue();
    }

    public static final class ChunkObserver implements ChunkDataObserver<String> {
        public final String LIZ;
        public final ECHybridNetworkVO LIZIZ;
        public final boolean LIZJ;
        public final CallbackList LIZLLL;
        public final Lazy LJ;
        public final List<RunnableC592290N4u> LJFF;

        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
        public final void onComplete() {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChunkObserver#onComplete(), apiKey = ");
            sb.append(this.LIZ);
            sb.append(", networkVO = ");
            sb.append(this.LIZIZ);
            sb.append(", isPrefetchMode = ");
            sb.append(this.LIZJ);
            ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
            ECHybridExtensionsKt.LIZIZ(new ALambdaS845S0100000_14(this, 20));
        }

        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
        public final void onFailed(Throwable th) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChunkObserver#onFailed(), apiKey = ");
            sb.append(this.LIZ);
            sb.append(", networkVO = ");
            sb.append(this.LIZIZ);
            sb.append(", isPrefetchMode = ");
            sb.append(this.LIZJ);
            sb.append(", error = ");
            sb.append(th);
            ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
            ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(this, th, 3));
        }

        @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
        public final void onNext(String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChunkObserver#onNext(), timestamp = ");
            sb.append(jCurrentTimeMillis);
            sb.append(", apiKey = ");
            sb.append(this.LIZ);
            sb.append(", networkVO = ");
            sb.append(this.LIZIZ);
            sb.append(", isPrefetchMode = ");
            sb.append(this.LIZJ);
            ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
            ALambdaS34S1100100_14 aLambdaS34S1100100_14 = new ALambdaS34S1100100_14(this, str, jCurrentTimeMillis, 2);
            if (((Boolean) this.LJ.getValue()).booleanValue()) {
                ((CopyOnWriteArrayList) this.LJFF).add(new RunnableC592290N4u(aLambdaS34S1100100_14));
                ECHybridExtensionsKt.LIZJ(new ALambdaS845S0100000_14(this, 21));
                return;
            }
            ECHybridExtensionsKt.LIZJ(aLambdaS34S1100100_14);
        }

        public ChunkObserver(String apiKey, ECHybridNetworkVO networkVO, boolean z, CallbackList callbackList) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(networkVO, "networkVO");
            Intrinsics.checkNotNullParameter(callbackList, "callbackList");
            this.LIZ = apiKey;
            this.LIZIZ = networkVO;
            this.LIZJ = z;
            this.LIZLLL = callbackList;
            this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(74));
            this.LJFF = new CopyOnWriteArrayList();
        }
    }

    public final void LIZJ() throws JSONException {
        Scheduler schedulerIo;
        Observable<String> observableError;
        Disposable disposableSubscribe;
        InterfaceC591810N2y iHybridHostNetService;
        Observable<ChunkDataStream<String>> observableError2;
        InterfaceC591810N2y iHybridHostNetService2;
        if (this.LJ) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(" is canceled, ignore run, isChunked = ");
            sb.append(this.LIZIZ.LJFF);
            sb.append(", vo = ");
            sb.append(this.LIZIZ);
            ECMallLogUtil.LIZ(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start fetch, useBuiltinScheduler: ");
        sb2.append(this.LIZLLL);
        sb2.append(", apiKey: ");
        sb2.append(this.LIZ);
        sb2.append(", vo: ");
        sb2.append(this.LIZIZ);
        sb2.append(", isChunked = ");
        sb2.append(this.LIZIZ.LJFF);
        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
        if (this.LIZLLL) {
            schedulerIo = Schedulers.from(LJIIIIZZ.getValue());
        } else {
            schedulerIo = Schedulers.io();
        }
        Intrinsics.checkNotNull(schedulerIo);
        if (this.LIZIZ.LJFF) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (iHybridHostNetService2 = iHybridHostServiceObtainECHostService.getIHybridHostNetService()) != null) {
                Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                    if (!Intrinsics.areEqual(entry.getValue(), "")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                this.LIZIZ.LIZ().put("X-nx-chunk", "1.0");
                this.LIZIZ.LIZ().put("E-Api-Chunk", ProfileManager.VERSION);
                String str = this.LIZIZ.LIZIZ;
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET)) {
                    IECHybridNetworkApi iECHybridNetworkApi = (IECHybridNetworkApi) iHybridHostNetService2.create(this.LIZIZ.LIZ, IECHybridNetworkApi.class, new ECHybridChunkedDataConverterFactory());
                    ECHybridNetworkVO eCHybridNetworkVO = this.LIZIZ;
                    observableError2 = iECHybridNetworkApi.getChunked(eCHybridNetworkVO.LIZ, this.LJFF, eCHybridNetworkVO.LIZ(), linkedHashMap);
                } else if (Intrinsics.areEqual(lowerCase, "post")) {
                    JsonObject jsonObject = new JsonObject();
                    try {
                        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(new Gson(), linkedHashMap).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                        jsonObject = asJsonObject;
                    } catch (JsonIOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.hy.dat.n.ech2", "gnetobs3chu2", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            jSONObject.put((String) entry2.getKey(), entry2.getValue());
                        }
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz3 = C588560Mvz.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getNetworkObservableChunked failed, toJsonTree() throw a JsonIOException,filteredQueryParams is ");
                        sb3.append(jSONObject);
                        ECMallLogUtil.LIZIZ(c588560Mvz3, StringBuilderCache.release(sb3));
                    } catch (AssertionError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.dat.n.ech2", "gnetobs3chu2", "java/lang/AssertionError", ProfileManager.VERSION);
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                            jSONObject2.put((String) entry3.getKey(), entry3.getValue());
                        }
                        Lazy lazy4 = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz4 = C588560Mvz.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getNetworkObservableChunked failed, toJsonTree() throw an AssertionError,filteredQueryParams is ");
                        sb4.append(jSONObject2);
                        ECMallLogUtil.LIZIZ(c588560Mvz4, StringBuilderCache.release(sb4));
                    }
                    IECHybridNetworkApi iECHybridNetworkApi2 = (IECHybridNetworkApi) iHybridHostNetService2.create(this.LIZIZ.LIZ, IECHybridNetworkApi.class, new ECHybridChunkedDataConverterFactory());
                    ECHybridNetworkVO eCHybridNetworkVO2 = this.LIZIZ;
                    observableError2 = iECHybridNetworkApi2.postChunked(eCHybridNetworkVO2.LIZ, this.LJFF, eCHybridNetworkVO2.LIZ(), jsonObject);
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("illegal method name: ");
                    sb5.append(this.LIZIZ.LIZIZ);
                    observableError2 = Observable.error(new Throwable(StringBuilderCache.release(sb5)));
                    Intrinsics.checkNotNull(observableError2);
                }
            } else {
                observableError2 = Observable.error(new Throwable("can't find networkService"));
                Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            }
            disposableSubscribe = observableError2.doOnNext(new AConsumerS101S0100000_14((Function1) new Function1<ChunkDataStream<String>, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$run$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChunkDataStream<String> chunkDataStream) {
                    ChunkDataStream<String> chunkDataStream2 = chunkDataStream;
                    try {
                        ECHybridNetworkTask eCHybridNetworkTask = this.this$0;
                        chunkDataStream2.subscribe(new ECHybridNetworkTask.ChunkObserver(eCHybridNetworkTask.LIZ, eCHybridNetworkTask.LIZIZ, eCHybridNetworkTask.LIZJ, eCHybridNetworkTask.LIZIZ()));
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.e.hy.dat.n.ECHybridNetworkTask$run$1", "inv1", "java/io/IOException", ProfileManager.VERSION);
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(this.this$0, e3, 4));
                    }
                    return Unit.INSTANCE;
                }
            }, 7)).subscribeOn(schedulerIo).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14(new Function1<ChunkDataStream<String>, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$run$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChunkDataStream<String> chunkDataStream) {
                    return Unit.INSTANCE;
                }
            }, 7), new AConsumerS101S0100000_14((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$run$3
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(this.this$0, th, 5));
                    return Unit.INSTANCE;
                }
            }, 7));
        } else {
            IHybridHostService iHybridHostServiceObtainECHostService2 = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostNetService = iHybridHostServiceObtainECHostService2.getIHybridHostNetService()) != null) {
                Map<String, Object> mapLIZIZ2 = this.LIZIZ.LIZIZ();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry4 : mapLIZIZ2.entrySet()) {
                    if (!Intrinsics.areEqual(entry4.getValue(), "")) {
                        linkedHashMap2.put(entry4.getKey(), entry4.getValue());
                    }
                }
                Lazy lazy5 = ECMallLogUtil.LIZ;
                C588560Mvz c588560Mvz5 = C588560Mvz.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("getNetworkObservable, url = ");
                sb6.append(this.LIZIZ.LIZ);
                sb6.append(", cookie = ");
                sb6.append(this.LJFF);
                sb6.append(", query = ");
                sb6.append(linkedHashMap2);
                ECMallLogUtil.LIZ(c588560Mvz5, StringBuilderCache.release(sb6));
                String str2 = this.LIZIZ.LIZIZ;
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = str2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, FetchV3Method.METHOD_GET)) {
                    IECHybridNetworkApi iECHybridNetworkApi3 = (IECHybridNetworkApi) iHybridHostNetService.create(this.LIZIZ.LIZ, IECHybridNetworkApi.class, null);
                    ECHybridNetworkVO eCHybridNetworkVO3 = this.LIZIZ;
                    observableError = iECHybridNetworkApi3.get(eCHybridNetworkVO3.LIZ, this.LJFF, eCHybridNetworkVO3.LIZ(), linkedHashMap2);
                } else if (Intrinsics.areEqual(lowerCase2, "post")) {
                    JsonObject jsonObject2 = new JsonObject();
                    try {
                        JsonObject asJsonObject2 = GsonProtectorUtils.toJsonTree(new Gson(), linkedHashMap2).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                        jsonObject2 = asJsonObject2;
                    } catch (JsonIOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.e.hy.dat.n.ech2", "gnetobs3", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                        JSONObject jSONObject3 = new JSONObject();
                        for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
                            jSONObject3.put((String) entry5.getKey(), entry5.getValue());
                        }
                        Lazy lazy6 = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz6 = C588560Mvz.LIZIZ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("getNetworkObservable failed,toJsonTree() throw a JsonIOException,filteredQueryParams is ");
                        sb7.append(jSONObject3);
                        ECMallLogUtil.LIZIZ(c588560Mvz6, StringBuilderCache.release(sb7));
                    } catch (AssertionError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.e.hy.dat.n.ech2", "gnetobs3", "java/lang/AssertionError", ProfileManager.VERSION);
                        JSONObject jSONObject4 = new JSONObject();
                        for (Map.Entry entry6 : linkedHashMap2.entrySet()) {
                            jSONObject4.put((String) entry6.getKey(), entry6.getValue());
                        }
                        Lazy lazy7 = ECMallLogUtil.LIZ;
                        C588560Mvz c588560Mvz7 = C588560Mvz.LIZIZ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("getNetworkObservable failed,toJsonTree() throw an AssertionError,filteredQueryParams is ");
                        sb8.append(jSONObject4);
                        ECMallLogUtil.LIZIZ(c588560Mvz7, StringBuilderCache.release(sb8));
                    }
                    IECHybridNetworkApi iECHybridNetworkApi4 = (IECHybridNetworkApi) iHybridHostNetService.create(this.LIZIZ.LIZ, IECHybridNetworkApi.class, null);
                    ECHybridNetworkVO eCHybridNetworkVO4 = this.LIZIZ;
                    observableError = iECHybridNetworkApi4.post(eCHybridNetworkVO4.LIZ, this.LJFF, eCHybridNetworkVO4.LIZ(), jsonObject2);
                } else {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("illegal method name: ");
                    sb9.append(this.LIZIZ.LIZIZ);
                    observableError = Observable.error(new Throwable(StringBuilderCache.release(sb9)));
                    Intrinsics.checkNotNull(observableError);
                }
            } else {
                observableError = Observable.error(new Throwable("can't find networkService"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            disposableSubscribe = observableError.doOnNext(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 11), 7)).subscribeOn(schedulerIo).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 12), 7), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 13), 7));
        }
        this.LJII = disposableSubscribe;
    }

    public final void LIZ(Callback callback) {
        if (callback != null) {
            CallbackList callbackListLIZIZ = LIZIZ();
            callbackListLIZIZ.getClass();
            ((CopyOnWriteArrayList) callbackListLIZIZ.LIZ.getValue()).add(callback);
        }
    }

    public static final class CallbackList implements Callback {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECHybridNetworkTask$CallbackList$list$2) new Function0<CopyOnWriteArrayList<Callback>>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$CallbackList$list$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CopyOnWriteArrayList<ECHybridNetworkTask.Callback> invoke() {
                return new CopyOnWriteArrayList<>();
            }
        });

        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
        public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
            C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
        }

        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
        public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(requestVO, "requestVO");
            Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).LIZJ(requestVO, apiKey, result, z);
            }
        }

        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
        public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(requestVO, "requestVO");
            Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).LIZLLL(requestVO, apiKey, result, z);
            }
        }

        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
        public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(t2, "t");
            Iterator it = ((CopyOnWriteArrayList) this.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).LJ(apiKey, t2, eCHybridNetworkVO, z);
            }
        }
    }

    public ECHybridNetworkTask(String apiKey, ECHybridNetworkVO networkVO, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        this.LIZ = apiKey;
        this.LIZIZ = networkVO;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJI = LazyKt__LazyJVMKt.lazy((ECHybridNetworkTask$callbackList$2) new Function0<CallbackList>() { // from class: com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask$callbackList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ECHybridNetworkTask.CallbackList invoke() {
                return new ECHybridNetworkTask.CallbackList();
            }
        });
    }
}
