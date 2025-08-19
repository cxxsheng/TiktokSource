package X;

import Y.AConsumerS0S0200200_22;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS184S0000000_22;
import Y.AConsumerS1S0300200_22;
import Y.AConsumerS2S0100100_5;
import Y.AConsumerS71S0101000_6;
import Y.AConsumerS72S0101000_22;
import Y.AConsumerS94S0100000_6;
import Y.AConsumerS99S0100000_12;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomManager;
import com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi;
import com.bytedance.android.livesdk.config.LIVE_CHUNK_BACKEND_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM;
import com.bytedance.android.livesdk.config.LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.android.livesdkapi.util.RxP4SchedulerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Zyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921520Zyl implements IRoomManager {
    public static final C921520Zyl a = new C921520Zyl();

    public C921520Zyl() {
        C1423605ax.LIZIZ().isLogin();
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Observable<C941030aUE<Object>> finishRoomAbnormal() {
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).finishRoomAbnormal();
    }

    public static String LJFF(String str) {
        Map<String, String> map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null) {
            return "";
        }
        return map.get(str);
    }

    public static boolean LJI(Room room) {
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (episodeMod = episodeExtraInfo.episodeMod) != null && episodeMod.episodeStage == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Observable<C941030aUE<Room>> fetchRoom(HashMap<String, String> map) {
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).fetchRoom(map);
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void finishRoomAbnormal(Handler handler) {
        Observable<C941030aUE<Object>> observableFinishRoomAbnormal = finishRoomAbnormal();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableFinishRoomAbnormal.compose(new C945080aal()).subscribe(new AConsumerS99S0100000_12(handler, 118), new AConsumerS94S0100000_6(handler, 436));
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Observable<C941030aUE<Map<String, Room>>> getMultipleRoomInfo(long[] jArr) {
        StringBuilder sb = new StringBuilder();
        if (jArr != null) {
            for (int i = 0; i < jArr.length; i++) {
                sb.append(jArr[i]);
                if (jArr.length - 1 != i) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        Observable<C941030aUE<Map<String, Room>>> multipleRoomInfo = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).getMultipleRoomInfo(sb.toString());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return multipleRoomInfo.compose(new C945080aal());
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Observable<C941030aUE<Room>> infoByScene(long j, String str) {
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).getRoomInfoByScene(j, str);
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Disposable enterRoomInfo(Handler handler, long j) {
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).enterRoomInfo(j, true).compose(RxP4SchedulerHelper.rxP4SchedulerHelper()).subscribe(new AConsumerS2S0100100_5(System.currentTimeMillis(), handler, 0), new AConsumerS184S0000000_22(13));
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Disposable enterRoomInfo(long j, Function1<Object, Unit> function1) {
        ALogger.i("EnterRoomInfo", "[preEnterRoom] getEnterInfo start");
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).enterRoomInfo(j, true).compose(RxP4SchedulerHelper.rxP4SchedulerHelper()).subscribe(new AConsumerS2S0100100_5(System.currentTimeMillis(), function1, 1), new AConsumerS184S0000000_22(14));
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void createRoom(Handler handler, HashMap<String, String> map, int i) {
        Observable<C1449230nhu<Room>> observableCreateRoom = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).createRoom(map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCreateRoom.compose(new C945080aal()).subscribe(new AConsumerS72S0101000_22(handler, i, 0), new AConsumerS71S0101000_6(handler, i, 2));
    }

    public static Map LJ(String str, String str2, String str3, Bundle bundle) {
        String str4;
        String string;
        if (C1423605ax.LIZIZ().isLogin()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        if (bundle != null && bundle.getString("live_distribution_scene") != null) {
            string = bundle.getString("live_distribution_scene");
        } else {
            string = null;
        }
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("enter_source", str2);
        generateApiMap.putIfNotNull("enter_type", str);
        generateApiMap.putIfNotNull("is_login", str4);
        generateApiMap.putIfNotNull("live_reason", str3);
        generateApiMap.putIfNotNull("live_distribution_scene", string);
        return generateApiMap.getMap();
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void leaveRoom(Handler handler, long j, DataCenter dataCenter, boolean z) {
        Room room;
        boolean zBooleanValue;
        HashMap<String, String> map = new HashMap<>();
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null && LJI(room)) {
            C1718006hL.E.getClass();
            C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
            if (c1718006hLLIZ != null) {
                zBooleanValue = c1718006hLLIZ.Zk1().getValue().booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (z && zBooleanValue) {
                map.put("leave_frame_time", GeckoXAdapter.INVALID_BUCKET_ID);
            } else {
                long jLongValue = room.startTime;
                if (C0ZN6.LIZ(dataCenter) != null) {
                    jLongValue += C0ZN6.LIZ(dataCenter).longValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jLongValue);
                sb.append("");
                map.put("leave_frame_time", StringBuilderCache.release(sb));
            }
        }
        Observable<C941030aUE<Object>> observableLeaveRoom = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).leaveRoom(j, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableLeaveRoom.compose(new C945080aal());
        AConsumerS184S0000000_22 aConsumerS184S0000000_22 = RxUtil.LIZJ;
        Consumer<? super Throwable> consumer = RxUtil.LIZIZ;
        observableCompose.subscribe(aConsumerS184S0000000_22, consumer);
        if (((Boolean) dataCenter.get("data_audience_pre_linkmic_waiting", (String) Boolean.FALSE)).booleanValue()) {
            ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApplyCancel(j).compose(new C945080aal()).subscribe(aConsumerS184S0000000_22, consumer);
        }
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void getRoomStats(Handler handler, boolean z, long j, String str, int i) {
        getRoomStats(handler, z, j, 3, i);
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void getRoomStats(Handler handler, final boolean z, final long j, final int i, int i2) {
        C2285241EQd.LIZIZ().LIZ(handler, new Callable() { // from class: X.0Zym
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C941030aUE<Room> c941030aUEBody = ((RoomManagementRetrofitApi) LiveClient.get().getService(RoomManagementRetrofitApi.class)).getRoomStats(z, j, i).execute().body();
                R r = c941030aUEBody.extra;
                if (r != 0) {
                    c941030aUEBody.data.nowTime = r.now / 1000;
                }
                return c941030aUEBody.data;
            }
        }, i2);
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final Observable<C1430760nE7<Room, Extra>> enterRoom(long j, String str, String str2, String str3, String str4) {
        long j2;
        String strRelease = str4;
        if ("draw".equals(str2) && "live_detail-hourly_rank".equals(strRelease)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("common_label_list", str3);
        generateApiMap.putIfNotNull("enter_source", strRelease);
        generateApiMap.putIfNotNull("request_id", str);
        generateApiMap.putIfNotNull("enter_type", str2);
        HashMap<String, String> map = generateApiMap.getMap();
        if (C1423605ax.LIZIZ().isLogin()) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        return LIZJ(j, j2, 0L, 0L, map, "0");
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void getRoomStats(Handler handler, final boolean z, final long j, final int i, final int i2, int i3) {
        C2285241EQd.LIZIZ().LIZ(handler, new Callable() { // from class: X.0Zyn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C941030aUE<Room> c941030aUEBody = ((RoomManagementRetrofitApi) LiveClient.get().getService(RoomManagementRetrofitApi.class)).getRoomStats(z, j, i, i2).execute().body();
                R r = c941030aUEBody.extra;
                if (r != 0) {
                    c941030aUEBody.data.nowTime = r.now / 1000;
                }
                return c941030aUEBody.data;
            }
        }, i3);
    }

    public static Observable LIZJ(long j, long j2, long j3, long j4, HashMap map, String str) {
        String anchorIdentity;
        if (!LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM.INSTANCE.getValue().booleanValue() && map != null) {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter instanceof IMiddlewarePageFilter) && (anchorIdentity = ((IMiddlewarePageFilter) filter).getAnchorIdentity()) != null) {
                map.put("traffic_tags", anchorIdentity);
            }
        }
        if (LIVE_ENTER_ROOM_REQUEST_RETROFIT_OPT.INSTANCE.getValue().booleanValue()) {
            return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getServiceV2(RoomManagementRetrofitApi.class)).enterRoom(j, 1L, j2, j3, j4, map, str, "enable", "enable");
        }
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).enterRoom(j, 1L, j2, j3, j4, map, str, "enable", "enable");
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void sendPlayingPing(final Handler handler, long j, long j2, boolean z, final int i, DataCenter dataCenter) {
        Room room;
        HashMap<String, String> map = new HashMap<>();
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null && LJI(room)) {
            long jLongValue = room.startTime;
            if (C0ZN6.LIZ(dataCenter) != null) {
                jLongValue += C0ZN6.LIZ(dataCenter).longValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue);
            sb.append("");
            map.put("frame_time", StringBuilderCache.release(sb));
        }
        Observable<C941030aUE<PingResult>> observableSendPlayingPing = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).sendPlayingPing(j, z ? 1 : 0, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((C1631590sS2) observableSendPlayingPing.compose(new C945080aal()).as(new C923850a2W())).LJI(1L).subscribe(new Consumer() { // from class: X.0AbW
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Handler handler2 = handler;
                int i2 = i;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (handler2 != null) {
                    Message messageObtainMessage = handler2.obtainMessage(i2);
                    messageObtainMessage.obj = c1430760nE7.data;
                    handler2.sendMessage(messageObtainMessage);
                }
            }
        }, new AConsumerS71S0101000_6(handler, i, 3));
    }

    public final Disposable LIZIZ(long j, String str, String str2, String str3, String str4, Bundle bundle, Function2<Object, Integer, Unit> function2) {
        String str5;
        String string;
        String str6;
        if (C1423605ax.LIZIZ().isLogin()) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        if (bundle != null && bundle.getString("live_distribution_scene") != null) {
            string = bundle.getString("live_distribution_scene");
        } else {
            string = null;
        }
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("enter_source", str2);
        generateApiMap.putIfNotNull("enter_type", str);
        generateApiMap.putIfNotNull("is_login", str5);
        generateApiMap.putIfNotNull("live_reason", str3);
        generateApiMap.putIfNotNull("live_distribution_scene", string);
        HashMap<String, String> map = generateApiMap.getMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = new HashMap();
        if (!LIVE_CHUNK_BACKEND_ENABLE.INSTANCE.getValue().booleanValue()) {
            return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).backendRoom(j, str4, map).compose(RxP4SchedulerHelper.rxP4SchedulerHelper()).subscribe(new AConsumerS0S0200200_22(jCurrentTimeMillis, map2, j, function2, 1), new AConsumerS109S0100000_22(function2, 267));
        }
        if (C442650HHg.LIZIZ()) {
            str6 = "1.0";
        } else {
            str6 = "enable";
        }
        return ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).backendRoomV2(str6, j, str4, map).compose(RxP4SchedulerHelper.rxP4SchedulerHelper()).subscribe(new AConsumerS1S0300200_22(this, jCurrentTimeMillis, function2, map2, j, 1), new AConsumerS109S0100000_22(function2, 268));
    }

    @Override // com.bytedance.android.live.room.IRoomManager
    public final void createRoom(Handler handler, String str, String str2, LiveMode liveMode, int i, long j, boolean z, int i2, int i3, int i4) {
        String strValueOf;
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull(MiPushMessage.KEY_TITLE, str);
        generateApiMap.putIfNotNull("cover_uri", str2);
        String strValueOf2 = "";
        if (j == 0) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(j);
        }
        generateApiMap.putIfNotNull("game", strValueOf);
        if (i != -1) {
            strValueOf2 = String.valueOf(i);
        }
        generateApiMap.putIfNotNull("tags", strValueOf2);
        HashMap<String, String> map = generateApiMap.getMap();
        map.put("live_agreement", String.valueOf(i3));
        if (liveMode == LiveMode.AUDIO) {
            map.put("live_audio", String.valueOf(1));
        } else if (liveMode == LiveMode.THIRD_PARTY) {
            map.put("third_party", String.valueOf(1));
        } else if (liveMode == LiveMode.SCREEN_RECORD) {
            map.put("screen_shot", String.valueOf(1));
            map.put("orientation", String.valueOf(i4));
        }
        if (z) {
            map.put("has_commerce_goods", String.valueOf(true));
        }
        Observable<C1449230nhu<Room>> observableCreateRoom = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).createRoom(map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCreateRoom.compose(new C945080aal()).subscribe(new AConsumerS72S0101000_22(handler, i2, 1), new AConsumerS71S0101000_6(handler, i2, 4));
    }
}
