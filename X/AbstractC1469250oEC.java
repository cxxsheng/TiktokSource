package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.ContextServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@ContextServiceImpl(audienceService = "com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService", liveAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService", previewAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService")
/* renamed from: X.0oEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1469250oEC extends AbstractC1465370o7w {
    private final void enterMiniAppShow() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_homepage_show", linkedHashMap, Room.class);
    }

    private final void previewMiniAppShow() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLog("livesdk_live_takepage_small_program_homepage_show", linkedHashMap, Room.class);
    }

    public final void reportMiniAppShow() {
        if (!getOpenPlatformContext().LJ()) {
            previewMiniAppShow();
        } else {
            enterMiniAppShow();
        }
    }

    private final String getCurrentAppId() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        String str;
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        if (abstractC1461890o2KLIZ == null || (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            return "";
        }
        return str;
    }

    private final String getCurrentAppName() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        String str;
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        if (abstractC1461890o2KLIZ == null || (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.b) == null) {
            return "";
        }
        return str;
    }

    public final void clickMiniAppMoreButton() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        addUserInfo(linkedHashMap);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_more_click", linkedHashMap, Room.class);
    }

    public final Map<String, String> getCoexistParams() {
        String strLIZIZ;
        Pair[] pairArr = new Pair[1];
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        if (shelfInfoLIZIZ != null) {
            strLIZIZ = shelfInfoLIZIZ.LIZIZ();
        } else {
            strLIZIZ = "";
        }
        pairArr[0] = TuplesKt.to("coexist_module", strLIZIZ);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final Map<String, String> getCommonParams() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id", getCurrentAppId()), TuplesKt.to("program_name", getCurrentAppName()), TuplesKt.to("program_type", "little_program"));
        C1469660oEr.LJ(getOpenPlatformContext().g, mapMutableMapOf);
        return mapMutableMapOf;
    }

    public final void miniAppMoreDialogShow() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        addUserInfo(linkedHashMap);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_more_panel_show", linkedHashMap, Room.class);
    }

    public final Map<String, String> getCommonEventParams() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHostContext iHostContext = (IHostContext) ServiceManager.LJIIJ(IHostContext.class);
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        LiveMode streamType = null;
        if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value2.a) != null) {
            str = shelfMicroAppInfo.a;
        } else {
            str = null;
        }
        if (iHostContext.isMpInSandboxMode(str)) {
            str2 = "sandbox";
        } else {
            str2 = "micro_app";
        }
        linkedHashMap.put("_param_for_special", str2);
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IInteractService iInteractService = (IInteractService) iServiceLJIIJ;
        int currentScene = iInteractService.getCurrentScene();
        if (currentScene != 8) {
            if (currentScene != 12) {
                str3 = "";
            } else {
                str3 = "party";
            }
        } else {
            str3 = "1v6";
        }
        linkedHashMap.put("live_category", str3);
        if (iInteractService.isAudienceLinkEngineOn()) {
            str4 = "guest";
        } else {
            str4 = "audience";
        }
        linkedHashMap.put("projection_user_type", str4);
        if (iInteractService.isMultiLive()) {
            str5 = "multi";
        } else {
            str5 = "single";
        }
        linkedHashMap.put("cast_scene", str5);
        if (iInteractService.isLinkEverCast()) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        linkedHashMap.put("is_screenprojection", str6);
        linkedHashMap.put("cast_biz_value", "applet");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            streamType = value.getStreamType();
        }
        linkedHashMap.put("live_type", C0C7G.LIZ(streamType));
        if (iInteractService.isLinkCasting()) {
            linkedHashMap.put("if_mp_live_projection", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1469250oEC(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    private final void addUserInfo(Map<String, String> map) {
        String str;
        if (getOpenPlatformContext().LIZLLL()) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        if (getOpenPlatformContext().LIZLLL()) {
            map.put("anchor_id", idString);
        } else {
            map.put("user_id", idString);
        }
    }

    public final void reportMiniAppClose(long j) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(j));
        addUserInfo(linkedHashMap);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLog("livesdk_small_program_close", linkedHashMap, Room.class);
    }
}
