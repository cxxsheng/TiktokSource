package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.locallife.live.api.Api;
import com.bytedance.locallife.live.goodsshelves.api.GetServerTimeInterceptor;
import com.bytedance.locallife.live.goodsshelves.api.LiveLocalLifeALogInterceptor;
import com.bytedance.locallife.live.model.AutoCollectCouponResponse;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340201GcJ {
    public static final Api LIZ = (Api) HostServiceUtilsKt.LJJIJLIJ().LIZJ(Api.class, "https://aweme.snssdk.com", CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new GetServerTimeInterceptor(), new LiveLocalLifeALogInterceptor()}));

    public static Single LIZJ(int i, String str, String str2, String str3) {
        Single<C02AL> singleObserveOn = LIZ.getShareCouponInfo(2, i, str, str2, str3, HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHARE)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "API.getShareCouponInfo(\n…dSchedulers.mainThread())");
        return singleObserveOn;
    }

    public static void LIZIZ(String uniqueKey, String str, long j, String str2, String str3, String str4, String str5, final Function1 onSuccess, final Function1 onFail) {
        String anchorId;
        String str6;
        Observable<String> observableObserveOn;
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        C2341281Ge3 value;
        C965450b7c c965450b7cLJ;
        C780290UcS c780290UcSLIZIZ;
        String strLIZ;
        Map<Integer, Map<String, String>> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Room roomLIZJ = C2340481Gcl.LIZJ(uniqueKey);
        if (roomLIZJ == null || (anchorId = roomLIZJ.getAnchorId()) == null) {
            anchorId = "";
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(uniqueKey);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (C2340471Gck.LIZJ(entry.getValue())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c965450b7cLJ = value.LJ()) != null && (c780290UcSLIZIZ = c965450b7cLJ.LIZIZ()) != null && (strLIZ = c780290UcSLIZIZ.LIZ()) != null) {
            linkedHashMap.put("traffic_level", strLIZ);
        }
        Map<String, String> mapLIZ = HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_EXPLAIN_CARD);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(uniqueKey);
        int iIntValue = 0;
        if (liveLocalLifeViewModelLIZ3 != null && liveLocalLifeViewModelLIZ3.l) {
            str6 = "/data/life/live/preview/pack_life_component/";
        } else {
            str6 = "/data/life/live/pack_life_component/";
        }
        Api api = LIZ;
        String enterFromMerge = liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge();
        String enterMethod = liveLocalLifeRoomInfoLIZLLL.getEnterMethod();
        String actionType = liveLocalLifeRoomInfoLIZLLL.getActionType();
        String saleChannel = liveLocalLifeRoomInfoLIZLLL.getSaleChannel();
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "guess_like_schema_type");
            if (num != null) {
                iIntValue = num.intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeGuessLikeSchemaExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Observable<String> observableSubscribeOn = api.getLifeComponentInfo(str6, str, j, str2, str3, str4, str5, anchorId, enterFromMerge, enterMethod, actionType, saleChannel, Integer.valueOf(iIntValue), linkedHashMap, mapLIZ).subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Consumer() { // from class: X.01bx
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    onSuccess.invoke(obj);
                }
            }, new Consumer() { // from class: X.01by
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    onFail.invoke(obj);
                }
            }, new Action() { // from class: X.1GcL
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
    }

    public static Single LIZ(String uniqueKey, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i) {
        String idStr;
        String str11 = str10;
        String str12 = str9;
        String str13 = str8;
        String str14 = str7;
        String str15 = str6;
        String str16 = str5;
        String str17 = str4;
        String str18 = str3;
        String str19 = str2;
        String ownerUserIdString = null;
        if ((i & 4) != 0) {
            str19 = null;
        }
        if ((i & 8) != 0) {
            str18 = null;
        }
        if ((i & 16) != 0) {
            str17 = null;
        }
        if ((i & 32) != 0) {
            str16 = null;
        }
        if ((i & 64) != 0) {
            str15 = null;
        }
        if ((i & 128) != 0) {
            str14 = null;
        }
        if ((i & 256) != 0) {
            str13 = null;
        }
        if ((i & 512) != 0) {
            str12 = null;
        }
        if ((i & 1024) != 0) {
            str11 = null;
        }
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Room roomLIZJ = C2340481Gcl.LIZJ(uniqueKey);
        Map<String, String> mapLIZ = HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_AUTO_DRAW);
        Api api = LIZ;
        if (roomLIZJ != null) {
            idStr = roomLIZJ.getIdStr();
            ownerUserIdString = roomLIZJ.getOwnerUserIdString();
        } else {
            idStr = null;
        }
        Single<AutoCollectCouponResponse> singleObserveOn = api.autoCollectCoupon(idStr, str, ownerUserIdString, str19, str18, str17, str16, str15, str14, str13, str12, str11, mapLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "API.autoCollectCoupon(cu…dSchedulers.mainThread())");
        return singleObserveOn;
    }
}
