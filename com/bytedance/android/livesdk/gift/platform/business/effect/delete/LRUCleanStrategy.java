package com.bytedance.android.livesdk.gift.platform.business.effect.delete;

import X.C05PH;
import X.C1635480sYJ;
import X.C21127317fI;
import X.C21128117fQ;
import X.C21201217rD;
import X.C21223317um;
import X.C21248617yr;
import X.C946800adX;
import X.InterfaceC1641570si8;
import X.InterfaceC1641730siO;
import X.InterfaceC21127417fJ;
import X.InterfaceC21127817fN;
import X.InterfaceC21141917he;
import X.InterfaceC21142017hf;
import Y.AComparatorS93S0000000_43;
import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS133S0000000_42;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.core.resources.AssetCleanStrategy;
import com.bytedance.android.live.core.resources.AssetPoolConfig;
import com.bytedance.android.live.core.resources.CleanStrategyType;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy;
import com.bytedance.android.livesdk.gift.platform.core.keva_store.AssetKevaKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class LRUCleanStrategy implements InterfaceC1641730siO {
    public final C21127317fI LIZ;
    public final InterfaceC1641570si8 LIZIZ;
    public final C21128117fQ LIZJ;
    public final CompositeDisposable LIZLLL;
    public final Map<String, Map<String, InterfaceC21127417fJ>> LJ;
    public final Map<String, Long> LJFF;
    public final Map<String, AssetPoolConfig> LJI;
    public final Lazy LJII;
    public volatile boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public Disposable LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public InterfaceC21127817fN LJIILIIL;

    @Override // X.InterfaceC1641730siO
    public final void leaveRoom() throws Throwable {
        LJIIJ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class CleanResourceResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CleanResourceResult[] $VALUES;
        public static final CleanResourceResult FILE_NOT_EXIST;
        public static final CleanResourceResult FILE_REMOVE_FAILED;
        public static final CleanResourceResult FILE_REMOVE_SUCCESS;

        public static EnumEntries<CleanResourceResult> getEntries() {
            return $ENTRIES;
        }

        public static CleanResourceResult[] values() {
            return (CleanResourceResult[]) $VALUES.clone();
        }

        static {
            CleanResourceResult cleanResourceResult = new CleanResourceResult("FILE_REMOVE_SUCCESS", 0);
            FILE_REMOVE_SUCCESS = cleanResourceResult;
            CleanResourceResult cleanResourceResult2 = new CleanResourceResult("FILE_REMOVE_FAILED", 1);
            FILE_REMOVE_FAILED = cleanResourceResult2;
            CleanResourceResult cleanResourceResult3 = new CleanResourceResult("FILE_NOT_EXIST", 2);
            FILE_NOT_EXIST = cleanResourceResult3;
            CleanResourceResult[] cleanResourceResultArr = {cleanResourceResult, cleanResourceResult2, cleanResourceResult3};
            $VALUES = cleanResourceResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cleanResourceResultArr);
        }

        public static CleanResourceResult valueOf(String str) {
            return (CleanResourceResult) Enum.valueOf(CleanResourceResult.class, str);
        }

        public CleanResourceResult(String str, int i) {
        }
    }

    public final InterfaceC21141917he LJI() {
        return (InterfaceC21141917he) this.LJII.getValue();
    }

    @Override // X.InterfaceC1641730siO
    public final void destroy() throws Throwable {
        LJIIJ();
        this.LIZLLL.clear();
        Disposable disposable = this.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIIJ() throws Throwable {
        if (this.LJIIJJI) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Map<String, InterfaceC21127417fJ>> entry : this.LJ.entrySet()) {
                String key = entry.getKey();
                Map<String, InterfaceC21127417fJ> value = entry.getValue();
                if (!Intrinsics.areEqual(key, "not_belong_poll_resource_tag")) {
                    linkedHashMap.put(key, value.keySet());
                }
            }
            Single singleCreate = Single.create(new SingleOnSubscribe<Unit>() { // from class: X.17fE
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Unit> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    String json = GsonProtectorUtils.toJson(Json.getGson(), linkedHashMap);
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                    InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                    C21126817fD.LIZIZ(AssetKevaKey.RESOURCE_LRU_MD5_CACHE, json);
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            singleCreate.subscribeOn(schedulerIo).subscribe(new C05PH());
            this.LJIIJJI = false;
        }
    }

    @Override // X.InterfaceC1641730siO
    public final long LIZJ() {
        List arrayList;
        Collection<InterfaceC21127417fJ> collectionValues;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Map<String, InterfaceC21127417fJ>>> it = this.LJ.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            Map<String, InterfaceC21127417fJ> map = this.LJ.get(key);
            if (map == null || (collectionValues = map.values()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues)) == null) {
                arrayList = new ArrayList();
            }
            linkedHashMap.put(key, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.LIZ.LJIIIZ());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        long size = 0;
        while (it2.hasNext()) {
            List<InterfaceC21127417fJ> list = (List) ((Map.Entry) it2.next()).getValue();
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS93S0000000_43(2));
            }
            long jLIZIZ = C946800adX.LIZIZ() / 1000;
            for (InterfaceC21127417fJ interfaceC21127417fJ : list) {
                if (!LJIIIIZZ(interfaceC21127417fJ, arrayList2, jLIZIZ, null) && jLIZIZ - interfaceC21127417fJ.getLastUsedTime() > C21201217rD.LIZIZ().getExpireDurationSecond()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getDeletableCacheSizeMB, 可清理礼物资源, 资源ID是：");
                    sb.append(interfaceC21127417fJ.getAssetId());
                    sb.append("， 资源大小是： ");
                    sb.append(interfaceC21127417fJ.getSize());
                    C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb));
                    size += interfaceC21127417fJ.getSize();
                }
            }
        }
        return size / 1024;
    }

    @Override // X.InterfaceC1641730siO
    public final void init() {
        Disposable disposableSubscribe;
        if (!LJI().getEnable()) {
            return;
        }
        Single singleCreate = Single.create(new SingleOnSubscribe<Map<String, ? extends List<? extends String>>>() { // from class: X.17fC
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Map<String, ? extends List<? extends String>>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                    String strLIZ = C21126817fD.LIZ(AssetKevaKey.RESOURCE_LRU_MD5_CACHE);
                    if (strLIZ != null && strLIZ.length() != 0) {
                        Gson gson = Json.getGson();
                        KTypeProjection.Companion companion = KTypeProjection.Companion;
                        linkedHashMap.putAll((Map) gson.fromJson(strLIZ, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))))));
                    }
                    emitter.onSuccess(linkedHashMap);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.del3.LRUCleanStrategy$init$dispose$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.onError(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Single singleSubscribeOn = singleCreate.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe2 = singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 52), 178), new AConsumerS129S0100000_42((Object) new AObjectS133S0000000_42(2), 2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        PublishSubject<InterfaceC21127417fJ> publishSubject = this.LIZ.i;
        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
        Observable<InterfaceC21127417fJ> observableObserveOn = publishSubject.observeOn(schedulerMainThread2);
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 54), 181), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(32), 183))) != null) {
            this.LIZLLL.add(disposableSubscribe);
        }
        this.LIZLLL.add(disposableSubscribe2);
    }

    @Override // X.InterfaceC1641730siO
    public final void LIZLLL(CleanOpportunity cleanOpportunity) {
        Intrinsics.checkNotNullParameter(cleanOpportunity, "cleanOpportunity");
        if (C1635480sYJ.LIZ[cleanOpportunity.ordinal()] == 1) {
            this.LJIIIZ = false;
            this.LJIILIIL = null;
        } else {
            this.LJIIIIZZ = false;
        }
    }

    @Override // X.InterfaceC1641730siO
    public final void LIZIZ(Map<String, ? extends AssetPoolConfig> strategyMap) {
        int poolSize;
        int redLinePoolSize;
        Intrinsics.checkNotNullParameter(strategyMap, "strategyMap");
        if (LJI().getEnable()) {
            Map<String, InterfaceC21142017hf> poolConfig = LJI().getPoolConfig();
            for (Map.Entry<String, ? extends AssetPoolConfig> entry : strategyMap.entrySet()) {
                String key = entry.getKey();
                AssetPoolConfig value = entry.getValue();
                InterfaceC21142017hf interfaceC21142017hf = poolConfig.get(key);
                if (interfaceC21142017hf != null && value.getCleanStrategy() == CleanStrategyType.LRU.getValue()) {
                    if (value.getPoolSize() >= interfaceC21142017hf.getPoolSize() && value.getPoolSize() <= interfaceC21142017hf.getRedLinePoolSize()) {
                        poolSize = value.getPoolSize();
                    } else {
                        poolSize = interfaceC21142017hf.getPoolSize();
                    }
                    if (value.getMaxSize() >= interfaceC21142017hf.getPoolSize() && value.getPoolSize() <= interfaceC21142017hf.getRedLinePoolSize()) {
                        redLinePoolSize = value.getMaxSize();
                    } else {
                        redLinePoolSize = interfaceC21142017hf.getRedLinePoolSize();
                    }
                    AssetPoolConfig assetPoolConfig = (AssetPoolConfig) ((FlexModel) C21248617yr.LIZLLL(AssetPoolConfig.class));
                    assetPoolConfig.setPoolSize(poolSize);
                    assetPoolConfig.setCleanStrategy(value.getCleanStrategy());
                    assetPoolConfig.setMaxSize(redLinePoolSize);
                    this.LJI.put(key, assetPoolConfig);
                }
            }
        }
    }

    @Override // X.InterfaceC1641730siO
    public final void LJ(List<? extends IAssetsModel> assetList) {
        String assetType;
        String strUi;
        InterfaceC21127417fJ interfaceC21127417fJ;
        long keepAliveTime;
        String assetType2;
        String assetType3;
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        ConcurrentHashMap<String, InterfaceC21127417fJ> concurrentHashMap = this.LIZ.e;
        if (concurrentHashMap.isEmpty()) {
            C21223317um.LIZJ(4, "GiftAssetClean", "resourceRecord is empty", null);
            return;
        }
        for (IAssetsModel iAssetsModel : assetList) {
            AssetCleanStrategy cleanStrategy = iAssetsModel.getCleanStrategy();
            if (cleanStrategy != null && cleanStrategy.getCleanType() == CleanStrategyType.LRU.getValue()) {
                Set setKeySet = ((LinkedHashMap) this.LJI).keySet();
                AssetCleanStrategy cleanStrategy2 = iAssetsModel.getCleanStrategy();
                if (cleanStrategy2 != null) {
                    assetType = cleanStrategy2.getAssetType();
                } else {
                    assetType = null;
                }
                if (CollectionsKt___CollectionsKt.contains(setKeySet, assetType) && (strUi = this.LIZIZ.Ui(iAssetsModel.getId())) != null && (interfaceC21127417fJ = concurrentHashMap.get(strUi)) != null) {
                    AssetCleanStrategy cleanStrategy3 = iAssetsModel.getCleanStrategy();
                    if (cleanStrategy3 != null) {
                        keepAliveTime = cleanStrategy3.getKeepAliveTime();
                    } else {
                        keepAliveTime = 0;
                    }
                    interfaceC21127417fJ.setKeepALiveTime(keepAliveTime);
                    Map<String, Map<String, InterfaceC21127417fJ>> map = this.LJ;
                    AssetCleanStrategy cleanStrategy4 = iAssetsModel.getCleanStrategy();
                    if (cleanStrategy4 != null) {
                        assetType2 = cleanStrategy4.getAssetType();
                    } else {
                        assetType2 = null;
                    }
                    Map<String, InterfaceC21127417fJ> linkedHashMap = map.get(assetType2);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    if (!linkedHashMap.containsKey(strUi)) {
                        linkedHashMap.put(strUi, interfaceC21127417fJ);
                        this.LJIIJJI = true;
                    }
                    AssetCleanStrategy cleanStrategy5 = iAssetsModel.getCleanStrategy();
                    if (cleanStrategy5 != null && (assetType3 = cleanStrategy5.getAssetType()) != null) {
                        this.LJ.put(assetType3, linkedHashMap);
                    }
                    Map<String, InterfaceC21127417fJ> map2 = this.LJ.get("not_belong_poll_resource_tag");
                    if (map2 != null) {
                        map2.remove(strUi);
                    }
                }
            }
        }
    }

    public final void LJII(Map<String, ? extends List<String>> map) {
        ConcurrentHashMap<String, InterfaceC21127417fJ> concurrentHashMap = this.LIZ.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordMap size is ");
        sb.append(concurrentHashMap.size());
        C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            Map<String, InterfaceC21127417fJ> linkedHashMap2 = this.LJ.get(key);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            long size = 0;
            for (String str : value) {
                InterfaceC21127417fJ interfaceC21127417fJ = concurrentHashMap.get(str);
                if (interfaceC21127417fJ != null) {
                    if (!linkedHashMap2.containsKey(str)) {
                        linkedHashMap3.put(str, interfaceC21127417fJ);
                        linkedHashMap.put(str, interfaceC21127417fJ);
                    }
                    size += interfaceC21127417fJ.getSize();
                }
            }
            linkedHashMap3.putAll(linkedHashMap2);
            this.LJ.put(key, linkedHashMap3);
            this.LJFF.put(key, Long.valueOf(size));
        }
        if (C21201217rD.LIZ().getEnable()) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry<String, InterfaceC21127417fJ> entry2 : concurrentHashMap.entrySet()) {
                String key2 = entry2.getKey();
                entry2.getValue();
                if (!linkedHashMap.containsKey(key2) && !Intrinsics.areEqual(key2, "zip")) {
                    linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                }
            }
            this.LJ.put("not_belong_poll_resource_tag", MapsKt__MapsKt.toMutableMap(linkedHashMap4));
        }
    }

    @Override // X.InterfaceC1641730siO
    public final void LIZ(final CleanOpportunity cleanOpportunity, InterfaceC21127817fN interfaceC21127817fN) {
        List arrayList;
        Collection<InterfaceC21127417fJ> collectionValues;
        List arrayList2;
        Collection<InterfaceC21127417fJ> collectionValues2;
        Intrinsics.checkNotNullParameter(cleanOpportunity, "cleanOpportunity");
        if (C1635480sYJ.LIZ[cleanOpportunity.ordinal()] == 1) {
            this.LJIIIZ = true;
            this.LJIILIIL = interfaceC21127817fN;
            Disposable disposable = this.LJIIJ;
            if (disposable != null && !disposable.isDisposed()) {
                InterfaceC21127817fN interfaceC21127817fN2 = this.LJIILIIL;
                if (interfaceC21127817fN2 != null) {
                    interfaceC21127817fN2.LIZJ();
                    return;
                }
                return;
            }
            if (LJI().getEnable() && !this.LJ.isEmpty()) {
                InterfaceC21127817fN interfaceC21127817fN3 = this.LJIILIIL;
                if (interfaceC21127817fN3 != null) {
                    interfaceC21127817fN3.LIZIZ();
                }
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Map<String, InterfaceC21127417fJ>> entry : this.LJ.entrySet()) {
                    String key = entry.getKey();
                    entry.getValue();
                    Map<String, InterfaceC21127417fJ> map = this.LJ.get(key);
                    if (map == null || (collectionValues2 = map.values()) == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues2)) == null) {
                        arrayList2 = new ArrayList();
                    }
                    linkedHashMap.put(key, arrayList2);
                }
                final ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.LIZ.LJIIIZ());
                Single singleCreate = Single.create(new SingleOnSubscribe<Map<String, ? extends List<? extends InterfaceC21127417fJ>>>() { // from class: X.17hb
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Map<String, ? extends List<? extends InterfaceC21127417fJ>>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<String, List<InterfaceC21127417fJ>> entry2 : linkedHashMap.entrySet()) {
                            String key2 = entry2.getKey();
                            List<InterfaceC21127417fJ> value = entry2.getValue();
                            if (value.size() > 1) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(value, new AComparatorS93S0000000_43(5));
                            }
                            Iterator<InterfaceC21127417fJ> it = value.iterator();
                            ArrayList arrayList4 = new ArrayList();
                            long jLIZIZ = C946800adX.LIZIZ() / 1000;
                            while (it.hasNext() && this.LJIIIZ) {
                                InterfaceC21127417fJ next = it.next();
                                LRUCleanStrategy lRUCleanStrategy = this;
                                List<String> list = arrayList3;
                                lRUCleanStrategy.getClass();
                                if (!LRUCleanStrategy.LJIIIIZZ(next, list, jLIZIZ, null) && jLIZIZ - next.getLastUsedTime() > C21201217rD.LIZIZ().getExpireDurationSecond()) {
                                    LRUCleanStrategy.CleanResourceResult cleanResourceResultLJFF = this.LJFF(next, jLIZIZ, CleanOpportunity.MANUAL_CLEAN_IN_ROOM, key2);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("删除结果：");
                                    sb.append(cleanResourceResultLJFF);
                                    sb.append(", 资源ID是：");
                                    sb.append(next.getAssetId());
                                    C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
                                    if (cleanResourceResultLJFF == LRUCleanStrategy.CleanResourceResult.FILE_REMOVE_SUCCESS || cleanResourceResultLJFF == LRUCleanStrategy.CleanResourceResult.FILE_NOT_EXIST) {
                                        arrayList4.add(next);
                                        next.getSize();
                                    }
                                }
                            }
                            linkedHashMap2.put(key2, arrayList4);
                        }
                        emitter.onSuccess(linkedHashMap2);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Single singleSubscribeOn = singleCreate.subscribeOn(schedulerIo);
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                this.LJIIJ = singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 59), 195), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 51), 176));
                return;
            }
            InterfaceC21127817fN interfaceC21127817fN4 = this.LJIILIIL;
            if (interfaceC21127817fN4 == null) {
                return;
            }
            interfaceC21127817fN4.LIZLLL();
            return;
        }
        if (LJI().getEnable()) {
            if (this.LJ.isEmpty()) {
                C21223317um.LIZJ(4, "GiftAssetClean", "池子为空，跳过清理", null);
            } else {
                Disposable disposable2 = this.LJIIJ;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    C21223317um.LIZJ(4, "GiftAssetClean", "上一次清理任务没有执行完成,跳过清理", null);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(this.LJFF);
                    final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry<String, Map<String, InterfaceC21127417fJ>> entry2 : this.LJ.entrySet()) {
                        String key2 = entry2.getKey();
                        entry2.getValue();
                        Map<String, InterfaceC21127417fJ> map2 = this.LJ.get(key2);
                        if (map2 == null || (collectionValues = map2.values()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues)) == null) {
                            arrayList = new ArrayList();
                        }
                        linkedHashMap3.put(key2, arrayList);
                    }
                    final ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(this.LIZ.LJIIIZ());
                    Single singleCreate2 = Single.create(new SingleOnSubscribe<Map<String, ? extends List<? extends InterfaceC21127417fJ>>>() { // from class: X.17hc
                        /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
                        @Override // io.reactivex.SingleOnSubscribe
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void subscribe(io.reactivex.SingleEmitter<java.util.Map<java.lang.String, ? extends java.util.List<? extends X.InterfaceC21127417fJ>>> r30) {
                            /*
                                Method dump skipped, instructions count: 381
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C21141717hc.subscribe(io.reactivex.SingleEmitter):void");
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(singleCreate2, "create(source)");
                    Scheduler schedulerIo2 = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
                    Single singleSubscribeOn2 = singleCreate2.subscribeOn(schedulerIo2);
                    Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
                    this.LJIIJ = singleSubscribeOn2.observeOn(schedulerMainThread2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, linkedHashMap2, 11), 191), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(38), 193));
                }
            }
        }
        this.LJIIIIZZ = true;
    }

    public LRUCleanStrategy(C21127317fI recordService, InterfaceC1641570si8 assetsService, C21128117fQ fileCacheService) {
        Map<String, Map<String, InterfaceC21127417fJ>> linkedHashMap;
        Intrinsics.checkNotNullParameter(recordService, "recordService");
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(fileCacheService, "fileCacheService");
        this.LIZ = recordService;
        this.LIZIZ = assetsService;
        this.LIZJ = fileCacheService;
        this.LIZLLL = new CompositeDisposable();
        if (C21201217rD.LIZJ().getAsyncUpdateAssetsModel()) {
            linkedHashMap = new ConcurrentHashMap<>();
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.LJ = linkedHashMap;
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(102));
    }

    public static boolean LJIIIIZZ(InterfaceC21127417fJ interfaceC21127417fJ, List list, long j, ConcurrentHashMap concurrentHashMap) {
        Integer num;
        if (list.contains(interfaceC21127417fJ.getMd5())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC21127417fJ.getMd5());
            sb.append("跳过删除, 资源ID是：");
            sb.append(interfaceC21127417fJ.getAssetId());
            sb.append(", 白名单更新时间 ");
            sb.append(interfaceC21127417fJ.getLastUsedTime());
            C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
            return true;
        }
        if (j <= interfaceC21127417fJ.getKeepALiveTime()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(interfaceC21127417fJ.getMd5());
            sb2.append("跳过删除, 资源ID是:");
            sb2.append(interfaceC21127417fJ.getAssetId());
            sb2.append(", server保活时间为 ");
            sb2.append(interfaceC21127417fJ.getKeepALiveTime());
            C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb2), null);
            return true;
        }
        if (concurrentHashMap != null && (num = (Integer) concurrentHashMap.get(interfaceC21127417fJ.getMd5())) != null && num.intValue() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(interfaceC21127417fJ.getMd5());
            sb3.append("跳过删除, 资源ID是:");
            sb3.append(interfaceC21127417fJ.getAssetId());
            sb3.append(", 跳过原因：正在播放");
            C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb3), null);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy.CleanResourceResult LJFF(X.InterfaceC21127417fJ r16, long r17, com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity r19, java.lang.String r20) {
        /*
            r15 = this;
            r7 = r17
            java.lang.String r2 = r16.getMd5()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.17fQ r0 = r15.LIZJ
            java.lang.String r0 = r0.LIZLLL()
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.17he r0 = r15.LJI()
            java.util.Map r0 = r0.getPoolConfig()
            r13 = r20
            java.lang.Object r0 = r0.get(r13)
            X.17hf r0 = (X.InterfaceC21142017hf) r0
            r1 = 0
            if (r0 == 0) goto La2
            long r5 = r0.getPoolExpireTime()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto La2
        L3e:
            java.lang.Class<X.17fP> r0 = X.InterfaceC21128017fP.class
            X.06Cg r1 = X.C1486800ogV.LIZ(r0)
            X.17fP r1 = (X.InterfaceC21128017fP) r1
            boolean r0 = r1.r1(r3)
            if (r0 == 0) goto Lae
            boolean r0 = r1.LLLLII(r3)
            if (r0 == 0) goto Lab
            com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity r0 = com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity.MANUAL_CLEAN_IN_ROOM
            r12 = r19
            if (r12 != r0) goto L92
            java.lang.String r10 = "pop_up"
        L5a:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r16.getMd5()
            r2.append(r0)
            java.lang.String r0 = "执行删除, 资源ID是："
            r2.append(r0)
            long r0 = r16.getAssetId()
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r2 = "GiftAssetClean"
            r1 = 0
            r0 = 4
            X.C21223317um.LIZJ(r0, r2, r3, r1)
            long r5 = r16.getAssetId()
            long r0 = r16.getLastUsedTime()
            long r7 = r7 - r0
            java.lang.String r9 = r16.getMd5()
            r11 = 0
            r14 = 16
            X.C1635470sYI.LIZ(r5, r7, r9, r10, r11, r12, r13, r14)
            com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy$CleanResourceResult r0 = com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy.CleanResourceResult.FILE_REMOVE_SUCCESS
            return r0
        L92:
            long r3 = r16.getLastUsedTime()
            long r1 = r7 - r3
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L9f
            java.lang.String r10 = "expire_clean"
            goto L5a
        L9f:
            java.lang.String r10 = "lru_clean"
            goto L5a
        La2:
            X.17he r0 = r15.LJI()
            long r5 = r0.getAssetExpireDuration()
            goto L3e
        Lab:
            com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy$CleanResourceResult r0 = com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy.CleanResourceResult.FILE_REMOVE_FAILED
            return r0
        Lae:
            com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy$CleanResourceResult r0 = com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy.CleanResourceResult.FILE_NOT_EXIST
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy.LJFF(X.17fJ, long, com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity, java.lang.String):com.bytedance.android.livesdk.gift.platform.business.effect.delete.LRUCleanStrategy$CleanResourceResult");
    }
}
