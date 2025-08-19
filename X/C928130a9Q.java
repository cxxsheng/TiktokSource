package X;

import Y.ACallableS409S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.util.LruCache;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928130a9Q implements InterfaceC928340a9l {
    public static final C928130a9Q LIZ = new C928130a9Q();
    public static final Map<AbstractC928140a9R, Map<String, Aweme>> LIZIZ = new LinkedHashMap();
    public static final Map<String, Aweme> LIZJ = new LinkedHashMap();
    public static final LruCache<String, Aweme> LIZLLL = new LruCache<>(30);
    public static final Map<String, Aweme> LJ = new LinkedHashMap();
    public static final LruCache<String, Aweme> LJFF = new LruCache<>(30);
    public static final Map<String, String> LJI = new LinkedHashMap();
    public static final List<String> LJII = new ArrayList();
    public static final LiveStateApi LJIIIIZZ;

    @Override // X.InterfaceC928340a9l
    public final Map<String, String> LJIIIIZZ() {
        return LJI;
    }

    @Override // X.InterfaceC928340a9l
    public final List<Aweme> LJFF() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LJ).values());
    }

    @Override // X.InterfaceC928340a9l
    public final List<Aweme> LJIIL() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LIZJ).values());
    }

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        LJIIIIZZ = (LiveStateApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(LiveStateApi.class);
    }

    public static String LJJI(AbstractC928140a9R abstractC928140a9R) {
        if (Intrinsics.areEqual(abstractC928140a9R, C928150a9S.LJFF)) {
            return "live_history_list";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC928140a9R.LIZ);
        sb.append("_scene_live_history_list");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC928340a9l
    public final void LIZLLL(Aweme aweme) {
        IRoom liveRoom;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            LIZJ.remove(String.valueOf(liveRoom.getId()));
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJIIIZ(Aweme aweme) {
        IRoom liveRoom;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            LJFF.put(String.valueOf(liveRoom.getId()), aweme);
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJIIJ(Aweme aweme) {
        IRoom liveRoom;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            LIZLLL.put(String.valueOf(liveRoom.getId()), aweme);
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJIIJJI(Aweme aweme) {
        IRoom liveRoom;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            LJ.remove(String.valueOf(liveRoom.getId()));
        }
    }

    public final void LJIJ(AbstractC928140a9R scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object linkedHashMap2 = linkedHashMap.get(scene);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(scene, linkedHashMap2);
        }
        ((Map) linkedHashMap2).clear();
    }

    public final boolean LJJIFFI(String str) {
        if (str != null && str.length() != 0 && LIZLLL.get(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJLI(AbstractC928140a9R abstractC928140a9R) {
        if (Intrinsics.areEqual(abstractC928140a9R, C928150a9S.LJFF)) {
            if (C225700nE.LIZ != 2 && !C675902de.LIZ) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(abstractC928140a9R, C928170a9U.LJFF) && !Intrinsics.areEqual(abstractC928140a9R, C928160a9T.LJFF)) {
            return false;
        }
        return C675902de.LIZ;
    }

    @Override // X.InterfaceC928340a9l
    public final void LIZJ(Aweme aweme) {
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            long roomId = liveRoom.getRoomId();
            if (roomId > 0) {
                LJI.put(String.valueOf(roomId), String.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJ(AbstractC928140a9R scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LJIJJLI(scene)) {
            if (ABManager.getInstance().getBooleanValue(true, "live_keva_when_open_opt", 31744, false)) {
                Task.callInBackground(new ACallableS409S0100000_22(scene, 13));
            } else {
                LJIJJ(scene);
            }
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJI(HashSet<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            if (str.length() > 0) {
                LJI.remove(str);
                ((ArrayList) LJII).add(str);
            }
        }
    }

    public final boolean LJIIZILJ(Aweme aweme) {
        long roomId;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = 0;
        }
        if (roomId <= 0) {
            return false;
        }
        if (!LJJIFFI(String.valueOf(roomId))) {
            if (!((ArrayList) LJII).contains(String.valueOf(roomId))) {
                return false;
            }
        }
        return true;
    }

    public static List LJIL(AbstractC928140a9R scene) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object linkedHashMap2 = linkedHashMap.get(scene);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(scene, linkedHashMap2);
        }
        Collection collectionValues = ((Map) linkedHashMap2).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            IRoom liveRoom = ((Aweme) it.next()).getLiveRoom();
            if (liveRoom != null && (lValueOf = Long.valueOf(liveRoom.getId())) != null) {
                arrayList.add(lValueOf);
            }
        }
        return arrayList;
    }

    public static Map LJJ(AbstractC928140a9R abstractC928140a9R) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", abstractC928140a9R.LIZJ), TuplesKt.to("enter_method", abstractC928140a9R.LIZLLL), TuplesKt.to("action_type", abstractC928140a9R.LJ));
        if (AppContextManager.INSTANCE.isHotsoon()) {
            if (abstractC928140a9R instanceof C928150a9S) {
                mapMutableMapOf.put("homepage_hot_scene", "recommend");
            } else {
                if (abstractC928140a9R instanceof C927460a8L) {
                    mapMutableMapOf.put("homepage_hot_scene", UGCMonitor.TYPE_VIDEO);
                    return mapMutableMapOf;
                }
                if (abstractC928140a9R instanceof C928170a9U) {
                    mapMutableMapOf.put("homepage_hot_scene", UGCMonitor.TYPE_VIDEO);
                    return mapMutableMapOf;
                }
            }
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC928340a9l
    public final void LIZIZ(AbstractC928140a9R scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LJIJJLI(scene)) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LJIL(scene), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            Keva.getRepo("live_history_repo").storeString(LJJI(scene), strJoinToString$default);
            LJIJ(scene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy: save ");
            sb.append(strJoinToString$default);
            sb.append(", from ");
            sb.append(scene.LIZ);
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJII(AbstractC928140a9R scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LJIJJLI(scene)) {
            if (Intrinsics.areEqual(scene, C928150a9S.LJFF)) {
                if (C172200eb.LIZ != 1 && !C675902de.LIZ) {
                    return;
                }
            } else if ((!Intrinsics.areEqual(scene, C928170a9U.LJFF) && !Intrinsics.areEqual(scene, C928160a9T.LJFF)) || !C675902de.LIZ) {
                return;
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LJIL(scene), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            Keva.getRepo("live_history_repo").storeString(LJJI(scene), strJoinToString$default);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop: save ");
            sb.append(strJoinToString$default);
            sb.append(", from ");
            sb.append(scene.LIZ);
            StringBuilderCache.release(sb);
        }
    }

    public final void LJIILL(Aweme aweme) {
        Long lValueOf;
        if (aweme == null) {
            return;
        }
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (strValueOf.length() == 0) {
            return;
        }
        if (strValueOf.length() != 0 && LJFF.get(strValueOf) != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoDistribute: ");
        sb.append(strValueOf);
        C1EWF.LIZIZ(4, "LiveHistoryComponent", StringBuilderCache.release(sb));
        LJ.put(strValueOf, aweme);
    }

    public final void LJIJJ(AbstractC928140a9R abstractC928140a9R) throws JSONException {
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_history_repo", 1).getString(LJJI(abstractC928140a9R), "");
        LIZ(abstractC928140a9R, string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_history_repo", 1).erase(LJJI(abstractC928140a9R));
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            Map mapLJJ = LJJ(abstractC928140a9R);
            mapLJJ.put("unwatched_room_id", string);
            mapLJJ.put("trigger_method", "quit");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_refresh_req_v2", (Map<String, String>) mapLJJ, "com.ss.android.ugc.aweme.live.LiveHistoryServiceImpl", "com.ss.android.ugc.aweme.live.LiveHistoryServiceImpl", "collectOnCreate", "(Lcom/ss/android/ugc/aweme/live/ILiveHistoryService$CollectScene;)V", "0");
        }
    }

    @Override // X.InterfaceC928340a9l
    public final void LJIILIIL(AbstractC928140a9R scene, String id) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(id, "id");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object linkedHashMap2 = linkedHashMap.get(scene);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(scene, linkedHashMap2);
        }
        ((Map) linkedHashMap2).remove(id);
    }

    public final void LJIILJJIL(AbstractC928140a9R scene, List<? extends Aweme> awemeList) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object linkedHashMap2 = linkedHashMap.get(scene);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(scene, linkedHashMap2);
        }
        Map map = (Map) linkedHashMap2;
        for (Aweme aweme : awemeList) {
            if (aweme.isLive() && aweme.getLiveRoom() != null) {
                IRoom liveRoom = aweme.getLiveRoom();
                Long lValueOf2 = null;
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                } else {
                    lValueOf = null;
                }
                map.put(String.valueOf(lValueOf), aweme);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add unread: ");
                IRoom liveRoom2 = aweme.getLiveRoom();
                if (liveRoom2 != null) {
                    lValueOf2 = Long.valueOf(liveRoom2.getId());
                }
                sb.append(lValueOf2);
                sb.append(", from ");
                sb.append(scene.LIZ);
                StringBuilderCache.release(sb);
            }
        }
    }

    public final void LJIILLIIL(Aweme aweme, String str) {
        Long lValueOf;
        if (aweme == null) {
            return;
        }
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (strValueOf.length() != 0 && !LJJIFFI(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("noStream: ");
            sb.append(strValueOf);
            sb.append("; reason: ");
            sb.append(str);
            C1EWF.LIZIZ(4, "LiveHistoryComponent", StringBuilderCache.release(sb));
            LIZJ.put(strValueOf, aweme);
        }
    }

    public final void LJIJI(AbstractC928140a9R scene, C0LN7 reason) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LJIL(scene), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        LIZ(scene, strJoinToString$default);
        if (strJoinToString$default.length() > 0) {
            Map mapLJJ = LJJ(scene);
            mapLJJ.put("unwatched_room_id", strJoinToString$default);
            mapLJJ.put("trigger_method", reason.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_refresh_req_v2", (Map<String, String>) mapLJJ, "com.ss.android.ugc.aweme.live.LiveHistoryServiceImpl", "com.ss.android.ugc.aweme.live.LiveHistoryServiceImpl", "collectAllUnreadLive", "(Lcom/ss/android/ugc/aweme/live/ILiveHistoryService$CollectScene;Lcom/ss/android/ugc/aweme/live/ILiveHistoryService$CollectReason;)V", "0");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collect unread: ");
            sb.append(strJoinToString$default);
            sb.append(", from ");
            sb.append(scene.LIZ);
            sb.append(", trigger ");
            sb.append(reason.LIZ);
            StringBuilderCache.release(sb);
        }
        LJIJ(scene);
    }

    @Override // X.InterfaceC928340a9l
    public final void LIZ(AbstractC928140a9R scene, String str) throws JSONException {
        Observable<Response<Object>> observableSubscribeOn;
        Observable<Response<Object>> observableObserveOn;
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel_id", scene.LIZIZ);
            jSONObject.put("req_from", "aweme_video_feed");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv621", "col1unrliv", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (str != null && str.length() != 0 && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
            Observable<Response<Object>> observableCollectUnreadRequest = LJIIIIZZ.collectUnreadRequest(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.LiveHistoryServiceImpl$collectUnreadLive$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second);
            if (observableCollectUnreadRequest != null && (observableSubscribeOn = observableCollectUnreadRequest.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(210), 228), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(211), 228));
            }
        }
    }
}
