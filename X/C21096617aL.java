package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS232S0000000_19;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS279S0000000_43;
import Y.AObjectS27S1000000_43;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.android.live.profit.dress.IDressService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096617aL implements C07VH, IDressService {
    public final C21096817aN a = C21096817aN.LIZ;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final String LIZ() {
        this.a.getClass();
        return C21096817aN.LJIIIIZZ;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final void clearDressCache() {
        this.a.getClass();
        C21096817aN.LJIIIIZZ = "";
        C21096817aN.LJ.getClass();
        C21097217aR.LIZ.clear();
        C21097217aR.LIZIZ.clear();
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final void fetchAllDress(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a.getClass();
        DisposableKt.bind(C21096817aN.LIZ(roomId).subscribe(), C21096817aN.LIZIZ);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final void onRoomChanged(String roomId) {
        boolean z;
        Single singleJust;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a.getClass();
        if (C21096817aN.LJIIIIZZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C21096817aN.LJ.getClass();
            InterfaceC21097617aV interfaceC21097617aV = C21097217aR.LIZ;
            Single string = C21097217aR.LIZ.getString();
            Single string2 = C21097217aR.LIZIZ.getString();
            final AObjectS279S0000000_43 aObjectS279S0000000_43 = new AObjectS279S0000000_43(1);
            Single singleZip = Single.zip(string, string2, new BiFunction(aObjectS279S0000000_43) { // from class: X.17aQ
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aObjectS279S0000000_43, "function");
                    this.LIZ = aObjectS279S0000000_43;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleZip, "zip(source1, source2, mapper)");
            Single singleFlatMap = singleZip.flatMap(new AFunctionS232S0000000_19(1));
            Intrinsics.checkNotNullExpressionValue(singleFlatMap, "flatMap(...)");
            Single map = singleFlatMap.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(28), 19));
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            singleJust = map.subscribeOn(schedulerIo);
            Intrinsics.checkNotNullExpressionValue(singleJust, "subscribeOn(...)");
        } else {
            singleJust = Single.just(C21096817aN.LJIIIIZZ);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        }
        Single singleFlatMap2 = singleJust.flatMap(new AFunctionS475S0100000_43((Object) new AObjectS27S1000000_43(roomId, 0), 17));
        Scheduler schedulerIo2 = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
        DisposableKt.bind(singleFlatMap2.subscribeOn(schedulerIo2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(25), 95), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(26), 96)), C21096817aN.LIZIZ);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final void fetchDressById(String id, String roomId, InterfaceC21096517aK interfaceC21096517aK) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a.getClass();
        C21096817aN.LIZIZ(id, roomId, interfaceC21096517aK);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final IDressModel getDressModel(String dressId, int i, String function) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(function, "function");
        IDressModelWrapper dressModelRaw = getDressModelRaw(dressId, i, function);
        if (dressModelRaw != null) {
            return dressModelRaw.getDecoded();
        }
        return null;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final IDressModelWrapper getDressModelRaw(String dressId, int i, String function) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(function, "function");
        this.a.getClass();
        C21096917aO c21096917aO = C21096817aN.LIZLLL;
        c21096917aO.getClass();
        IDressModelWrapper iDressModelWrapper = (IDressModelWrapper) ((LinkedHashMap) c21096917aO.LIZ).get(dressId);
        if (iDressModelWrapper == null) {
            C21096217aH.LIZ.LJIIIZ(i, LIZ(), dressId, function);
            return iDressModelWrapper;
        }
        C21096217aH.LIZ.LJIIJ(i, LIZ(), dressId, function);
        return iDressModelWrapper;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService, X.InterfaceC670420QBh
    public final <T extends C0PWU> T getDressData(String str, int i, String function) {
        Intrinsics.checkNotNullParameter(function, "function");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get dress data: dressId=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        C21223317um.LIZLLL("DressServiceImpl", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            this.a.getClass();
            if (C21096817aN.LIZLLL(i, str) != null) {
                C21096217aH.LIZ.LJIIJ(i, LIZ(), str, function);
            } else {
                C21096217aH.LIZ.LJIIIZ(i, LIZ(), str, function);
            }
            this.a.getClass();
            return (T) C21096817aN.LIZLLL(i, str);
        }
        return null;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService, X.InterfaceC670420QBh
    public final <T extends C0PWU> T getDressData(String str, int i, long j, String function, InterfaceC21096517aK callback) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return (T) getDressData(str, i, String.valueOf(j), function, callback);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressService
    public final <T extends C0PWU> T getDressData(String str, int i, String roomId, String function, InterfaceC21096517aK callback) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get dress data with callback: dressId=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        C21223317um.LIZLLL("DressServiceImpl", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            this.a.getClass();
            T t2 = (T) C21096817aN.LIZLLL(i, str);
            if (t2 != null) {
                C21096217aH.LIZ.LJIIJ(i, LIZ(), str, function);
                return t2;
            }
            C21096217aH.LIZ.LJIIIZ(i, LIZ(), str, function);
            C21096817aN c21096817aN = this.a;
            roomId.toString();
            c21096817aN.getClass();
            C21096817aN.LIZIZ(str, roomId, callback);
            return t2;
        }
        return null;
    }
}
