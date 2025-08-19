package com.bytedance.android.live.browser.jsbridge.prefetch;

import X.C1426870n7q;
import X.C1430200nDD;
import X.C1455140nrR;
import X.C1455230nra;
import X.C1482060oYr;
import X.C1484260ocP;
import X.C708002ip;
import X.C925940a5t;
import X.InterfaceC1416960mrr;
import X.InterfaceC1481650oYC;
import X.InterfaceC1481680oYF;
import X.InterfaceC708202ir;
import Y.AConsumerS106S0100000_19;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.ies.IESPrefetchProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LivePrefetchProcessor implements InterfaceC1481680oYF {
    public Map<String, IESPrefetchProcessor> LIZ = MapsKt__MapsKt.emptyMap();
    public Set<InterfaceC708202ir> LIZIZ;
    public InterfaceC1481650oYC LIZJ;

    @Override // X.InterfaceC1481680oYF
    public final void init() {
        BrowserServiceImpl.Companion.getClass();
        C1426870n7q c1426870n7qLIZ = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ();
        C1455230nra c1455230nra = new C1455230nra(2);
        c1455230nra.LIZ(c1426870n7qLIZ.LIZ.LJIIJ.get());
        c1455230nra.LIZ(c1426870n7qLIZ.LIZ.LJIIJJI.get());
        this.LIZIZ = c1455230nra.LIZIZ();
        this.LIZJ = c1426870n7qLIZ.LIZ.LJFF.get();
        Set<InterfaceC708202ir> set = this.LIZIZ;
        if (set == null) {
            Intrinsics.throwUninitializedPropertyAccessException("providers");
            set = null;
        }
        Observable observableSubscribeOn = Observable.merge(SequencesKt___SequencesKt.asIterable(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(set), (LivePrefetchProcessor$initActual$1) new Function1<InterfaceC708202ir, Observable<C708002ip>>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor$initActual$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Observable<C708002ip> invoke(InterfaceC708202ir interfaceC708202ir) {
                InterfaceC708202ir it = interfaceC708202ir;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getConfig();
            }
        }))).subscribeOn(Schedulers.io());
        final LivePrefetchProcessor$initActual$2 livePrefetchProcessor$initActual$2 = (LivePrefetchProcessor$initActual$2) new Function1<C708002ip, Boolean>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor$initActual$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C708002ip c708002ip) {
                Intrinsics.checkNotNullParameter(c708002ip, "<destruct>");
                return Boolean.valueOf(!StringsKt__StringsKt.isBlank(r2.LIZIZ));
            }
        };
        observableSubscribeOn.filter(new Predicate(livePrefetchProcessor$initActual$2) { // from class: X.0UgI
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(livePrefetchProcessor$initActual$2, "function");
                this.a = livePrefetchProcessor$initActual$2;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).toList().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<List<C708002ip>, Unit>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor$initActual$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<C708002ip> list) {
                List<C708002ip> list2 = list;
                LivePrefetchProcessor livePrefetchProcessor = this.this$0;
                Intrinsics.checkNotNull(list2);
                livePrefetchProcessor.getClass();
                if (!list2.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        String str = "live_prefetch_v3_";
                        if (!it.hasNext()) {
                            break;
                        }
                        C708002ip c708002ip = (C708002ip) it.next();
                        String str2 = c708002ip.LIZ;
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c708002ip.LIZIZ);
                        String str3 = c708002ip.LIZ;
                        if (str3 != null) {
                            str = str3;
                        }
                        Pair pair = new Pair(str2, LivePrefetchProcessor.LIZIZ(str, listListOf));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C708002ip) it2.next()).LIZIZ);
                    }
                    livePrefetchProcessor.LIZ = MapsKt__MapsKt.plus(linkedHashMap, new Pair(null, LivePrefetchProcessor.LIZIZ("live_prefetch_v3_", arrayList)));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init processors success, config list size: ");
                    sb.append(list2.size());
                    C1484260ocP.LIZLLL("LivePrefetchProcessor", StringBuilderCache.release(sb), false);
                }
                return Unit.INSTANCE;
            }
        }, 3), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(75), 3));
        Observable observableSubscribeOn2 = Observable.fromCallable(new Callable() { // from class: X.0nD8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ExternalProtobufMessageDefinitions.LIZIZ.LIZ();
                ExternalProtobufShrinkConfigs.LIZIZ.LIZ();
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io());
        C925940a5t c925940a5t = Functions.LIZLLL;
        observableSubscribeOn2.subscribe(c925940a5t, c925940a5t);
    }

    @Override // X.InterfaceC1481680oYF
    public final void prefetch(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        IESPrefetchProcessor iESPrefetchProcessorLIZJ = LIZJ(url);
        if (iESPrefetchProcessorLIZJ != null) {
            iESPrefetchProcessorLIZJ.prefetch(url);
        }
    }

    public static final class LocalStorageImpl implements ILocalStorage {
        public final String LIZ;
        public final Lazy LIZIZ;

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final void removeAll() {
        }

        public LocalStorageImpl(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.LIZ = channel;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 450));
        }

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final String getString(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return ((InterfaceC1416960mrr) this.LIZIZ.getValue()).getString(key);
        }

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final Collection<String> getStringSet(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return ((InterfaceC1416960mrr) this.LIZIZ.getValue()).LIZ(key);
        }

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final void remove(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((InterfaceC1416960mrr) this.LIZIZ.getValue()).remove(key);
        }

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final void putString(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ((InterfaceC1416960mrr) this.LIZIZ.getValue()).putString(key, value);
        }

        @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
        public final void putStringSet(String key, Collection<String> collection) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(collection, "collection");
            ((InterfaceC1416960mrr) this.LIZIZ.getValue()).LIZIZ(key, collection);
        }
    }

    @Override // X.InterfaceC1481680oYF
    public final Map<String, Object> getCacheByScheme(String url) {
        List<PrefetchProcess> cacheByScheme;
        Intrinsics.checkNotNullParameter(url, "url");
        IESPrefetchProcessor iESPrefetchProcessorLIZJ = LIZJ(url);
        if (iESPrefetchProcessorLIZJ != null) {
            cacheByScheme = iESPrefetchProcessorLIZJ.getCacheByScheme(url);
        } else {
            cacheByScheme = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cacheByScheme != null) {
            for (PrefetchProcess prefetchProcess : cacheByScheme) {
                INetworkExecutor.HttpResponse response = prefetchProcess.getResponse();
                if (response != null) {
                    linkedHashMap.put(prefetchProcess.getRequest().getUrl(), response);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1481680oYF
    public final JSONObject getCacheJsonByScheme(String url) throws JSONException {
        List<PrefetchProcess> cacheByScheme;
        INetworkExecutor.HttpResponse response;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(url, "url");
        IESPrefetchProcessor iESPrefetchProcessorLIZJ = LIZJ(url);
        JSONObject jSONObject2 = null;
        if (iESPrefetchProcessorLIZJ != null && (cacheByScheme = iESPrefetchProcessorLIZJ.getCacheByScheme(url)) != null) {
            for (PrefetchProcess prefetchProcess : cacheByScheme) {
                String url2 = prefetchProcess.getRequest().getUrl();
                if (url2.length() != 0 && (response = prefetchProcess.getResponse()) != null && (response instanceof C1430200nDD) && response.getStatusCode() == 200 && (jSONObject = (JSONObject) ((PrefetchNetworkExecutorImpl.MultiFormatResponse) response).LIZIZ.getValue()) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("raw")) != null) {
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    jSONObject2.put(url2, jSONObjectOptJSONObject);
                }
            }
        }
        return jSONObject2;
    }

    public final IESPrefetchProcessor LIZJ(final String str) {
        Object objCreateFailure;
        if (str == null) {
            return null;
        }
        Map<String, IESPrefetchProcessor> map = this.LIZ;
        try {
            List<Pattern> listLIZ = C1482060oYr.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ, "getGroupTypePattern(...)");
            Matcher matcher = (Matcher) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(listLIZ), new Function1<Pattern, Matcher>() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor$getChannelFrom$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Matcher invoke(Pattern pattern) {
                    return pattern.matcher(str);
                }
            }), AFLambdaS388S0000000_30.get$arr$(173)));
            if (matcher != null) {
                objCreateFailure = StringsKt__StringsKt.substringBefore$default(LIZ(str, matcher), '/', (String) null, 2, (Object) null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.pre3.liv444", "gcha2f", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get channel from url failed, url: ");
            sb.append(str);
            sb.append(", exception=");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1484260ocP.LIZIZ("LivePrefetchProcessor", StringBuilderCache.release(sb), false);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        IESPrefetchProcessor iESPrefetchProcessor = map.get(objCreateFailure);
        if (iESPrefetchProcessor == null) {
            return this.LIZ.get(null);
        }
        return iESPrefetchProcessor;
    }

    public static final IESPrefetchProcessor LIZIZ(String str, final List list) {
        IESPrefetchProcessor.EnvConfigurator envConfigurator = new IESPrefetchProcessor.EnvConfigurator("live");
        envConfigurator.setDebug(false);
        envConfigurator.setWorkerExecutor((Executor) new Executor() { // from class: com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor$initProcessors$createProcessor$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Observable.just(runnable).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(42), 3), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(43), 3));
            }
        });
        if (!new SSettingKey<Boolean>() { // from class: X.0nDI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            envConfigurator.setLocalStorage((ILocalStorage) new LocalStorageImpl(str));
        }
        envConfigurator.setConfigProvider(new IConfigProvider() { // from class: X.0nDH
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                return list;
            }
        });
        envConfigurator.setNetworkExecutor((INetworkExecutor) new PrefetchNetworkExecutorImpl());
        return envConfigurator.apply();
    }

    public static String LIZ(String str, Matcher matcher) {
        int iCoerceAtLeast;
        String strSubstring;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null);
        Integer numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtMost(iIndexOf$default, iIndexOf$default2));
        if (numValueOf.intValue() >= 0) {
            iCoerceAtLeast = numValueOf.intValue();
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, iIndexOf$default2);
        }
        if (iCoerceAtLeast != -1) {
            strSubstring = str.substring(matcher.end(), iCoerceAtLeast);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str.substring(matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return StringsKt__StringsKt.trim(strSubstring, '/');
    }
}
