package X;

import Y.AConsumerS294S0200000_51;
import Y.AConsumerS78S1200000_51;
import Y.AFunctionS482S0100000_51;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1GeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341361GeB implements InterfaceC2341261Ge1 {
    public LiveGoodsShelvesResponse LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final List<Disposable> LJIIIZ;

    @Override // X.InterfaceC2341261Ge1
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC2341261Ge1
    public final LiveGoodsShelvesResponse LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2341261Ge1
    public final String LJ() {
        return this.LJI;
    }

    public final boolean LJIIJ() {
        if (HostServiceUtilsKt.LJI().isLogin() && this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341261Ge1
    public final void onDestroy() {
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        C207611165u.LIZJ(this);
        LJI(null);
        this.LIZIZ = false;
        this.LJII = true;
        this.LIZLLL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LIZJ = 1000;
        C2322351Foc.LIZ("shelf_cache_clean", null);
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LIZLLL(String str) {
        this.LJI = str;
    }

    public final boolean LJIIL(String str) {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.ll1()) {
            return true;
        }
        return false;
    }

    public C2341361GeB(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZJ = 1000;
        this.LIZLLL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJII = true;
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LJI(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        long jElapsedRealtime;
        this.LIZ = liveGoodsShelvesResponse;
        if (liveGoodsShelvesResponse != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        this.LJ = jElapsedRealtime;
        if (liveGoodsShelvesResponse == null) {
            this.LJI = null;
        }
    }

    @Override // X.InterfaceC2341261Ge1
    public final boolean LJII(int i) {
        List<LiveGoodsShelvesCard> card_list;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZ;
        if (liveGoodsShelvesResponse == null || (card_list = liveGoodsShelvesResponse.getCard_list()) == null || card_list.isEmpty() || jElapsedRealtime - this.LJ > this.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2341261Ge1
    public final String LJIIIZ(int i) {
        List<LiveGoodsShelvesCard> card_list;
        if (LJII(1)) {
            return ProfileManager.VERSION;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZ;
        if (liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty() && jElapsedRealtime - this.LJ > this.LIZLLL) {
            return "3";
        }
        return "2";
    }

    @Subscribe
    public final void onReceiveWidgetRemoveEvent(C2340981GdZ event) {
        Object obj;
        Map map;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(event.LIZ);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        Map mapLIZIZ = HostServiceUtilsKt.LJJLIIIJ().LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("life_live_shelf_api_preload");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enable", String.valueOf(LJIIJ()));
            linkedHashMap.put("status", String.valueOf(LJII(1)));
            C2322351Foc.LIZ("shelf_cache_update_event", linkedHashMap);
            if (LJIIJ() && !LJII(1) && !LJIIL(event.LIZ)) {
                LJIIJJI("update", event.LIZ, null);
            }
        }
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LJIIIIZZ(C2341391GeE config) {
        int iIntValue;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Integer num;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LJ, "server")) {
            this.LIZIZ = config.LIZJ();
        }
        if (Intrinsics.areEqual(config.LJ, "virgo")) {
            this.LIZLLL = config.LIZ();
            this.LIZJ = config.LJ();
            return;
        }
        try {
            iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.man.cac15", "secon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_shelf_preload_strategy", 0, false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == -1) {
            this.LIZIZ = false;
        }
        if (config.LIZ() > 0) {
            this.LIZLLL = config.LIZ();
        }
        if (iIntValue == 0) {
            if (config.LJ() > 1000) {
                this.LIZJ = config.LJ();
            }
        } else if (iIntValue != -1) {
            this.LIZJ = iIntValue;
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZJ(config.LIZIZ());
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LIZ(String uniqueKey, Map map) {
        C2340891GdQ c2340891GdQKl1;
        String str;
        int iLIZ;
        C2340891GdQ c2340891GdQKl12;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable", String.valueOf(LJIIJ()));
        linkedHashMap.put("status", String.valueOf(LJII(1)));
        C2322351Foc.LIZ("shelf_cache_preload", linkedHashMap);
        if (LJIIJ() && !LJII(1) && !LJIIL(uniqueKey)) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && (c2340891GdQKl12 = liveLocalLifeViewModelLIZ.kl1()) != null && c2340891GdQKl12.LIZJ == null) {
                c2340891GdQKl12.LIZJ = Boolean.TRUE;
                c2340891GdQKl12.LIZLLL = SystemClock.elapsedRealtime();
            }
            int iLIZ2 = 0;
            if (this.LJII) {
                this.LJII = false;
                LJIIJJI("preload", uniqueKey, null);
            } else {
                LJIIJJI("update", uniqueKey, null);
            }
            if (map != null) {
                Object obj = map.get("rule_key");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    Object obj2 = map.get("random_time");
                    if (obj2 != null) {
                        iLIZ = C08HV.LIZ(obj2);
                    } else {
                        iLIZ = 1000;
                    }
                    Object obj3 = map.get("delay_time");
                    if (obj3 != null) {
                        iLIZ2 = C08HV.LIZ(obj3);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("random_time", String.valueOf(iLIZ2 + iLIZ));
                    linkedHashMap2.put("rule_key", str);
                    C1015280cPz.LIZJ("live_life_shelf_preload_strategy", linkedHashMap2);
                }
            }
            C207611165u.LIZIZ(this);
            return;
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 == null || (c2340891GdQKl1 = liveLocalLifeViewModelLIZ2.kl1()) == null) {
            return;
        }
        C2340891GdQ.LIZ(c2340891GdQKl1, HostServiceUtilsKt.LJI().isLogin(), this.LIZIZ, LJII(1));
    }

    public final void LJIIJJI(String str, final String str2, final C2335111GLy c2335111GLy) {
        final String string;
        String string2;
        long jNextLong;
        String enterFromMerge;
        String enterMethod;
        String actionType;
        String saleChannel;
        Map<String, String> map;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo2;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo3;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo4;
        C2340891GdQ c2340891GdQKl1;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long aggCardId;
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        C2341281Ge3 value;
        C2341301Ge5 c2341301Ge5LIZLLL;
        Long lLIZ;
        if (this.LJIIIIZZ) {
            return;
        }
        final Room roomLIZJ = C2340481Gcl.LIZJ(str2);
        boolean zIsLocationEnabled = LiveLifeSaaSUtil.LJFF().isLocationEnabled();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source_type", "0");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str2);
        String strMl1 = null;
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c2341301Ge5LIZLLL = value.LIZLLL()) != null && (lLIZ = c2341301Ge5LIZLLL.LIZ()) != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        if (roomLIZJ != null && (roomLifeGrouponInfo = roomLIZJ.lifeGrouponInfo) != null && (aggCardId = roomLifeGrouponInfo.getAggCardId()) != null) {
            string2 = aggCardId.toString();
        } else {
            string2 = null;
        }
        if ((((string == null || string.length() == 0) && (string = string2) == null) || string.length() == 0 || Intrinsics.areEqual(string, "null") || Intrinsics.areEqual(string, "0")) && !C5824028t.LIZ()) {
            return;
        }
        if (c2335111GLy != null) {
            jNextLong = c2335111GLy.LIZ;
        } else {
            jNextLong = Random.Default.nextLong(this.LIZJ);
        }
        if (liveLocalLifeViewModelLIZ != null && (c2340891GdQKl1 = liveLocalLifeViewModelLIZ.kl1()) != null && c2340891GdQKl1.LJ == null) {
            c2340891GdQKl1.LJ = Long.valueOf(jNextLong);
        }
        linkedHashMap.put("from", "2");
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(str2);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo4 = c2335111GLy.LIZIZ) == null || (enterFromMerge = liveLocalLifeRoomInfo4.getEnterFromMerge()) == null) {
            enterFromMerge = liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge();
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo3 = c2335111GLy.LIZIZ) == null || (enterMethod = liveLocalLifeRoomInfo3.getEnterMethod()) == null) {
            enterMethod = liveLocalLifeRoomInfoLIZLLL.getEnterMethod();
        }
        linkedHashMap.put("enter_method", enterMethod);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo2 = c2335111GLy.LIZIZ) == null || (actionType = liveLocalLifeRoomInfo2.getActionType()) == null) {
            actionType = liveLocalLifeRoomInfoLIZLLL.getActionType();
        }
        linkedHashMap.put("action_type", actionType);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo = c2335111GLy.LIZIZ) == null || (saleChannel = liveLocalLifeRoomInfo.getSaleChannel()) == null) {
            saleChannel = liveLocalLifeRoomInfoLIZLLL.getSaleChannel();
        }
        linkedHashMap.put("sale_channel", saleChannel);
        if (liveLocalLifeViewModelLIZ != null) {
            Map<Integer, Map<String, String>> map2 = liveLocalLifeViewModelLIZ.z;
            if (map2 != null && (map = map2.get(1)) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (C2340471Gck.LIZJ(entry.getValue())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                linkedHashMap.putAll(linkedHashMap2);
            }
            strMl1 = liveLocalLifeViewModelLIZ.ml1("2");
        }
        if (C2340471Gck.LIZJ(strMl1)) {
            linkedHashMap.put("traffic_level", strMl1);
        }
        final Map<String, String> mapLIZ = HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHELF);
        this.LJFF = SystemClock.elapsedRealtime();
        Single<Long> singleTimer = Single.timer(jNextLong, TimeUnit.MILLISECONDS);
        final int i = zIsLocationEnabled ? 1 : 0;
        Disposable disposableSubscribe = singleTimer.flatMap(new Function() { // from class: X.1GeC
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                String idStr;
                String ownerUserIdString;
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfo5;
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfo6;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!this.a.LJIIL(str2) && !this.a.LJII(1)) {
                    this.a.LJIIIIZZ = true;
                    GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
                    String str3 = string;
                    if (str3 == null) {
                        str3 = "0";
                    }
                    String strValueOf = String.valueOf(i);
                    C2335111GLy c2335111GLy2 = c2335111GLy;
                    if (c2335111GLy2 == null || (liveLocalLifeRoomInfo6 = c2335111GLy2.LIZIZ) == null || (idStr = liveLocalLifeRoomInfo6.getRoomId()) == null) {
                        Room room = roomLIZJ;
                        if (room != null) {
                            idStr = room.getIdStr();
                        } else {
                            idStr = null;
                        }
                    }
                    C2335111GLy c2335111GLy3 = c2335111GLy;
                    if (c2335111GLy3 == null || (liveLocalLifeRoomInfo5 = c2335111GLy3.LIZIZ) == null || (ownerUserIdString = liveLocalLifeRoomInfo5.getAnchorId()) == null) {
                        Room room2 = roomLIZJ;
                        if (room2 != null) {
                            ownerUserIdString = room2.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                    }
                    return companion.getLiveGoodsShelveListPrefetch(str3, strValueOf, idStr, ownerUserIdString, null, null, null, null, null, linkedHashMap, mapLIZ);
                }
                return Single.never();
            }
        }).map(new AFunctionS482S0100000_51(this, 8)).compose(new SingleTransformer() { // from class: X.1Gi1
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<LiveGoodsShelvesResponse> apply(Single<LiveGoodsShelvesResponse> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new Function() { // from class: X.1Ghy
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        LiveGoodsShelvesResponse res = (LiveGoodsShelvesResponse) obj;
                        Intrinsics.checkNotNullParameter(res, "res");
                        if (res.getStatus_code() != 0) {
                            return Single.error(new LiveLocalLifeApiException(res.getStatus_code(), res.getStatus_msg()));
                        }
                        return Single.just(res);
                    }
                });
            }
        }).retry(C2340331GcW.LIZ.LIZIZ().getTimes(), new Predicate() { // from class: X.1GeI
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int cronetInternalErrorCode;
                String str3;
                Throwable throwable = (Throwable) obj;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) throwable;
                    if (cronetIOException.getStatusCode() != 0) {
                        cronetInternalErrorCode = cronetIOException.getStatusCode();
                    } else {
                        cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
                    }
                    str3 = cronetIOException.url;
                    Intrinsics.checkNotNullExpressionValue(str3, "throwable.url");
                } else {
                    cronetInternalErrorCode = -1;
                    str3 = "/data/life/live/agg/card/detail/";
                }
                if (throwable instanceof NullPointerException) {
                    cronetInternalErrorCode = -2;
                }
                if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
                    C2340331GcW c2340331GcW = C2340331GcW.LIZ;
                    if (!c2340331GcW.LIZJ()) {
                        if (cronetInternalErrorCode >= 500 && !c2340331GcW.LIZJ()) {
                            c2340331GcW.LIZ();
                        }
                        linkedHashMap.put("from", ProfileManager.VERSION);
                        C2342261Gfd.LIZJ(cronetInternalErrorCode, str3, null, null, true);
                        return true;
                    }
                }
                C2342261Gfd.LIZJ(cronetInternalErrorCode, str3, null, null, false);
                this.a.LJIIIIZZ = false;
                return false;
            }
        }).subscribe(new AConsumerS78S1200000_51(this, str2, linkedHashMap, 2), new AConsumerS294S0200000_51(this, linkedHashMap, 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "@SuppressLint(\"CheckResu… }).addSelfToList()\n    }");
        ((ArrayList) this.LJIIIZ).add(disposableSubscribe);
    }

    public final void LJIILIIL(int i, String str, C1GSS c1gss, String str2) {
        if (this.LJFF > 0) {
            C2342261Gfd.LIZLLL(SystemClock.elapsedRealtime() - this.LJFF, "fail", i, str, false, c1gss.LIZ, "live_shelf_preload", str2, null, null, null, null, 3840);
            this.LJFF = 0L;
        }
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LJFF(long j, String uniqueKey, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = new LiveLocalLifeRoomInfo();
        liveLocalLifeRoomInfo.setRoomId(String.valueOf(j));
        liveLocalLifeRoomInfo.setAnchorId(anchorId);
        liveLocalLifeRoomInfo.setEnterFromMerge(enterFromMerge);
        liveLocalLifeRoomInfo.setEnterMethod(enterMethod);
        liveLocalLifeRoomInfo.setActionType(actionType);
        liveLocalLifeRoomInfo.setEnterLocalLifeLiveParams(enterLocalLifeParams);
        LJIIJJI("preload", uniqueKey, new C2335111GLy(liveLocalLifeRoomInfo));
    }
}
