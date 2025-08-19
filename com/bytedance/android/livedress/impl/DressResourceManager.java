package com.bytedance.android.livedress.impl;

import X.AbstractC21097717aW;
import X.AbstractC21098417ad;
import X.C07VH;
import X.C0AHR;
import X.C21062217Np;
import X.C21096217aH;
import X.C21097917aY;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1636450sZs;
import X.InterfaceC1641590siA;
import X.InterfaceC953550aoQ;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS4S1100100_43;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.api.LoadTriggeredBy;
import com.bytedance.android.live.profit.dress.config.ResourceGetErrorType;
import com.bytedance.android.live.profit.dress.config.ResourceLoadErrorType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class DressResourceManager implements C07VH, InterfaceC953550aoQ {
    public final C21062217Np a;
    public final InterfaceC1636450sZs b;
    public final InterfaceC1641590siA c;
    public final CompositeDisposable d;
    public final Map<Integer, Function3<DressResourceManager, String, IDressModel, Observable<AbstractC21098417ad<AbstractC21097717aW>>>> e;
    public final Map<String, AbstractC21097717aW> f;

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZLLL("DressResourceManager", "destroying");
        this.d.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZLLL("DressResourceManager", "creating");
        DisposableKt.bind(this.b.Oh().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 202), 420)), this.d);
        InterfaceC1641590siA interfaceC1641590siA = this.c;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        Lazy lazy = C2482809hP.LIZ;
        Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
        DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIJ.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 201), 421)), this.d);
    }

    @Override // X.InterfaceC953550aoQ
    public final <T extends AbstractC21097717aW> T LIZ(String dressId, KClass<T> type) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get dress resource: dressId=");
        sb.append(dressId);
        sb.append(", type=");
        sb.append(type.getSimpleName());
        C21223317um.LIZLLL("DressResourceManager", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(dressId)) {
            C21096217aH.LIZ.LJII(ResourceGetErrorType.DressIdNotFound.getCode(), dressId, "dressId is blank");
            return null;
        }
        T t2 = (T) ((LinkedHashMap) this.f).get(dressId);
        if (t2 == null) {
            DisposableKt.bind(LIZIZ(dressId, LoadTriggeredBy.Getting).subscribe(), this.d);
            t2 = (T) ((LinkedHashMap) this.f).get(dressId);
            if (t2 == null) {
                C21096217aH.LIZ.LJII(ResourceGetErrorType.StillLoading.getCode(), dressId, "dress is still loading");
                return null;
            }
        }
        if (!type.isInstance(t2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dress resource found but type is mismatch: dressId=");
            sb2.append(dressId);
            sb2.append(", type=");
            sb2.append(type.getSimpleName());
            C21223317um.LIZJ(4, "DressResourceManager", StringBuilderCache.release(sb2), null);
            C21096217aH c21096217aH = C21096217aH.LIZ;
            int code = ResourceGetErrorType.DressTypeMisMatch.getCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("dressType mismatch: require=");
            sb3.append(type.getSimpleName());
            sb3.append(", found=");
            sb3.append(Reflection.getOrCreateKotlinClass(t2.getClass()).getSimpleName());
            c21096217aH.LJII(code, dressId, StringBuilderCache.release(sb3));
            return null;
        }
        return t2;
    }

    public final Observable<AbstractC21098417ad<AbstractC21097717aW>> LIZIZ(String str, LoadTriggeredBy loadTriggeredBy) {
        Observable<AbstractC21098417ad<AbstractC21097717aW>> observableJust;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading dress resource: dressId=");
        sb.append(str);
        C21223317um.LIZLLL("DressResourceManager", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(str)) {
            observableJust = Observable.just(new C21097917aY(str, ResourceLoadErrorType.DressNotFound, "dress not found"));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
        } else {
            IDressModel dressModel = this.a.getDressModel(str, 0, "DressResourceManager: loadResourceInner");
            if (dressModel == null) {
                observableJust = Observable.just(new C21097917aY(str, ResourceLoadErrorType.DressNotFound, "dress not found"));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            } else {
                int dressType = dressModel.getDressType();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dress resource type: dressId=");
                sb2.append(str);
                sb2.append(", type=");
                sb2.append(dressType);
                C21223317um.LIZJ(4, "DressResourceManager", StringBuilderCache.release(sb2), null);
                Function3<DressResourceManager, String, IDressModel, Observable<AbstractC21098417ad<AbstractC21097717aW>>> function3 = this.e.get(Integer.valueOf(dressType));
                if (function3 == null || (observableJust = function3.invoke(this, str, dressModel)) == null) {
                    ResourceLoadErrorType resourceLoadErrorType = ResourceLoadErrorType.NoResourceToLoad;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("dress type ");
                    sb3.append(dressType);
                    sb3.append(" has no resource to load");
                    observableJust = Observable.just(new C21097917aY(str, resourceLoadErrorType, StringBuilderCache.release(sb3)));
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                }
            }
        }
        Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS4S1100100_43(loadTriggeredBy, str, jCurrentTimeMillis, 0), 67));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public DressResourceManager(C21062217Np dressRoomService, InterfaceC1636450sZs roomDataService, InterfaceC1641590siA roomMessageService) {
        Intrinsics.checkNotNullParameter(dressRoomService, "dressRoomService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = dressRoomService;
        this.b = roomDataService;
        this.c = roomMessageService;
        this.d = new CompositeDisposable();
        this.e = MapsKt__MapsKt.mapOf(TuplesKt.to(10, DressResourceManager$loaders$1.INSTANCE), TuplesKt.to(28, DressResourceManager$loaders$2.INSTANCE));
        this.f = new LinkedHashMap();
    }
}
