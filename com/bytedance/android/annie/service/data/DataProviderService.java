package com.bytedance.android.annie.service.data;

import X.C1428430nAM;
import X.C1428860nB3;
import X.InterfaceC1428420nAL;
import Y.AConsumerS27S1300000_30;
import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class DataProviderService {
    public static final ImitateRedisEngine LJI = new ImitateRedisEngine();
    public final String LIZ;
    public final ConcurrentHashMap<String, Disposable> LIZIZ;
    public JSONArray LIZJ;
    public String LIZLLL;
    public String LJ;
    public Function1<? super String, Unit> LJFF;

    public static final class ImitateRedisEngine {
        public final ConcurrentHashMap<String, AtomicInteger> LIZ = new ConcurrentHashMap<>();
        public final AtomicInteger LIZIZ = new AtomicInteger();
        public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((DataProviderService$ImitateRedisEngine$mainExecutor$2) new Function0<Handler>() { // from class: com.bytedance.android.annie.service.data.DataProviderService$ImitateRedisEngine$mainExecutor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DataProviderService$ImitateRedisEngine$mainExecutor$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LIZ() {
        synchronized (this) {
            ConcurrentHashMap<String, Disposable> concurrentHashMap = this.LIZIZ;
            Collection<Disposable> values = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "values");
            Iterator<T> it = values.iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
            concurrentHashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.gson.JsonElement, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.gson.JsonObject] */
    public final GsonMap LIZIZ() {
        ?? jsonObject;
        JsonObject jsonObject2;
        ?? jsonObject3 = new JsonObject();
        Map mapLIZLLL = LIZLLL(this.LIZJ);
        if (mapLIZLLL != null) {
            for (Map.Entry entry : mapLIZLLL.entrySet()) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DataProviderService request param, pair:(");
                sb.append((String) entry.getKey());
                sb.append(',');
                sb.append(entry.getValue());
                sb.append(')');
                hybridLogger.i("DataProviderService", StringBuilderCache.release(sb), null, null);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1428430nAM.LIZIZ;
                if (concurrentHashMap.containsKey(entry.getKey())) {
                    Object obj = concurrentHashMap.get(entry.getKey());
                    Intrinsics.checkNotNull(obj);
                    IDataProvider iDataProviderLJFF = ((IDataProvider) obj).LJFF();
                    if (((List) entry.getValue()).size() == 1) {
                        jsonObject = iDataProviderLJFF.getValueByKey((String) CollectionsKt___CollectionsKt.single((List) entry.getValue()), this.LJ);
                    } else {
                        jsonObject = new JsonObject();
                        Iterator it = ((Iterable) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            JsonElement jsonElementLIZ = iDataProviderLJFF.LIZ((String) it.next());
                            if ((jsonElementLIZ instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonElementLIZ) != null) {
                                C1428860nB3.LIZ(jsonObject2, jsonObject);
                            }
                        }
                    }
                    HybridLogger.INSTANCE.i("DataProviderService", "DataProviderService return, key:{" + iDataProviderLJFF.key() + ", value:" + jsonObject + '}', null, null);
                    jsonObject3.add(iDataProviderLJFF.key(), jsonObject);
                }
            }
        }
        return UtilsKt.LJIIIIZZ(jsonObject3);
    }

    public DataProviderService(String bizKey) {
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        this.LIZ = bizKey;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZLLL = "";
        this.LJ = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map LIZLLL(final JSONArray jSONArray) {
        if (jSONArray != null) {
            Sequence<Pair> sequenceFilterNotNull = SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.until(0, jSONArray.length())), new Function1<Integer, String>() { // from class: com.bytedance.android.annie.service.data.DataProviderService$preDealProps$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Integer num) {
                    return jSONArray.optString(num.intValue());
                }
            })), AFLambdaS388S0000000_30.get$arr$(5)));
            Intrinsics.checkNotNullParameter(sequenceFilterNotNull, "<this>");
            if (sequenceFilterNotNull.iterator().hasNext()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Pair pair : sequenceFilterNotNull) {
                    if (linkedHashMap.containsKey(pair.getFirst())) {
                        Object obj = linkedHashMap.get(pair.getFirst());
                        Intrinsics.checkNotNull(obj);
                        Iterator it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (StringsKt__StringsJVMKt.startsWith$default((String) it.next(), (String) pair.getSecond(), false, 2, null)) {
                                it.remove();
                            }
                        }
                        Object obj2 = linkedHashMap.get(pair.getFirst());
                        Intrinsics.checkNotNull(obj2);
                        ((List) obj2).add(pair.getSecond());
                    } else {
                        linkedHashMap.put(pair.getFirst(), CollectionsKt__CollectionsKt.mutableListOf(pair.getSecond()));
                    }
                }
                return linkedHashMap;
            }
        }
        return null;
    }

    public final void LJ(JSONArray jSONArray, JsonObject jsonObject) {
        InterfaceC1428420nAL interfaceC1428420nAL;
        Observable<JsonElement> second;
        Disposable disposableSubscribe;
        Map mapLIZLLL = LIZLLL(jSONArray);
        if (mapLIZLLL != null) {
            for (Map.Entry entry : mapLIZLLL.entrySet()) {
                String str = (String) entry.getKey();
                IDataProvider iDataProvider = (IDataProvider) ((ConcurrentHashMap) C1428430nAM.LIZIZ).get(str);
                if (iDataProvider != null) {
                    if (jsonObject != null) {
                        jsonObject.addProperty(iDataProvider.key(), (Number) 1);
                    }
                    if ((iDataProvider instanceof InterfaceC1428420nAL) && (interfaceC1428420nAL = (InterfaceC1428420nAL) iDataProvider) != null) {
                        Iterator it = ((Iterable) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            Pair<String, Observable<JsonElement>> pairLJ = interfaceC1428420nAL.LJ((String) it.next());
                            if (!this.LIZIZ.containsKey(pairLJ.getFirst()) && (second = pairLJ.getSecond()) != null && (disposableSubscribe = second.subscribe(new AConsumerS27S1300000_30(this, str, interfaceC1428420nAL, entry, 0))) != null) {
                                String first = pairLJ.getFirst();
                                Disposable disposable = this.LIZIZ.get(first);
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                this.LIZIZ.put(first, disposableSubscribe);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void LIZJ(String url, JSONArray jSONArray, JSBridgeManager jsBridgeManager, Function1 stateSubscriber) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(stateSubscriber, "stateSubscriber");
        try {
            objCreateFailure = Uri.parse(url).getPath();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.se.dat.dat56", "obsw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "unknown path";
        }
        Intrinsics.checkNotNull(objCreateFailure);
        this.LIZLLL = (String) objCreateFailure;
        this.LJ = url;
        this.LIZJ = jSONArray;
        this.LJFF = stateSubscriber;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataProviderService observeWith, url:");
        sb.append(this.LIZLLL);
        sb.append(", initialProps:");
        sb.append(jSONArray);
        hybridLogger.i("DataProviderService", StringBuilderCache.release(sb), null, null);
        LIZ();
        LJ(jSONArray, null);
        jsBridgeManager.registerMethod("__updateStateObserve", new BaseStatelessMethod<JsonObject, JsonObject>() { // from class: X.0QDz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JsonObject invoke(JsonObject jsonObject, CallContext context) {
                JsonArray asJsonArray;
                Disposable disposable;
                JsonArray asJsonArray2;
                JsonObject param = jsonObject;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(context, "context");
                JsonObject jsonObject2 = new JsonObject();
                DataProviderService dataProviderService = this.a;
                JsonElement jsonElement = param.get(MiPushClient.COMMAND_REGISTER);
                if (jsonElement != null && (asJsonArray2 = jsonElement.getAsJsonArray()) != null) {
                    Iterator<JsonElement> it = asJsonArray2.iterator();
                    while (it.hasNext()) {
                        String asString = it.next().getAsString();
                        if (asString != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            jSONArray2.put(asString);
                            dataProviderService.LJ(jSONArray2, jsonObject2);
                        }
                    }
                }
                JsonElement jsonElement2 = param.get(MiPushClient.COMMAND_UNREGISTER);
                if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                    Iterator<JsonElement> it2 = asJsonArray.iterator();
                    while (it2.hasNext()) {
                        String asString2 = it2.next().getAsString();
                        if (asString2 != null && (disposable = dataProviderService.LIZIZ.get(asString2)) != null) {
                            disposable.dispose();
                        }
                    }
                }
                return jsonObject2;
            }
        });
    }
}
