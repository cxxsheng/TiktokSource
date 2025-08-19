package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AOSubscribeS781S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.gift.platform.core.keva_store.AssetKevaKey;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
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
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21127317fI implements C07VH, InterfaceC1610706Cg {
    public final C21128117fQ a;
    public final InterfaceC21128017fP b;
    public final ConcurrentHashMap<String, Long> c;
    public final LinkedHashMap<String, Long> d;
    public final ConcurrentHashMap<String, InterfaceC21127417fJ> e;
    public final BehaviorSubject<Boolean> f;
    public final BehaviorSubject<Boolean> g;
    public final BehaviorSubject<Boolean> h;
    public final PublishSubject<InterfaceC21127417fJ> i;
    public Disposable j;
    public volatile boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4433m;
    public final Lazy n;
    public final CompositeDisposable o;
    public final Lazy p;

    @Override // X.C07VH
    public final void onStop() {
        LJIILL();
    }

    public final InterfaceC21141917he LIZLLL() {
        return (InterfaceC21141917he) this.n.getValue();
    }

    public final List<String> LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        if (!LIZLLL().getCleanWhiteConfig().getEnable()) {
            return arrayList;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (Map.Entry<String, Long> entry : this.d.entrySet()) {
            String key = entry.getKey();
            if (jCurrentTimeMillis - entry.getValue().longValue() < LIZLLL().getCleanWhiteConfig().getExpireTime()) {
                arrayList.add(key);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("白名单内容: ");
        sb.append(arrayList);
        C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
        return arrayList;
    }

    public final void LJIILL() {
        final LinkedHashMap linkedHashMap;
        final LinkedHashMap linkedHashMap2;
        Disposable disposable = this.j;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        final LinkedHashMap linkedHashMap3 = null;
        if (this.l && LIZLLL().getCleanWhiteConfig().getEnable()) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.d);
        } else {
            linkedHashMap = null;
        }
        if (this.k && LIZLLL().getDownloadBlackConfig().getEnable()) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(this.c);
        } else {
            linkedHashMap2 = null;
        }
        if (LIZLLL().getEnable() && this.f4433m) {
            linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(this.e);
        }
        if (linkedHashMap2 == null && linkedHashMap == null && linkedHashMap3 == null) {
            return;
        }
        this.l = false;
        this.k = false;
        this.f4433m = false;
        Single singleCreate = Single.create(new SingleOnSubscribe<Unit>() { // from class: X.17fG
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Map<String, Long> map = linkedHashMap;
                if (map != null) {
                    String json = GsonProtectorUtils.toJson(Json.getGson(), map);
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                    InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                    C21126817fD.LIZIZ(AssetKevaKey.RESOURCE_DELETE_WHITE_LIST, json);
                }
                LinkedHashMap<String, Long> linkedHashMap4 = linkedHashMap2;
                if (linkedHashMap4 != null) {
                    String json2 = GsonProtectorUtils.toJson(Json.getGson(), linkedHashMap4);
                    Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(obj)");
                    InterfaceC21097617aV interfaceC21097617aV2 = C21126817fD.LIZ;
                    C21126817fD.LIZIZ(AssetKevaKey.RESOURCE_DOWNLOAD_BLACK_LIST, json2);
                }
                Map<String, InterfaceC21127417fJ> map2 = linkedHashMap3;
                if (map2 != null) {
                    String json3 = GsonProtectorUtils.toJson(Json.getGson(), map2);
                    Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(obj)");
                    InterfaceC21097617aV interfaceC21097617aV3 = C21126817fD.LIZ;
                    C21126817fD.LIZIZ(AssetKevaKey.RESOURCE_USED_INFORMATION_RECORD, json3);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("写回黑名单内容: ");
                sb.append(linkedHashMap2);
                C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
                emitter.onSuccess(Unit.INSTANCE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        this.j = singleCreate.subscribeOn(schedulerIo).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(35), 187), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(36), 189));
    }

    public final void LIZ() {
        int iIntValue;
        if (!LIZLLL().getDownloadBlackConfig().getEnable()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Iterator<Map.Entry<String, Long>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - it.next().getValue().longValue() > LIZLLL().getDownloadBlackConfig().getExpireTime()) {
                it.remove();
            }
        }
        int size = this.c.size() - LIZLLL().getDownloadBlackConfig().getLength();
        if (size > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<String, Long>> it2 = this.c.entrySet().iterator();
            while (true) {
                iIntValue = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<String, Long> next = it2.next();
                next.getKey();
                long jLongValue = next.getValue().longValue();
                Integer num = (Integer) linkedHashMap.get(Long.valueOf(jLongValue));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                linkedHashMap.put(Long.valueOf(jLongValue), Integer.valueOf(iIntValue + 1));
            }
            long jLongValue2 = -1;
            if (linkedHashMap.size() <= 0) {
                return;
            }
            Iterator it3 = linkedHashMap.entrySet().iterator();
            int iIntValue2 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                Map.Entry entry = (Map.Entry) next2;
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                iIntValue2 += ((Number) value).intValue();
                if (iIntValue2 > size) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    jLongValue2 = ((Number) key).longValue();
                    break;
                }
            }
            Iterator<Map.Entry<String, Long>> it4 = this.c.entrySet().iterator();
            while (it4.hasNext() && iIntValue <= size) {
                if (it4.next().getValue().longValue() <= jLongValue2) {
                    it4.remove();
                    iIntValue++;
                }
            }
        }
        this.k = true;
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable observableCreate = Observable.create(new AOSubscribeS781S0100000_43(this, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(source)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableCreate.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe = observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 57), 175), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(30), 177));
        if (!LIZLLL().getEnable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceRecordService assetsFileArrayInitStatus.value = ");
        sb.append(this.a.f4434m.getValue());
        C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.a.f4434m.getValue(), Boolean.TRUE)) {
            Observable observableCreate2 = Observable.create(new AOSubscribeS781S0100000_43(this, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(source)");
            Scheduler schedulerIo2 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
            Observable observableSubscribeOn2 = observableCreate2.subscribeOn(schedulerIo2);
            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
            this.o.add(observableSubscribeOn2.subscribeOn(schedulerMainThread2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 55), 182), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(33), 184)));
        } else {
            BehaviorSubject<Boolean> behaviorSubject = this.a.f4434m;
            Scheduler schedulerIo3 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo3, "io()");
            Observable<R> map = behaviorSubject.observeOn(schedulerIo3).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 56), 47));
            Scheduler schedulerMainThread3 = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread3, "mainThread()");
            this.o.add(map.observeOn(schedulerMainThread3).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 58), 192), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(39), 194)));
        }
        this.o.add(disposableSubscribe);
    }

    public final void LJIILJJIL(String str) {
        if (str == null || !LIZLLL().getEnable()) {
            return;
        }
        this.e.remove(str);
        this.f4433m = true;
    }

    public final void LJIIZILJ(String str) {
        if (str == null || !LIZLLL().getDownloadBlackConfig().getEnable()) {
            return;
        }
        this.c.remove(str);
        this.c.put(str, Long.valueOf(System.currentTimeMillis() / 1000));
        this.k = true;
    }

    public C21127317fI(C21128117fQ fileCacheService, InterfaceC21128017fP hostFileService) {
        Intrinsics.checkNotNullParameter(fileCacheService, "fileCacheService");
        Intrinsics.checkNotNullParameter(hostFileService, "hostFileService");
        this.a = fileCacheService;
        this.b = hostFileService;
        this.c = new ConcurrentHashMap<>();
        this.d = new LinkedHashMap<>();
        this.e = new ConcurrentHashMap<>();
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.f = behaviorSubjectCreateDefault;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(value)");
        this.g = behaviorSubjectCreateDefault2;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(value)");
        this.h = behaviorSubjectCreateDefault3;
        PublishSubject<InterfaceC21127417fJ> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.i = publishSubjectCreate;
        this.n = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(103));
        this.o = new CompositeDisposable();
        this.p = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(104));
    }

    public final void LJJIIJ(long j, String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (!LIZLLL().getCleanWhiteConfig().getEnable()) {
            return;
        }
        this.d.remove(md5);
        this.d.put(md5, Long.valueOf(j));
        int size = this.d.size();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Iterator<Map.Entry<String, Long>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Long> next = it.next();
            if (size > LIZLLL().getCleanWhiteConfig().getLength()) {
                it.remove();
            } else if (jCurrentTimeMillis - next.getValue().longValue() <= LIZLLL().getCleanWhiteConfig().getExpireTime()) {
                break;
            } else {
                it.remove();
            }
            size--;
        }
        this.l = true;
    }

    public final Pair<Boolean, Map<String, InterfaceC21127417fJ>> LJIIJ(C21128117fQ c21128117fQ, boolean z) {
        Map map;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceRecordService initResourceModelSp, isInit = ");
        sb.append(z);
        C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!z) {
            return new Pair<>(Boolean.FALSE, linkedHashMap);
        }
        ConcurrentHashMap<String, String> concurrentHashMap = c21128117fQ.c;
        if (LIZLLL().getEnable()) {
            try {
                InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                String strLIZ = C21126817fD.LIZ(AssetKevaKey.RESOURCE_USED_INFORMATION_RECORD);
                if (strLIZ.length() > 0) {
                    Gson gson = Json.getGson();
                    KTypeProjection.Companion companion = KTypeProjection.Companion;
                    map = (Map) gson.fromJson(strLIZ, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(InterfaceC21127417fJ.class)))));
                    if (map != null) {
                        linkedHashMap.putAll(map);
                    }
                } else {
                    map = null;
                }
                StringBuilder sb2 = new StringBuilder("ResourceRecordService initResourceModelSp, recordListString = ");
                sb2.append(strLIZ);
                sb2.append(", list.size = ");
                if (map == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(map.size());
                }
                sb2.append(numValueOf);
                C21223317um.LIZ("GiftAssetClean", sb2.toString());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((InterfaceC21127417fJ) entry.getValue()).getSize() <= 0) {
                        String str = (String) entry.getKey();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.a.LIZLLL());
                        sb3.append('/');
                        sb3.append(str);
                        sb3.append('/');
                        String strRelease = StringBuilderCache.release(sb3);
                        if (this.b.r1(strRelease)) {
                            ((InterfaceC21127417fJ) entry.getValue()).setSize(this.b.LLIIJLIL(strRelease) / 1024);
                        } else {
                            it.remove();
                        }
                    }
                }
                for (Map.Entry<String, String> entry2 : concurrentHashMap.entrySet()) {
                    String key = entry2.getKey();
                    String value = entry2.getValue();
                    if (!linkedHashMap.containsKey(key) && !Intrinsics.areEqual(key, "zip") && this.b.r1(value)) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21127417fJ.class);
                        InterfaceC21127417fJ interfaceC21127417fJ = (InterfaceC21127417fJ) interfaceC21248317yoLIZLLL;
                        interfaceC21127417fJ.setMd5(key);
                        interfaceC21127417fJ.setSize(this.b.LLIIJLIL(value) / 1024);
                        if (((InterfaceC264390AHq) this.p.getValue()).getEnableChangeUseTime()) {
                            interfaceC21127417fJ.setLastUsedTime(0L);
                        }
                        linkedHashMap.put(key, interfaceC21248317yoLIZLLL);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ResourceRecordService initResourceModelSp, fileCache foreach, recordItem = ");
                        String json = Json.getGson().toJson(linkedHashMap.get(key));
                        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                        sb4.append(json);
                        C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb4));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.ef.del3.res51", "inres2modsp", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("record list parse error, error is ");
                sb5.append(th.getMessage());
                C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb5), null);
            }
        }
        return new Pair<>(Boolean.TRUE, linkedHashMap);
    }

    public final void LJIILIIL(long j, String md5, boolean z) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (LIZLLL().getDownloadBlackConfig().getEnable() && this.c.contains(md5)) {
            this.c.remove(md5);
            this.k = true;
            if (z && j > 0) {
                C1640980shB c1640980shB = new C1640980shB();
                c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                new C406200FpX(c1640980shB.LIZIZ).LIZ("assets_need_download", Long.valueOf(j));
                InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                C1641780siT c1641780siT = c1640980shB.LIZLLL;
                interfaceC1639920sfT.vi("ttlive_assets_need_download", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            }
        }
    }

    public final void LJIJ(long j, long j2, long j3, long j4, String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (!LIZLLL().getEnable()) {
            return;
        }
        InterfaceC21127417fJ interfaceC21127417fJ = this.e.get(md5);
        if (interfaceC21127417fJ != null) {
            interfaceC21127417fJ.setLastUsedTime(j);
            if (j2 > 0) {
                interfaceC21127417fJ.setSize(j2);
            }
            if (j3 > 0) {
                interfaceC21127417fJ.setAssetId(j3);
            }
            interfaceC21127417fJ.setMd5(md5);
            interfaceC21127417fJ.setKeepALiveTime(j4);
        } else {
            interfaceC21127417fJ = (InterfaceC21127417fJ) C21248617yr.LIZLLL(InterfaceC21127417fJ.class);
            interfaceC21127417fJ.setLastUsedTime(j);
            interfaceC21127417fJ.setMd5(md5);
            interfaceC21127417fJ.setSize(j2);
            interfaceC21127417fJ.setAssetId(j3);
            interfaceC21127417fJ.setKeepALiveTime(j4);
            this.e.put(md5, interfaceC21127417fJ);
        }
        C21223317um.LIZ("GiftAssetClean", "ResourceRecordService updateRecordList, md5=" + md5 + ", usedTime=" + j + ", size=" + j2 + ", assetId=" + j3 + ", keepAliveTime=" + j4);
        this.i.onNext(interfaceC21127417fJ);
        this.f4433m = true;
    }
}
