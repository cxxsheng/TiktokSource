package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.C04YG;
import X.C0ISZ;
import X.C12M5;
import X.C1430760nE7;
import X.C1458540nwv;
import X.C1461020o0v;
import X.C1462070o2c;
import X.C1462550o3O;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1464300o6D;
import X.C1464450o6S;
import X.C1465030o7O;
import X.C1465090o7U;
import X.C1465100o7V;
import X.C1465310o7q;
import X.C1465760o8Z;
import X.C1465920o8p;
import X.C1465930o8q;
import X.C1475840oOp;
import X.C1486650ogG;
import X.C1929407aL;
import X.C1951107dq;
import X.C21080117Um;
import X.C2359291HGy;
import X.C2526409oR;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465420o81;
import X.InterfaceC1616790s4A;
import X.InterfaceC1636390sZm;
import X.InterfaceC639450Ovs;
import X.InterfaceC644650PAe;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.h5.LinkMicGameApi;
import com.bytedance.android.live.broadcastgame.network.BroadcastGameApi;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.message.AnchorGameMessageChannel;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.opengame.openapi.AnchorOpenApiImpl;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.OpenGameLocalUsageRecord;
import com.bytedance.android.livesdk.config.OpenGameLocalUsageRecordKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorPluginRuntime extends OpenApiSupportPluginRuntime {
    public final InterfaceC639450Ovs u;
    public AnchorGameMessageChannel v;
    public long w;
    public String x;
    public long y;
    public long z;

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1466590o9u
    public final void launch() {
        super.launch();
        this.z = System.currentTimeMillis();
    }

    public final boolean LJIJJLI() {
        C1463530o4y c1463530o4yLJIILL;
        C1464280o6B c1464280o6BLIZ;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.isTalkRoomLoaded() && (c1463530o4yLJIILL = LJIILL()) != null && (c1464280o6BLIZ = c1463530o4yLJIILL.LIZ()) != null && c1464280o6BLIZ.LJI() == 4) {
            return true;
        }
        return false;
    }

    public final void LJIL() {
        List arrayList;
        String strRelease;
        Map<String, String> mapMapOf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        String secUid;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        C1465310o7q.LJFF("AnchorPluginRuntime", "real start, init anchor open api");
        LJIILLIIL().LJFF(new AnchorOpenApiImpl(LJIIZILJ(), LJIJI(), (CloudExecutor) this.q.getValue()));
        super.start();
        Long lValueOf = null;
        ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logGameStartupResult(0, LJIILL(), null);
        AnchorGameMessageChannel anchorGameMessageChannel = this.v;
        if (anchorGameMessageChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageChannel");
            anchorGameMessageChannel = null;
        }
        anchorGameMessageChannel.getClass();
        InteractGameLocalStatusUtils.LIZJ("open_conn_id", String.valueOf(anchorGameMessageChannel.LJIIIZ.LIZ));
        C1465930o8q c1465930o8q = anchorGameMessageChannel.LJIIL;
        String appId = anchorGameMessageChannel.LIZLLL;
        long j = anchorGameMessageChannel.LJIIIZ.LIZ;
        c1465930o8q.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        c1465930o8q.LIZ = appId;
        c1465930o8q.LIZIZ = Long.valueOf(j);
        String appId2 = LJIILJJIL().LIZIZ;
        Intrinsics.checkNotNullParameter(appId2, "appId");
        InteractGameLocalStatusUtils.LIZJ(Constants.APP_ID, appId2);
        InteractGameLocalStatusUtils.LIZJ("open_app_status", String.valueOf(1L));
        C1464280o6B c1464280o6BLIZ = LJIILL().LIZ();
        if (c1464280o6BLIZ != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            String str = "";
            if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (owner = value.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            if (secUid.length() > 0) {
                PluginProperty<HashMap<String, List<OpenGameLocalUsageRecord>>> pluginProperty = LivePluginProperties.LIVE_OPEN_GAME_LOCAL_USAGE_RECORD_LIST;
                List<OpenGameLocalUsageRecord> arrayList2 = pluginProperty.LIZ().get(secUid);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                String strLIZIZ = c1464280o6BLIZ.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                String strLIZJ = c1464280o6BLIZ.LIZJ();
                if (strLIZJ != null) {
                    str = strLIZJ;
                }
                OpenGameLocalUsageRecordKt.record(arrayList2, new OpenGameLocalUsageRecord(strLIZIZ, str));
                HashMap<String, List<OpenGameLocalUsageRecord>> mapLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
                mapLIZ.put(secUid, arrayList2);
                HashMap<String, List<OpenGameLocalUsageRecord>> mapLIZ2 = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(mapLIZ2, "getValue(...)");
                mapLIZ2.put(secUid, arrayList2);
            }
        }
        String id = LJIILL().LJ();
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1462970o44LIZ.x.LIZ(c1462970o44LIZ, C1462970o44.Q[7])) == null || (arrayList = (List) interfaceC1162304Zu2.getValue()) == null) {
            arrayList = new ArrayList();
        }
        Intrinsics.checkNotNullParameter(id, "id");
        if (arrayList.contains(id)) {
            arrayList.remove(id);
        }
        arrayList.add(0, id);
        C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
        if (c1462970o44LIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ2.x.LIZ(c1462970o44LIZ2, C1462970o44.Q[7])) != null) {
            interfaceC1162304Zu.setValue(arrayList);
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
        C1463530o4y c1463530o4yLJIILL = LJIILL();
        if (c1463530o4yLJIILL == null) {
            mapMapOf = MapsKt__MapsKt.emptyMap();
        } else {
            Pair[] pairArr = new Pair[5];
            C1464280o6B c1464280o6BLIZ2 = c1463530o4yLJIILL.LIZ();
            if (c1464280o6BLIZ2 != null) {
                lValueOf = Long.valueOf(c1464280o6BLIZ2.LJIILL());
            }
            pairArr[0] = TuplesKt.to("game_id", String.valueOf(lValueOf));
            pairArr[1] = TuplesKt.to("game_name", c1463530o4yLJIILL.b);
            C1461020o0v c1461020o0v = InteractID.Companion;
            int i = c1463530o4yLJIILL.a;
            c1461020o0v.getClass();
            if (i == InteractID.EffectGame.getValue()) {
                strRelease = "effect_game";
            } else if (i == InteractID.OpenGame.getValue()) {
                strRelease = "mini_plugin";
            } else if (i == InteractID.Zhufen.getValue()) {
                strRelease = "lynx_game";
            } else if (i == InteractID.SonicMiniGame.getValue()) {
                strRelease = "sonic_game";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unnamed id ");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            }
            pairArr[2] = TuplesKt.to("game_type", strRelease);
            pairArr[3] = TuplesKt.to("game_status", "gaming");
            pairArr[4] = TuplesKt.to("active", ProfileManager.VERSION);
            mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        }
        iPerformanceManager.onModuleStart("game_platform", mapMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0135  */
    @Override // X.AbstractC1465400o7z, X.InterfaceC1466590o9u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.runtime.AnchorPluginRuntime.start():void");
    }

    @Override // X.AbstractC1465400o7z, X.InterfaceC1465010o7M
    public final void LJIIL() {
        Boolean value;
        boolean z;
        boolean z2;
        Long lValueOf;
        String strLIZIZ;
        Object obj;
        Object obj2;
        String value2;
        String value3;
        String str;
        int iLJI;
        String strLIZIZ2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl1;
        String value4;
        InterfaceC1162204Zt<String> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        super.LJIIL();
        if (LJIILL().LIZ() != null) {
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            Long lValueOf2 = null;
            if (c1462970o44LIZ != null && (interfaceC1162204ZtMl1 = c1462970o44LIZ.ml1()) != null) {
                value = interfaceC1162204ZtMl1.getValue();
            } else {
                value = null;
            }
            C1463530o4y gameItem = LJIILL();
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zAreEqual = Intrinsics.areEqual(value, Boolean.TRUE);
            Intrinsics.checkNotNullParameter(gameItem, "gameItem");
            Pair[] pairArr = new Pair[15];
            pairArr[0] = TuplesKt.to("game_name", gameItem.b);
            C1464280o6B c1464280o6BLIZ = gameItem.LIZ();
            if (c1464280o6BLIZ != null) {
                lValueOf = Long.valueOf(c1464280o6BLIZ.LJIILL());
            } else {
                lValueOf = null;
            }
            pairArr[1] = TuplesKt.to("game_id", String.valueOf(lValueOf));
            C1464280o6B c1464280o6BLIZ2 = gameItem.LIZ();
            if (c1464280o6BLIZ2 != null) {
                strLIZIZ = c1464280o6BLIZ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            pairArr[2] = TuplesKt.to("game_app_id", String.valueOf(strLIZIZ));
            pairArr[3] = TuplesKt.to("game_type", String.valueOf(gameItem.a));
            pairArr[4] = TuplesKt.to("status", "first_start");
            String str2 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[5] = TuplesKt.to("is_pk", obj);
            if (!z2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[6] = TuplesKt.to("is_linked", obj2);
            C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
            if (c1462970o44LIZ2 == null || (interfaceC1162204ZtJl1 = c1462970o44LIZ2.jl1()) == null || (value2 = interfaceC1162204ZtJl1.getValue()) == null) {
                value2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr[7] = TuplesKt.to("source_type", value2);
            pairArr[8] = TuplesKt.to("user_type", "anchor");
            pairArr[9] = TuplesKt.to("if_started_by_anchor", ProfileManager.VERSION);
            pairArr[10] = TuplesKt.to("if_in_collection", "0");
            C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
            if (c1462970o44LIZ3 == null || (interfaceC1162204ZtIl1 = c1462970o44LIZ3.il1()) == null || (value3 = interfaceC1162204ZtIl1.getValue()) == null) {
                value3 = "all_used";
            }
            pairArr[11] = TuplesKt.to("click_position", value3);
            if (zAreEqual) {
                str = "on";
            } else {
                str = "off";
            }
            pairArr[12] = TuplesKt.to("ad_status", str);
            pairArr[13] = TuplesKt.to("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
            C1464280o6B c1464280o6BLIZ3 = gameItem.LIZ();
            if (c1464280o6BLIZ3 != null) {
                iLJI = c1464280o6BLIZ3.LJI();
            } else {
                iLJI = 0;
            }
            pairArr[14] = TuplesKt.to("game_category", C1462550o3O.LIZIZ(iLJI));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C1462970o44 c1462970o44LIZ4 = C1929407aL.LIZ();
            if (c1462970o44LIZ4 != null && (interfaceC1162704ZyKl1 = c1462970o44LIZ4.kl1()) != null && (value4 = interfaceC1162704ZyKl1.getValue()) != null) {
                mapMutableMapOf.put("activity_name", value4);
            }
            mapMutableMapOf.put("room_live_type", String.valueOf(C1951107dq.LIZ()));
            C1462970o44 c1462970o44LIZ5 = C1929407aL.LIZ();
            if (c1462970o44LIZ5 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ5.C.LIZ(c1462970o44LIZ5, C1462970o44.Q[12])) != null) {
                interfaceC1162304Zu.setValue(mapMutableMapOf.get("source"));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_start", mapMutableMapOf, Room.class, C274780Aj3.class);
            String str3 = LJIILL().b;
            C1464280o6B c1464280o6BLIZ4 = LJIILL().LIZ();
            if (c1464280o6BLIZ4 != null && (strLIZIZ2 = c1464280o6BLIZ4.LIZIZ()) != null) {
                str2 = strLIZIZ2;
            }
            C1464280o6B c1464280o6BLIZ5 = LJIILL().LIZ();
            if (c1464280o6BLIZ5 != null) {
                lValueOf2 = Long.valueOf(c1464280o6BLIZ5.LJIILL());
            }
            C1462070o2c.LJIIIIZZ(1, str3, System.currentTimeMillis() - this.z, str2, String.valueOf(lValueOf2), ((BootInfoService) LJIIZILJ().getService(BootInfoService.class)).LJ());
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1466590o9u
    public final void stop() {
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        Boolean value;
        boolean z2;
        boolean z3;
        Long lValueOf;
        String strLIZIZ3;
        Object obj;
        Object obj2;
        String value2;
        String value3;
        Object obj3;
        int iLJI;
        boolean z4;
        boolean z5;
        long jCurrentTimeMillis;
        Long lValueOf2;
        String strLIZIZ4;
        Object obj4;
        String strValueOf;
        String value4;
        String value5;
        Object value6;
        int iLJI2;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl1;
        String value7;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<String> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl1;
        InterfaceC1162704Zy<String> interfaceC1162704ZyKl12;
        String value8;
        InterfaceC1162204Zt<String> interfaceC1162204ZtIl12;
        InterfaceC1162204Zt<String> interfaceC1162204ZtJl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AQl1;
        super.stop();
        ((C1465760o8Z) LJIJI()).LJFF();
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1616790s4AQl1 = c1462970o44LIZ.ql1()) != null) {
            interfaceC1616790s4AQl1.LIZ(Boolean.FALSE);
        }
        C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
        if (c1462970o44LIZ2 != null && (interfaceC1162704ZyEl1 = c1462970o44LIZ2.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(C1465100o7V.LIZ);
        }
        ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logGameStop(0, LJIILL(), false);
        AnchorGameMessageChannel anchorGameMessageChannel = this.v;
        if (anchorGameMessageChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageChannel");
            anchorGameMessageChannel = null;
        }
        anchorGameMessageChannel.getClass();
        C1465920o8p c1465920o8p = new C1465920o8p(anchorGameMessageChannel.LIZLLL, anchorGameMessageChannel.LJFF, anchorGameMessageChannel.LJIIIZ.LIZIZ.getAndIncrement(), anchorGameMessageChannel.LJIIIZ.LIZ);
        InteractGameLocalStatusUtils.LIZJ("open_app_status", String.valueOf(0L));
        String str = this.s;
        if (str == null) {
            str = "anchor_close";
        }
        ((BootInfoService) LJIIZILJ().getService(BootInfoService.class)).LJ();
        if (this.w != 0) {
            C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
            if (c1462970o44LIZ3 != null && (interfaceC1162204ZtMl1 = c1462970o44LIZ3.ml1()) != null) {
                value = interfaceC1162204ZtMl1.getValue();
            } else {
                value = null;
            }
            C1463530o4y gameItem = LJIILL();
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            long j = this.y;
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(value, bool);
            Intrinsics.checkNotNullParameter(gameItem, "gameItem");
            Pair[] pairArr = new Pair[17];
            pairArr[0] = TuplesKt.to("game_name", gameItem.b);
            C1464280o6B c1464280o6BLIZ = gameItem.LIZ();
            if (c1464280o6BLIZ != null) {
                lValueOf = Long.valueOf(c1464280o6BLIZ.LJIILL());
            } else {
                lValueOf = null;
            }
            pairArr[1] = TuplesKt.to("game_id", String.valueOf(lValueOf));
            C1464280o6B c1464280o6BLIZ2 = gameItem.LIZ();
            if (c1464280o6BLIZ2 != null) {
                strLIZIZ3 = c1464280o6BLIZ2.LIZIZ();
            } else {
                strLIZIZ3 = null;
            }
            pairArr[2] = TuplesKt.to("game_app_id", String.valueOf(strLIZIZ3));
            pairArr[3] = TuplesKt.to("game_type", String.valueOf(gameItem.a));
            pairArr[4] = TuplesKt.to("end_type", "abnormal");
            pairArr[5] = TuplesKt.to("status", "play_end");
            String str2 = ProfileManager.VERSION;
            if (!z2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[6] = TuplesKt.to("is_pk", obj);
            if (!z3) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[7] = TuplesKt.to("is_linked", obj2);
            pairArr[8] = TuplesKt.to("user_type", "anchor");
            C1462970o44 c1462970o44LIZ4 = C1929407aL.LIZ();
            if (c1462970o44LIZ4 == null || (interfaceC1162204ZtJl12 = c1462970o44LIZ4.jl1()) == null || (value2 = interfaceC1162204ZtJl12.getValue()) == null) {
                value2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr[9] = TuplesKt.to("source_type", value2);
            C1462970o44 c1462970o44LIZ5 = C1929407aL.LIZ();
            if (c1462970o44LIZ5 == null || (interfaceC1162204ZtIl12 = c1462970o44LIZ5.il1()) == null || (value3 = interfaceC1162204ZtIl12.getValue()) == null) {
                value3 = "all_used";
            }
            pairArr[10] = TuplesKt.to("click_position", value3);
            pairArr[11] = TuplesKt.to("play_id", String.valueOf(j));
            pairArr[12] = TuplesKt.to("if_started_by_anchor", ProfileManager.VERSION);
            pairArr[13] = TuplesKt.to("if_in_collection", "0");
            String str3 = "on";
            if (zAreEqual) {
                obj3 = "on";
            } else {
                obj3 = "on";
                str3 = "off";
            }
            pairArr[14] = TuplesKt.to("ad_status", str3);
            pairArr[15] = TuplesKt.to("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
            C1464280o6B c1464280o6BLIZ3 = gameItem.LIZ();
            if (c1464280o6BLIZ3 != null) {
                iLJI = c1464280o6BLIZ3.LJI();
            } else {
                iLJI = 0;
            }
            pairArr[16] = TuplesKt.to("game_category", C1462550o3O.LIZIZ(iLJI));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.put("miniplugin_live_scene_type", String.valueOf(C1951107dq.LIZ()));
            mapMutableMapOf.put("stop_reason", str);
            C1462970o44 c1462970o44LIZ6 = C1929407aL.LIZ();
            if (c1462970o44LIZ6 != null && (interfaceC1162704ZyKl12 = c1462970o44LIZ6.kl1()) != null && (value8 = interfaceC1162704ZyKl12.getValue()) != null) {
                mapMutableMapOf.put("activity_name", value8);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_end", mapMutableMapOf, Room.class, C274780Aj3.class);
            C1463530o4y gameItem2 = LJIILL();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.w;
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            long j2 = this.y;
            Long lLIZLLL = LJIILLIIL().LIZLLL();
            if (lLIZLLL != null) {
                jCurrentTimeMillis = lLIZLLL.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - this.w;
            }
            boolean zAreEqual2 = Intrinsics.areEqual(value, bool);
            Intrinsics.checkNotNullParameter(gameItem2, "gameItem");
            Pair[] pairArr2 = new Pair[15];
            long j3 = 0;
            if (jCurrentTimeMillis2 >= 0) {
                j3 = jCurrentTimeMillis2;
            }
            pairArr2[0] = TuplesKt.to("duration", String.valueOf(j3));
            pairArr2[1] = TuplesKt.to("game_name", gameItem2.b);
            C1464280o6B c1464280o6BLIZ4 = gameItem2.LIZ();
            if (c1464280o6BLIZ4 != null) {
                lValueOf2 = Long.valueOf(c1464280o6BLIZ4.LJIILL());
            } else {
                lValueOf2 = null;
            }
            pairArr2[2] = TuplesKt.to("game_id", String.valueOf(lValueOf2));
            C1464280o6B c1464280o6BLIZ5 = gameItem2.LIZ();
            if (c1464280o6BLIZ5 != null) {
                strLIZIZ4 = c1464280o6BLIZ5.LIZIZ();
            } else {
                strLIZIZ4 = null;
            }
            pairArr2[3] = TuplesKt.to("game_app_id", String.valueOf(strLIZIZ4));
            pairArr2[4] = TuplesKt.to("game_type", String.valueOf(gameItem2.a));
            if (!z4) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            pairArr2[5] = TuplesKt.to("is_pk", obj4);
            if (!z5) {
                str2 = "0";
            }
            pairArr2[6] = TuplesKt.to("is_linked", str2);
            pairArr2[7] = TuplesKt.to("user_type", "anchor");
            if (jCurrentTimeMillis == 0) {
                strValueOf = String.valueOf(jCurrentTimeMillis2);
            } else {
                strValueOf = String.valueOf(jCurrentTimeMillis);
            }
            pairArr2[8] = TuplesKt.to("valid_duration", strValueOf);
            C1462970o44 c1462970o44LIZ7 = C1929407aL.LIZ();
            if (c1462970o44LIZ7 == null || (interfaceC1162204ZtJl1 = c1462970o44LIZ7.jl1()) == null || (value4 = interfaceC1162204ZtJl1.getValue()) == null) {
                value4 = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr2[9] = TuplesKt.to("source_type", value4);
            C1462970o44 c1462970o44LIZ8 = C1929407aL.LIZ();
            if (c1462970o44LIZ8 == null || (interfaceC1162204ZtIl1 = c1462970o44LIZ8.il1()) == null || (value5 = interfaceC1162204ZtIl1.getValue()) == null) {
                value5 = "all_used";
            }
            pairArr2[10] = TuplesKt.to("click_position", value5);
            pairArr2[11] = TuplesKt.to("play_id", String.valueOf(j2));
            if (!zAreEqual2) {
                obj3 = "off";
            }
            pairArr2[12] = TuplesKt.to("ad_status", obj3);
            C1462970o44 c1462970o44LIZ9 = C1929407aL.LIZ();
            if (c1462970o44LIZ9 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ9.C.LIZ(c1462970o44LIZ9, C1462970o44.Q[12])) == null || (value6 = interfaceC1162304Zu.getValue()) == null) {
                value6 = "unknown";
            }
            pairArr2[13] = TuplesKt.to("source", value6);
            C1464280o6B c1464280o6BLIZ6 = gameItem2.LIZ();
            if (c1464280o6BLIZ6 != null) {
                iLJI2 = c1464280o6BLIZ6.LJI();
            } else {
                iLJI2 = 0;
            }
            pairArr2[14] = TuplesKt.to("game_category", C1462550o3O.LIZIZ(iLJI2));
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            mapMutableMapOf2.put("stop_reason", str);
            C1462970o44 c1462970o44LIZ10 = C1929407aL.LIZ();
            if (c1462970o44LIZ10 != null && (interfaceC1162704ZyKl1 = c1462970o44LIZ10.kl1()) != null && (value7 = interfaceC1162704ZyKl1.getValue()) != null) {
                mapMutableMapOf2.put("activity_name", value7);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_game_duration", mapMutableMapOf2, Room.class, C274780Aj3.class);
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.live.broadcastgame.opengame.runtime.AnchorPluginRuntime$stop$notifyStop$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLJIILL = 0;
                if (this.a.y != 0) {
                    BroadcastGameApi broadcastGameApi = (BroadcastGameApi) LiveClient.get().getService(BroadcastGameApi.class);
                    C1464280o6B c1464280o6BLIZ7 = this.a.LJIILL().LIZ();
                    if (c1464280o6BLIZ7 != null) {
                        jLJIILL = c1464280o6BLIZ7.LJIILL();
                    }
                    AnchorPluginRuntime anchorPluginRuntime = this.a;
                    broadcastGameApi.notifyServerGameStop(jLJIILL, anchorPluginRuntime.d, anchorPluginRuntime.y, "", false, 1, anchorPluginRuntime.w).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this.a, 622), 287), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this.a, 623), 287));
                }
            }
        };
        if (this.x.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
            String str4 = this.x;
            C1464280o6B c1464280o6BLIZ7 = LJIILL().LIZ();
            if (c1464280o6BLIZ7 == null || (strLIZIZ = c1464280o6BLIZ7.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            long j4 = this.d;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1465920o8p.LIZ());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Observable<C1430760nE7<C1475840oOp, OpenPlatformRespExtra>> observableSendAppStop = anchorGameNetApi.sendAppStop(str4, strLIZIZ, j4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "");
            C21080117Um c21080117UmLIZLLL = RxUtil.LIZLLL(3);
            Intrinsics.checkNotNullExpressionValue(c21080117UmLIZLLL, "rxRetryHelper(...)");
            RxCompatKt.LIZJ(observableSendAppStop, c21080117UmLIZLLL).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(runnable, 621), 287), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(63), 287));
            if (LJIJJLI()) {
                LinkMicGameApi linkMicGameApi = (LinkMicGameApi) LiveClient.get().getService(LinkMicGameApi.class);
                long j5 = this.d;
                C1464280o6B c1464280o6BLIZ8 = LJIILL().LIZ();
                if (c1464280o6BLIZ8 == null || (strLIZIZ2 = c1464280o6BLIZ8.LIZIZ()) == null) {
                    strLIZIZ2 = null;
                }
                RxUtilKt.LJFF(linkMicGameApi.stopGame(j5, strLIZIZ2, "danmu")).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(116), 287), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(117), 287));
            }
        }
        this.x = "";
        this.w = 0L;
        InteractGameLocalStatusUtils.LIZ();
        if (C1464450o6S.LIZ.getValue().booleanValue()) {
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).notifyLowPriorityDownloadTask(Boolean.TRUE);
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("game_platform");
        AnchorGameMessageChannel anchorGameMessageChannel2 = this.v;
        if (anchorGameMessageChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageChannel");
            anchorGameMessageChannel2 = null;
        }
        anchorGameMessageChannel2.LIZIZ();
    }

    @Override // X.AbstractC1465400o7z
    public final PluginContext LJIILIIL(Map<String, ? extends Object> params) {
        String strLIZIZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC639450Ovs interfaceC639450Ovs = this.u;
        C1465030o7O c1465030o7O = this.n;
        C1464280o6B c1464280o6BLIZ = LJIILL().LIZ();
        String str = "";
        if (c1464280o6BLIZ == null || (strLIZIZ = c1464280o6BLIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        C1464280o6B c1464280o6BLIZ2 = LJIILL().LIZ();
        if (c1464280o6BLIZ2 != null && (strLIZJ = c1464280o6BLIZ2.LIZJ()) != null) {
            str = strLIZJ;
        }
        this.v = new AnchorGameMessageChannel(interfaceC639450Ovs, c1465030o7O, strLIZIZ, str, this.d, LJIILL().LIZ(), this);
        Context context = this.b;
        DataCenter dataCenter = this.c;
        InterfaceC1465150o7a interfaceC1465150o7a = this.f;
        AnchorGameMessageChannel anchorGameMessageChannel = this.v;
        if (anchorGameMessageChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageChannel");
            anchorGameMessageChannel = null;
        }
        return new PluginContext(context, dataCenter, interfaceC1465150o7a, this, anchorGameMessageChannel, LJIILJJIL(), params, this.e, false, this.u);
    }

    @Override // X.AbstractC1465400o7z, X.InterfaceC1466590o9u
    public final void fail(String error) {
        String strLIZIZ;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(error, "error");
        super.fail(error);
        String str = LJIILL().b;
        C1464280o6B c1464280o6BLIZ = LJIILL().LIZ();
        if (c1464280o6BLIZ == null || (strLIZIZ = c1464280o6BLIZ.LIZIZ()) == null) {
            strLIZIZ = "0";
        }
        C1464280o6B c1464280o6BLIZ2 = LJIILL().LIZ();
        if (c1464280o6BLIZ2 != null) {
            lValueOf = Long.valueOf(c1464280o6BLIZ2.LJIILL());
        } else {
            lValueOf = null;
        }
        C1462070o2c.LJIIIIZZ(0, str, System.currentTimeMillis() - this.z, strLIZIZ, String.valueOf(lValueOf), ((BootInfoService) LJIIZILJ().getService(BootInfoService.class)).LJ());
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1465460o85
    public final void onDownloadProgress(String str, int i) {
        InterfaceC1465420o81 interfaceC1465420o81 = this.k;
        if (interfaceC1465420o81 != null) {
            interfaceC1465420o81.onDownloadProgress(str, i);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1465460o85
    public final void LJIIJ(File file, String str) {
        super.LJIIJ(file, str);
        InterfaceC1465420o81 interfaceC1465420o81 = this.k;
        if (interfaceC1465420o81 != null) {
            interfaceC1465420o81.LJIIJ(file, str);
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final void LJIIIIZZ(final String schema, final PluginType pluginType, final Map<String, ? extends Object> params, final boolean z, InterfaceC1465420o81 interfaceC1465420o81) {
        C1463530o4y c1463530o4y;
        InterfaceC644650PAe linkMicGameTraceUtils;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        Intrinsics.checkNotNullParameter(params, "params");
        this.k = interfaceC1465420o81;
        Object obj = params.get("game");
        if (obj instanceof C1463530o4y) {
            c1463530o4y = (C1463530o4y) obj;
            if (c1463530o4y != null && c1463530o4y.LIZ() != null) {
                if (C1464450o6S.LIZ.getValue().booleanValue()) {
                    ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).notifyLowPriorityDownloadTask(Boolean.FALSE);
                }
                Intrinsics.checkNotNullParameter(c1463530o4y, "<set-?>");
                this.j = c1463530o4y;
                final C1464280o6B c1464280o6BLIZ = LJIILL().LIZ();
                if (c1464280o6BLIZ != null) {
                    if (TextUtils.isEmpty(c1464280o6BLIZ.LIZIZ())) {
                        if (interfaceC1465420o81 != null) {
                            interfaceC1465420o81.onStartFailed("appid is null");
                            return;
                        }
                        return;
                    }
                    if (LJIJJLI()) {
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        int i = 1;
                        if (iInteractService != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gameId: ");
                            sb.append(c1464280o6BLIZ.LIZIZ());
                            sb.append(", gameName: ");
                            sb.append(c1464280o6BLIZ.LJIILLIIL());
                            linkMicGameTraceUtils.LIZ(0, "start_game_start_api", StringBuilderCache.release(sb), true);
                        }
                        C1464300o6D c1464300o6DLJIILIIL = c1464280o6BLIZ.LJIILIIL();
                        if (c1464300o6DLJIILIIL == null || c1464300o6DLJIILIIL.LIZIZ() == null) {
                            i = 0;
                        }
                        Intrinsics.checkNotNull(RxUtilKt.LJFF(((LinkMicGameApi) LiveClient.get().getService(LinkMicGameApi.class)).startgame(this.d, c1464280o6BLIZ.LIZIZ(), "danmu", 0, i)).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C12M5<C2526409oR>, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.runtime.AnchorPluginRuntime$startPlugin$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C12M5<C2526409oR> c12m5) {
                                InterfaceC644650PAe linkMicGameTraceUtils2;
                                C12M5<C2526409oR> c12m52 = c12m5;
                                C1465310o7q.LJFF("AnchorPluginRuntime", "on game_start success");
                                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService2 != null && (linkMicGameTraceUtils2 = iInteractService2.getLinkMicGameTraceUtils()) != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("logId: ");
                                    sb2.append(c12m52.logId);
                                    sb2.append(", response: ");
                                    sb2.append(c12m52.LIZJ);
                                    linkMicGameTraceUtils2.LIZ(0, "game_start_api", StringBuilderCache.release(sb2), true);
                                }
                                RxBus.LIZJ().LIZ(new C0ISZ(c12m52.LIZJ.b));
                                AnchorPluginRuntime anchorPluginRuntime = this.this$0;
                                long jLJIILL = c1464280o6BLIZ.LJIILL();
                                String strLIZIZ = c1464280o6BLIZ.LIZIZ();
                                String strLIZJ = c1464280o6BLIZ.LIZJ();
                                if (strLIZJ == null) {
                                    strLIZJ = "";
                                }
                                anchorPluginRuntime.LJIJJ(jLJIILL, strLIZIZ, strLIZJ, schema, pluginType, params, z);
                                return Unit.INSTANCE;
                            }
                        }, 287), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, interfaceC1465420o81, 69), 287)));
                        return;
                    }
                    long jLJIILL = c1464280o6BLIZ.LJIILL();
                    String strLIZIZ = c1464280o6BLIZ.LIZIZ();
                    String strLIZJ = c1464280o6BLIZ.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    LJIJJ(jLJIILL, strLIZIZ, strLIZJ, schema, pluginType, params, z);
                    return;
                }
                return;
            }
        } else {
            c1463530o4y = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("anchor open ");
        sb2.append(schema);
        sb2.append(" fail: ");
        sb2.append(c1463530o4y);
        C1465310o7q.LJI(StringBuilderCache.release(sb2), "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPluginRuntime(Context context, DataCenter dataCenter, long j, InterfaceC639450Ovs liveStream, C1465030o7O gameIMManager, InterfaceC1465150o7a interfaceC1465150o7a) {
        super(context, dataCenter, j, true, interfaceC1465150o7a, gameIMManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        this.u = liveStream;
        this.x = "";
    }
}
