package X;

import X.InterfaceC616802Lz;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.android.blender.base.core.basic.ApiConfigOption;
import com.bytedance.android.blender.base.core.network.prefetch.IECBlenderPrefetchApi;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.http.RequestContext;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EGN, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGN {
    public static final C1EGN LIZ = new C1EGN();

    public static RequestContext LIZ(Map map) {
        Object obj;
        long jLongValue;
        Long l = null;
        if (map != null) {
            obj = map.get(ApiConfigOption.CONFIG_TIME_OUT.getValue());
        } else {
            obj = null;
        }
        if (obj instanceof Long) {
            l = (Long) obj;
        }
        RequestContext requestContext = new RequestContext();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 3500;
        }
        requestContext.protect_timeout = jLongValue;
        return requestContext;
    }

    public static Observable LIZIZ(C1EGM config) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZLLL;
        if (Intrinsics.areEqual(str, "GET")) {
            RequestContext requestContextLIZ = LIZ(config.LJII);
            IECBlenderPrefetchApi iECBlenderPrefetchApi = (IECBlenderPrefetchApi) ECNetworkService.INSTANCE.create(config.LIZJ, IECBlenderPrefetchApi.class, new C1290950jac());
            String str2 = config.LIZJ;
            Map<String, String> mapEmptyMap = config.LJI;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Map<String, String> mapEmptyMap2 = config.LJFF;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            Observable observableObserveOn = iECBlenderPrefetchApi.blenderGetPrefetch(str2, mapEmptyMap, mapEmptyMap2, requestContextLIZ).subscribeOn(Schedulers.io()).map(new AFunctionS480S0100000_49(AFLambdaS408S0000000_49.get$arr$(3), 0)).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            return observableObserveOn;
        }
        if (Intrinsics.areEqual(str, "POST")) {
            String str3 = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request Start========== ");
            sb.append(config.LIZJ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            RequestContext requestContextLIZ2 = LIZ(config.LJII);
            IECBlenderPrefetchApi iECBlenderPrefetchApi2 = (IECBlenderPrefetchApi) ECNetworkService.INSTANCE.create(config.LIZJ, IECBlenderPrefetchApi.class, new C1290950jac());
            String str4 = config.LIZJ;
            Map<String, String> mapEmptyMap3 = config.LJI;
            if (mapEmptyMap3 == null) {
                mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
            }
            Map<String, String> mapEmptyMap4 = config.LJFF;
            if (mapEmptyMap4 == null) {
                mapEmptyMap4 = MapsKt__MapsKt.emptyMap();
            }
            Map<String, String> mapEmptyMap5 = config.LJ;
            if (mapEmptyMap5 == null) {
                mapEmptyMap5 = MapsKt__MapsKt.emptyMap();
            }
            JsonObject jsonObject = new JsonObject();
            if (mapEmptyMap5 != null && (setKeySet = mapEmptyMap5.keySet()) != null) {
                for (String str5 : setKeySet) {
                    jsonObject.addProperty(str5, mapEmptyMap5.get(str5));
                }
            }
            Observable observableObserveOn2 = iECBlenderPrefetchApi2.blenderPostPrefetch(str4, mapEmptyMap3, mapEmptyMap4, jsonObject, requestContextLIZ2).subscribeOn(Schedulers.io()).map(new AFunctionS480S0100000_49(AFLambdaS408S0000000_49.get$arr$(4), 0)).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
            return observableObserveOn2;
        }
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    public static void LIZJ(String params, final C1EGG callback) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://ecom.snssdk.com");
        sb.append("/instant/api/blender/get_dsl");
        String strRelease = StringBuilderCache.release(sb);
        try {
            Object objFromJson = new Gson().fromJson(params, new TypeToken<Map<String, ? extends String>>() { // from class: X.01iY
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            mapEmptyMap = (Map) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.ble3", "strtma", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][cast] stringToMap error", th);
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C901803Xp c901803Xp = new C901803Xp(strRelease, "GET", mapEmptyMap, 4);
        IECBlenderPrefetchApi iECBlenderPrefetchApi = (IECBlenderPrefetchApi) ECNetworkService.INSTANCE.create(c901803Xp.LIZ, IECBlenderPrefetchApi.class, new C1290950jac());
        String str = c901803Xp.LIZ;
        Map<String, String> mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        Map<String, String> mapEmptyMap3 = c901803Xp.LIZLLL;
        if (mapEmptyMap3 == null) {
            mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
        }
        iECBlenderPrefetchApi.blenderDslPrefetch(str, mapEmptyMap2, mapEmptyMap3, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new Function1<BlenderResponse, Unit>() { // from class: com.bytedance.android.blender.base.core.network.prefetch.ECBlenderPrefetch$handleGetDsl$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BlenderResponse blenderResponse) {
                BlenderResponse blenderResponse2 = blenderResponse;
                if (blenderResponse2.checkResValid()) {
                    InterfaceC616802Lz interfaceC616802Lz = callback;
                    Intrinsics.checkNotNull(blenderResponse2);
                    interfaceC616802Lz.LIZ(blenderResponse2);
                } else {
                    callback.onError(new Throwable(blenderResponse2.getMsg()));
                }
                return Unit.INSTANCE;
            }
        }, 3), new AConsumerS136S0100000_49((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.blender.base.core.network.prefetch.ECBlenderPrefetch$handleGetDsl$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                callback.onError(th2);
                return Unit.INSTANCE;
            }
        }, 3));
    }
}
