package X;

import Y.AActionS116S1100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS471S0100000_39;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS2S0101100_39;
import Y.AObjectS65S1100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.dress.IDressListResponse;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* renamed from: X.17aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096817aN {
    public static long LJFF;
    public static long LJI;
    public static final C21096817aN LIZ = new C21096817aN();
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();
    public static final C21097317aS LIZJ = new Object() { // from class: X.17aS
    };
    public static final C21096917aO LIZLLL = new C21096917aO();
    public static final C21097517aU LJ = new Object() { // from class: X.17aU
    };
    public static final Set<String> LJII = new LinkedHashSet();
    public static String LJIIIIZZ = "";

    /* JADX WARN: Type inference failed for: r10v1, types: [X.12iQ] */
    public static Single LIZ(String roomId) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > 1500) {
            C21097317aS c21097317aS = LIZJ;
            String version = LJIIIIZZ;
            c21097317aS.getClass();
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("version", version);
            c1635670sYc.LIZ("room_id", roomId);
            Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/dress/list/", TypesJVMKt.getJavaType(Reflection.typeOf(IDressListResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Observable observableRetryWhen = observableObserveOn.retryWhen(new AFunctionS471S0100000_39((Object) new AObjectS2S0101100_39(3, new Object() { // from class: X.12iQ
            }, 1000L, 0), 20));
            Intrinsics.checkNotNullExpressionValue(observableRetryWhen, "retryWhen(...)");
            Single singleDoOnError = observableRetryWhen.map(new AFunctionS475S0100000_43((Object) new Function1() { // from class: X.17aM
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws Throwable {
                    long j = jCurrentTimeMillis2;
                    long j2 = jCurrentTimeMillis;
                    ExtraResponse resp = (ExtraResponse) obj;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    C21096217aH c21096217aH = C21096217aH.LIZ;
                    String localVersion = C21096817aN.LJIIIIZZ;
                    String version2 = ((IDressListResponse) resp.LIZJ).getVersion();
                    String str = "";
                    if (version2 == null) {
                        version2 = "";
                    }
                    Intrinsics.checkNotNullParameter(localVersion, "localVersion");
                    c21096217aH.getClass();
                    JSONObject jSONObjectLIZ = C21096217aH.LIZ(null, null, true);
                    JSONObject jSONObjectLIZLLL = C21096217aH.LIZLLL(Long.valueOf(jCurrentTimeMillis3));
                    JSONObject jSONObject = new JSONObject();
                    C21096217aH.LJIIL("room_id", C21096217aH.LJ(), jSONObject);
                    C21096217aH.LJIIL("local_version", localVersion, jSONObject);
                    C21096217aH.LJIIL("remote_version", version2, jSONObject);
                    C21096217aH.LJI("ttlive_dress_list_status_all", jSONObjectLIZ, jSONObjectLIZLLL, jSONObject);
                    List<IDressModelWrapper> dressList = ((IDressListResponse) resp.LIZJ).getDressList();
                    if (!dressList.isEmpty()) {
                        String version3 = ((IDressListResponse) resp.LIZJ).getVersion();
                        if (version3 != null) {
                            str = version3;
                        }
                        C21096817aN.LJIIIIZZ = str;
                        C21096817aN.LIZLLL.LIZ(dressList);
                        C21097517aU c21097517aU = C21096817aN.LJ;
                        String version4 = C21096817aN.LJIIIIZZ;
                        c21097517aU.getClass();
                        Intrinsics.checkNotNullParameter(version4, "version");
                        InterfaceC21097617aV interfaceC21097617aV = C21097217aR.LIZ;
                        Completable completableMerge = Completable.merge(List_jvmAndroidSharedKt.kmpListOf(C21097217aR.LIZ.clear(), C21097217aR.LIZIZ.clear()));
                        Intrinsics.checkNotNullExpressionValue(completableMerge, "merge(sources)");
                        completableMerge.subscribe(new AActionS116S1100000_43(dressList, version4, 0));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Fetch all dress succeed. size=");
                        sb.append(dressList.size());
                        sb.append(", version=");
                        sb.append(C21096817aN.LJIIIIZZ);
                        C21223317um.LIZJ(4, "DressRepository", StringBuilderCache.release(sb), null);
                    } else {
                        C21223317um.LIZJ(4, "DressRepository", "Fetch all dress succeed with no update", null);
                    }
                    C21096817aN.LJFF = j2;
                    return C21096817aN.LJIIIIZZ;
                }
            }, 18)).firstOrError().doOnError(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(27), 97));
            Scheduler schedulerIo2 = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
            Single singleSubscribeOn = singleDoOnError.subscribeOn(schedulerIo2);
            Intrinsics.checkNotNull(singleSubscribeOn);
            return singleSubscribeOn;
        }
        Single singleJust = Single.just(LJIIIIZZ);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        return singleJust;
    }

    public static C0PWU LIZLLL(int i, String dressId) {
        C0PWU c0pwu;
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        C21096917aO c21096917aO = LIZLLL;
        c21096917aO.getClass();
        Map map = (Map) ((LinkedHashMap) c21096917aO.LIZJ).get(Integer.valueOf(i));
        if (map != null) {
            c0pwu = (C0PWU) map.get(dressId);
        } else {
            c0pwu = null;
        }
        if (!(c0pwu instanceof C0PWU)) {
            return null;
        }
        return c0pwu;
    }

    public static void LIZIZ(String dressId, String roomId, InterfaceC21096517aK interfaceC21096517aK) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJI > 1500) {
            LIZJ(dressId, roomId, interfaceC21096517aK);
            LJI = jCurrentTimeMillis;
            Set<String> set = LJII;
            set.clear();
            set.add(dressId);
            return;
        }
        Set<String> set2 = LJII;
        if (set2.contains(dressId)) {
            return;
        }
        LIZJ(dressId, roomId, interfaceC21096517aK);
        set2.add(dressId);
    }

    public static void LIZJ(String dressId, String roomId, InterfaceC21096517aK interfaceC21096517aK) {
        LIZJ.getClass();
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", roomId);
        c1635670sYc.LIZ("dress_id", dressId);
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/dress/list/", TypesJVMKt.getJavaType(Reflection.typeOf(IDressListResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Single singleSingleOrError = observableSubscribeOn.observeOn(schedulerMainThread).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        DisposableKt.bind(singleSingleOrError.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(interfaceC21096517aK, dressId, 0), 98), new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(interfaceC21096517aK, dressId, 1), 94)), LIZIZ);
    }
}
