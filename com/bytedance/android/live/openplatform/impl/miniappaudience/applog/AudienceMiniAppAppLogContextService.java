package com.bytedance.android.live.openplatform.impl.miniappaudience.applog;

import X.AbstractC1461890o2K;
import X.AbstractC1469250oEC;
import X.C04YG;
import X.C0C7G;
import X.C1461940o2P;
import X.C1469650oEq;
import X.C1469660oEr;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1469860oFB;
import X.C1469960oFL;
import X.C1469990oFO;
import X.C1470590oGM;
import X.C23532093v;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C902530ZMa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.ExplainCardAnimType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceMiniAppAppLogContextService extends AbstractC1469250oEC {
    private final Map<String, String> getConnectionPanelLogParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("location", "connection_panel");
        linkedHashMap.put("enter_position", "connection_panel");
        return linkedHashMap;
    }

    private final Map<String, String> getShelfInfoParams() {
        int size;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        linkedHashMap.put("shelf_card_num", String.valueOf(size));
        return linkedHashMap;
    }

    private final Map<String, String> getLiveCastParams() {
        String str;
        String str2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IInteractService iInteractService = (IInteractService) iServiceLJIIJ;
        if (iInteractService.isMultiLive()) {
            str = "multi";
        } else {
            str = "single";
        }
        if (iInteractService.isLinkEverCast()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("cast_scene", str);
        linkedHashMap.put("is_screenprojection", str2);
        linkedHashMap.put("cast_biz_value", "applet");
        LiveMode streamType = null;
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

    public final void reportMpLivePopupCardClose() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getExplainCardLogParams("other"));
        linkedHashMap.putAll(getLogParams());
        linkedHashMap.putAll(getAdLogParams());
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getLiveCastParams());
        linkedHashMap.putAll(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "card")));
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_popup_card_close", false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void reportSnowFlakeAnimShow() {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("entrance_form", "live");
        getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
        if (SnowToolbarContextService.LJIIJJI()) {
            str2 = "live_shelf_card";
        } else {
            str2 = "live_link";
        }
        linkedHashMap.put("enter_position", str2);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_special_effects_show", false, linkedHashMap, Room.class);
    }

    private final Map<String, String> getAdLogParams() {
        boolean z;
        boolean z2;
        boolean z3;
        String strOptString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String adId = LiveAdLog.inst().getAdId();
        Intrinsics.checkNotNull(adId);
        boolean z4 = true;
        if (adId.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (!z) {
            adId = null;
        }
        if (adId != null) {
            linkedHashMap.put("aid", adId);
            linkedHashMap.put("ad_id", adId);
        }
        String creativeId = LiveAdLog.inst().getCreativeId();
        Intrinsics.checkNotNull(creativeId);
        if (creativeId.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            creativeId = null;
        }
        if (creativeId != null) {
            linkedHashMap.put("cid", creativeId);
        }
        String logExtra = LiveAdLog.inst().getLogExtra();
        Intrinsics.checkNotNull(logExtra);
        if (logExtra.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            str = logExtra;
        }
        if (str != null) {
            linkedHashMap.put("log_extra", str);
        }
        try {
            strOptString = new JSONObject(LiveAdLog.inst().getLogExtra()).optString("clickid");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.app1.aud45", "gadlp", "org/json/JSONException", ProfileManager.VERSION);
            strOptString = "";
        }
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() <= 0) {
            z4 = false;
        }
        if (z4) {
            linkedHashMap.put("clickid", strOptString);
        }
        return linkedHashMap;
    }

    private final Map<String, String> getLogParams() {
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        String str5;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHostContext iHostContext = (IHostContext) ServiceManager.LJIIJ(IHostContext.class);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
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
        linkedHashMap.put(Scene.SCENE_SERVICE, LaunchParamConstant$Scene.LIZIZ);
        AbstractC1461890o2K.d.getClass();
        String str6 = "coexist_live";
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            obj = "coexist_live";
        } else {
            obj = "live";
        }
        linkedHashMap.put("launch_from", obj);
        if (!C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str6 = "live";
        }
        linkedHashMap.put("entrance_form", str6);
        if (C1469960oFL.LIZ(C1461940o2P.LIZIZ()) != null) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("is_explaining", str3);
        linkedHashMap.putAll(getCoexistParams());
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            if (currentScene != 8) {
                if (currentScene != 12) {
                    str4 = "";
                } else {
                    str4 = "party";
                }
            } else {
                str4 = "1v6";
            }
            linkedHashMap.put("live_category", str4);
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
                str5 = "guest";
            } else {
                str5 = "audience";
            }
            linkedHashMap.put("projection_user_type", str5);
        }
        return linkedHashMap;
    }

    private final Map<String, String> getToolbarDirectMicroAppLogParams() {
        String str;
        String str2;
        String str3;
        String strLIZJ;
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        String string;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list2;
        ShelfCardInfo shelfCardInfo2;
        String schema;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        ShelfInfo value3;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk14;
        ShelfInfo value4;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String str4 = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk14 = c1469760oF1LIZ.Zk1()) == null || (value4 = interfaceC1162704ZyZk14.getValue()) == null || (shelfMicroAppInfo2 = value4.a) == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 == null || (interfaceC1162704ZyZk13 = c1469760oF1LIZ2.Zk1()) == null || (value3 = interfaceC1162704ZyZk13.getValue()) == null || (shelfMicroAppInfo = value3.a) == null || (str2 = shelfMicroAppInfo.b) == null) {
            str2 = "";
        }
        linkedHashMap.put("mp_name", str2);
        linkedHashMap.put("location", "in_live_link");
        linkedHashMap.put("enter_position", "live_link");
        C1469760oF1 c1469760oF1LIZ3 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ3 != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ3.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null) {
            str3 = value2.j;
        } else {
            str3 = null;
        }
        insertLogExtra(str3, linkedHashMap);
        C1469760oF1 c1469760oF1LIZ4 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ4 == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ4.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (list2 = value.b) == null || (shelfCardInfo2 = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (schema = shelfCardInfo2.getSchema()) == null) {
            strLIZJ = "";
        } else {
            strLIZJ = C1469650oEq.LIZJ(schema);
        }
        linkedHashMap.put("page_path", strLIZJ);
        linkedHashMap.putAll(getShelfInfoParams());
        getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
        if (!SnowToolbarContextService.LJIIJJI()) {
            AbstractC1461890o2K.d.getClass();
            ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
            if (shelfInfoLIZIZ != null && (list = shelfInfoLIZIZ.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (string = Long.valueOf(shelfCardInfo.getCardId()).toString()) != null) {
                str4 = string;
            }
        }
        linkedHashMap.put("card_page_id", str4);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceMiniAppAppLogContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void reportMpLiveLinkClick(String enterPosition) {
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        commonClick("mp_click", enterPosition);
        commonClick("mp_live_link_click", enterPosition);
    }

    public final void reportMpLiveLinkShow(String enterPosition) {
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        commonShow("mp_show", enterPosition);
        commonShow("mp_live_link_show", enterPosition);
    }

    public final void reportMpImAuthPushEntryClick(C23532093v privateMsgEntranceInfo) {
        Intrinsics.checkNotNullParameter(privateMsgEntranceInfo, "privateMsgEntranceInfo");
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_im_auth_push_entry_click", false, getMpImAuthPushEntryParams(privateMsgEntranceInfo), Room.class);
    }

    public final void reportMpImAuthPushEntryShow(C23532093v privateMsgEntranceInfo) {
        Intrinsics.checkNotNullParameter(privateMsgEntranceInfo, "privateMsgEntranceInfo");
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_im_auth_push_entry_show", false, getMpImAuthPushEntryParams(privateMsgEntranceInfo), Room.class);
    }

    public final void reportMpLiveLinkClick(MountedMiniAppSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        commonClick("mp_click", source, MapsKt__MapsKt.emptyMap());
        commonClick("mp_live_link_click", source, MapsKt__MapsKt.emptyMap());
    }

    public final void reportMpLiveLinkShow(MountedMiniAppSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        commonShow("mp_show", source, MapsKt__MapsKt.emptyMap());
        commonShow("mp_live_link_show", source, MapsKt__MapsKt.emptyMap());
    }

    public final void reportMpLivePopupCardShow(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        MountedMiniAppSource mountedMiniAppSource = MountedMiniAppSource.ExplainCard;
        commonShow("mp_show", mountedMiniAppSource, MapsKt__MapsKt.emptyMap());
        commonShow("mp_live_popup_card_show", mountedMiniAppSource, extraParams);
    }

    private final String getLinkType(ShelfCardInfo shelfCardInfo) {
        ProductInfo productInfo;
        ProductJumpSetting productJumpSetting;
        Integer value = C902530ZMa.LIZ.getValue();
        if (shelfCardInfo != null && (productInfo = shelfCardInfo.getProductInfo()) != null && (productJumpSetting = productInfo.i) != null && productJumpSetting.a && value != null) {
            if (value.intValue() == 1 || value.intValue() == 2) {
                return "confirm_payment_page";
            }
            return "mp_page";
        }
        return "mp_page";
    }

    private final String getCoverTypeParam(ShelfCardInfo shelfCardInfo) {
        Pair<Integer, String> pairLJIIJ;
        Integer first;
        if (shelfCardInfo != null && (pairLJIIJ = shelfCardInfo.LJIIJ(false)) != null && (first = pairLJIIJ.getFirst()) != null) {
            if (first.intValue() == -1) {
                return "commodity";
            }
            if (first.intValue() == 4) {
                return "define_picture";
            }
            if (first.intValue() == 1) {
                return "developer_default";
            }
            if (first.intValue() == 2) {
                return "text_generate";
            }
            if (first.intValue() == 3) {
                return "screenshot";
            }
            return "";
        }
        return "";
    }

    private final Map<String, String> getMpImAuthPushEntryParams(C23532093v c23532093v) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String str2 = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("auth_entry_show_page", "live_shelf_panel");
        String strLJII = c23532093v.LJII();
        if (strLJII == null) {
            strLJII = "";
        }
        linkedHashMap.put("auth_entry_title", strLJII);
        String strLIZJ = c23532093v.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        linkedHashMap.put("auth_entry_text", strLIZJ);
        String strLIZLLL = c23532093v.LIZLLL();
        if (strLIZLLL != null) {
            str2 = strLIZLLL;
        }
        linkedHashMap.put("button_name", str2);
        Map<String, String> mapLJ = c23532093v.LJ();
        if (mapLJ == null) {
            mapLJ = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapLJ);
        linkedHashMap.putAll(getCommonParams());
        return linkedHashMap;
    }

    public final void reportAudienceLiveProjectionWatch(boolean z) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String str3 = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 8) {
            if (currentScene == 12) {
                str3 = "party";
            }
        } else {
            str3 = "1v6";
        }
        linkedHashMap.put("live_category", str3);
        if (z) {
            str2 = "guest";
        } else {
            str2 = "audience";
        }
        linkedHashMap.put("projection_user_type", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_mp_live_projection_watch", linkedHashMap, Room.class, getCommonParams());
    }

    public final void reportMpLiveLinkShelfShow(boolean z) {
        ShelfInfo value;
        String str;
        String str2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
        } else {
            value = null;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        if (value == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        getCommonShelfParams(linkedHashMap);
        linkedHashMap.putAll(getCommonParams());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("if_security_deposit_tag", str2);
        AbstractC1461890o2K.d.getClass();
        linkedHashMap.put("sell_point_shelf_card_num", String.valueOf(C1469960oFL.LIZIZ(C1461940o2P.LIZIZ())));
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_shelf_show", false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void reportShelfTopMpEntranceClick(boolean z) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        getCommonShelfParams(linkedHashMap);
        linkedHashMap.putAll(getCommonParams());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("if_security_deposit_tag", str2);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_shelf_top_mp_entrance_click", false, linkedHashMap, Room.class, getCommonParams(), C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> getCardOptLogParams(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r9) {
        /*
            r8 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.05wf r7 = X.C1558205wf.LIZ
            java.lang.Object r0 = r7.getValue()
            X.060P r0 = (X.C060P) r0
            int r0 = r0.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_new_pattern"
            r3.put(r0, r1)
            java.lang.String r1 = "back_image_type"
            java.lang.String r0 = r8.getCoverTypeParam(r9)
            r3.put(r1, r0)
            java.lang.String r2 = ""
            r5 = 0
            if (r9 == 0) goto La7
            X.0o2P r0 = X.AbstractC1461890o2K.d
            r0.getClass()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = X.C1461940o2P.LIZIZ()
            if (r0 == 0) goto L3b
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo r0 = r0.a
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.b
            if (r0 != 0) goto L3c
        L3b:
            r0 = r2
        L3c:
            kotlin.Pair r0 = r9.LIZ(r0)
            if (r0 == 0) goto La7
            java.lang.Object r6 = r0.getFirst()
            java.lang.Integer r6 = (java.lang.Integer) r6
        L48:
            com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext r1 = r8.getOpenPlatformContext()
            java.lang.Class<com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService> r0 = com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService.class
            X.0o7w r4 = r1.LIZIZ(r0)
            com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService r4 = (com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService) r4
            if (r9 == 0) goto L5e
            long r0 = r9.getCardId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L5e:
            com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo r5 = r4.LJI(r5)
            java.lang.String r4 = "market_info"
            if (r6 == 0) goto L87
            int r1 = r6.intValue()
            r0 = 4
            if (r1 != r0) goto L7d
            java.lang.String r1 = "commodity"
        L6f:
            java.lang.String r0 = "title_type_one"
            r3.put(r0, r1)
            if (r5 == 0) goto L77
            r2 = r4
        L77:
            java.lang.String r0 = "title_type_two"
            r3.put(r0, r2)
            return r3
        L7d:
            int r1 = r6.intValue()
            r0 = 2
            if (r1 != r0) goto L87
            java.lang.String r1 = "define_title"
            goto L6f
        L87:
            java.lang.Object r0 = r7.getValue()
            X.060P r0 = (X.C060P) r0
            int r0 = r0.LIZ()
            r1 = 1
            if (r0 != r1) goto La4
            java.lang.Object r0 = r7.getValue()
            X.060P r0 = (X.C060P) r0
            int r0 = r0.LIZJ()
            if (r0 != r1) goto La4
            if (r5 == 0) goto La4
            r1 = r4
            goto L6f
        La4:
            java.lang.String r1 = "default"
            goto L6f
        La7:
            r6 = r5
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService.getCardOptLogParams(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo):java.util.Map");
    }

    private final void getCommonShelfParams(Map<String, String> map) {
        ShelfInfo value;
        int size;
        int size2;
        int size3;
        int size4;
        List<ShelfCardInfo> list;
        List<ShelfCardInfo> list2;
        Object objFirstOrNull;
        ImageModel imageModel;
        List<String> urls;
        List<ShelfCardInfo> list3;
        List<ShelfCardInfo> list4;
        Object objFirstOrNull2;
        ImageModel imageModel2;
        List<String> urls2;
        List<ShelfCardInfo> list5;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
        } else {
            value = null;
        }
        int size5 = 0;
        if (value != null && (list5 = value.b) != null) {
            size = list5.size();
        } else {
            size = 0;
        }
        map.put("shelf_card_num", String.valueOf(size));
        if (value != null && (list4 = value.b) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list4) {
                ShelfCardInfo shelfCardInfo = (ShelfCardInfo) obj;
                List<ImageModel> listLJIL = shelfCardInfo.LJIL();
                if (listLJIL != null && (imageModel2 = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIL)) != null && (urls2 = imageModel2.getUrls()) != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls2);
                } else {
                    objFirstOrNull2 = null;
                }
                if (Intrinsics.areEqual(objFirstOrNull2, shelfCardInfo.LJIJ()) && !shelfCardInfo.LJJIL()) {
                    arrayList.add(obj);
                }
            }
            size2 = arrayList.size();
        } else {
            size2 = 0;
        }
        map.put("base_pic_shelf_card_num", String.valueOf(size2));
        if (value != null && (list3 = value.b) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                ShelfCardInfo shelfCardInfo2 = (ShelfCardInfo) obj2;
                String strLJIIZILJ = shelfCardInfo2.LJIIZILJ();
                if (strLJIIZILJ == null || StringsKt__StringsKt.isBlank(strLJIIZILJ)) {
                    if (!shelfCardInfo2.LJJIZ()) {
                        arrayList2.add(obj2);
                    }
                }
            }
            size3 = arrayList2.size();
        } else {
            size3 = 0;
        }
        map.put("base_title_shelf_card_num", String.valueOf(size3));
        if (value != null && (list2 = value.b) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                ShelfCardInfo shelfCardInfo3 = (ShelfCardInfo) obj3;
                List<ImageModel> listLJIL2 = shelfCardInfo3.LJIL();
                if (listLJIL2 != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIL2)) != null && (urls = imageModel.getUrls()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls);
                } else {
                    objFirstOrNull = null;
                }
                if (Intrinsics.areEqual(objFirstOrNull, shelfCardInfo3.LJIJ()) && shelfCardInfo3.LJJIL()) {
                    arrayList3.add(obj3);
                }
            }
            size4 = arrayList3.size();
        } else {
            size4 = 0;
        }
        map.put("buffer_pic_shelf_card_num", String.valueOf(size4));
        if (value != null && (list = value.b) != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list) {
                ShelfCardInfo shelfCardInfo4 = (ShelfCardInfo) obj4;
                String strLJIIZILJ2 = shelfCardInfo4.LJIIZILJ();
                if (strLJIIZILJ2 == null || StringsKt__StringsKt.isBlank(strLJIIZILJ2)) {
                    if (shelfCardInfo4.LJJIZ()) {
                        arrayList4.add(obj4);
                    }
                }
            }
            size5 = arrayList4.size();
        }
        map.put("buffer_title_shelf_card_num", String.valueOf(size5));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> getProductInfoShowMap(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r9) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService.getProductInfoShowMap(com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> getExplainCardLogParams(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService.getExplainCardLogParams(java.lang.String):java.util.Map");
    }

    public final void reportMpLivePopupCardClick(MountedMiniAppSource source, Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        commonClick("mp_click", source, MapsKt__MapsKt.emptyMap());
        commonClick("mp_live_popup_card_click", source, extraParams);
    }

    private final void insertLogExtra(String str, Map<String, String> map) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.app1.aud45", "inslex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    private final void commonClick(String str, String str2) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> toolbarDirectMicroAppLogParams = getToolbarDirectMicroAppLogParams();
        toolbarDirectMicroAppLogParams.put("enter_position", str2);
        toolbarDirectMicroAppLogParams.put("location", str2);
        linkedHashMap.putAll(toolbarDirectMicroAppLogParams);
        linkedHashMap.putAll(getLogParams());
        linkedHashMap.putAll(getAdLogParams());
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getLiveCastParams());
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            linkedHashMap.put("if_mp_live_projection", ProfileManager.VERSION);
        }
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    private final void commonShow(String str, String str2) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> toolbarDirectMicroAppLogParams = getToolbarDirectMicroAppLogParams();
        toolbarDirectMicroAppLogParams.put("enter_position", str2);
        toolbarDirectMicroAppLogParams.put("location", str2);
        linkedHashMap.putAll(toolbarDirectMicroAppLogParams);
        linkedHashMap.putAll(getLogParams());
        linkedHashMap.putAll(getAdLogParams());
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getLiveCastParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> getCommonShelfCardParams(long r13, boolean r15) {
        /*
            r12 = this;
            X.0oF0 r0 = X.C1469760oF1.j
            r0.getClass()
            X.0oF1 r0 = X.C1469750oF0.LIZ()
            r2 = 0
            if (r0 == 0) goto Ld9
            X.04Zy r0 = r0.Zk1()
            if (r0 == 0) goto Ld9
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo) r0
        L18:
            r6 = 1
            if (r0 == 0) goto Ld6
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r0.b
            if (r0 == 0) goto Ld6
            java.util.Iterator r1 = r0.iterator()
        L23:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r4 = r1.next()
            r0 = r4
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r0
            long r7 = r0.getCardId()
            int r0 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r0 != 0) goto L23
        L38:
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r4 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r4
        L3a:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r5 = "1"
            java.lang.String r11 = "0"
            if (r15 == 0) goto Ld0
            r1 = r5
        L46:
            java.lang.String r0 = "if_card_pin"
            r3.put(r0, r1)
            int r0 = X.C1469970oFM.LIZ(r13)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "real_card_rank"
            r3.put(r0, r1)
            if (r4 == 0) goto Lce
            long r9 = r4.getStatus()
            r7 = 1
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 != 0) goto Lce
            r1 = r5
        L65:
            java.lang.String r0 = "if_card_explanation"
            r3.put(r0, r1)
            if (r4 == 0) goto Lca
            java.util.List r0 = r4.LJIL()
            if (r0 == 0) goto Lca
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            if (r0 == 0) goto Lca
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto Lca
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
        L84:
            java.lang.String r0 = r4.LJIJ()
        L88:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.String r2 = "2"
            if (r0 != 0) goto Lbe
            r1 = r5
        L91:
            java.lang.String r0 = "if_change_pic"
            r3.put(r0, r1)
            if (r4 == 0) goto Lbc
            java.lang.String r0 = r4.LJIIZILJ()
            if (r0 == 0) goto La4
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto Lad
        La4:
            if (r4 == 0) goto Lbc
            boolean r0 = r4.LJJIZ()
            if (r0 != r6) goto Lbc
            r5 = r2
        Lad:
            java.lang.String r0 = "if_change_title"
            r3.put(r0, r5)
            java.lang.String r1 = "back_image_type"
            java.lang.String r0 = r12.getCoverTypeParam(r4)
            r3.put(r1, r0)
            return r3
        Lbc:
            r5 = r11
            goto Lad
        Lbe:
            if (r4 == 0) goto Lc8
            boolean r0 = r4.LJJIL()
            if (r0 != r6) goto Lc8
            r1 = r2
            goto L91
        Lc8:
            r1 = r11
            goto L91
        Lca:
            if (r4 != 0) goto L84
            r0 = r2
            goto L88
        Lce:
            r1 = r11
            goto L65
        Ld0:
            r1 = r11
            goto L46
        Ld3:
            r4 = r2
            goto L38
        Ld6:
            r4 = r2
            goto L3a
        Ld9:
            r0 = r2
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService.getCommonShelfCardParams(long, boolean):java.util.Map");
    }

    public final void reportAudienceLiveProjectionWatchDuration(long j, boolean z) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String str3 = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("duration", String.valueOf(j));
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 8) {
            if (currentScene == 12) {
                str3 = "party";
            }
        } else {
            str3 = "1v6";
        }
        linkedHashMap.put("live_category", str3);
        if (z) {
            str2 = "guest";
        } else {
            str2 = "audience";
        }
        linkedHashMap.put("projection_user_type", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_mp_live_projection_watch_duration", linkedHashMap, Room.class, getCommonParams());
    }

    public final void reportMpLiveLinkShelfStayTime(long j, long j2) {
        String str;
        String str2;
        String str3;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHostContext iHostContext = (IHostContext) ServiceManager.LJIIJ(IHostContext.class);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (shelfMicroAppInfo2 = value2.a) != null) {
            str = shelfMicroAppInfo2.a;
        } else {
            str = null;
        }
        if (iHostContext.isMpInSandboxMode(str)) {
            str2 = "sandbox";
        } else {
            str2 = "micro_app";
        }
        linkedHashMap.put("_param_for_special", str2);
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ2.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str3 = shelfMicroAppInfo.a) == null) {
            str3 = "";
        }
        linkedHashMap.put("mp_id", str3);
        linkedHashMap.put("duration", String.valueOf(j + j2));
        linkedHashMap.put("shelf_duration", String.valueOf(j));
        linkedHashMap.put("mp_duration", String.valueOf(j2));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_shelf_stay_time", false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void reportMpLivePopupCardShowAnimEnd(boolean z, boolean z2, ExplainCardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        reportMpLivePopupCardShowAnim(false, z, z2, animType);
    }

    public final void reportMpLivePopupCardShowAnimStart(boolean z, boolean z2, ExplainCardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        reportMpLivePopupCardShowAnim(true, z, z2, animType);
    }

    public final void reportHotAtmosphereVisibilityChanged(boolean z, String bubbleType, long j) {
        String str;
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "mp_live_popup_card_top_atmos_bubble_show";
        } else {
            str = "mp_live_popup_card_top_atmos_bubble_hide";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("bubble_type", bubbleType);
        linkedHashMap.put("show_number", String.valueOf(j));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class);
    }

    public final void reportSupplementInfoVisibilityChanged(boolean z, String bubbleType, long j) {
        String str;
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "mp_live_popup_card_page_info_show";
        } else {
            str = "mp_live_popup_card_page_info_hide";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("bubble_type", bubbleType);
        linkedHashMap.put("show_number", String.valueOf(j));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class);
    }

    private final void commonClick(String str, MountedMiniAppSource mountedMiniAppSource, Map<String, String> map) {
        Map<String, String> connectionPanelLogParams;
        Map mapMapOf;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int[] iArr = C1469860oFB.LIZ;
        int i = iArr[mountedMiniAppSource.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    connectionPanelLogParams = MapsKt__MapsKt.emptyMap();
                } else {
                    connectionPanelLogParams = getToolbarDirectMicroAppLogParams();
                }
            } else {
                connectionPanelLogParams = getExplainCardLogParams("click");
            }
        } else {
            connectionPanelLogParams = getConnectionPanelLogParams();
        }
        linkedHashMap.putAll(connectionPanelLogParams);
        linkedHashMap.putAll(getLogParams());
        linkedHashMap.putAll(getAdLogParams());
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getLiveCastParams());
        int i2 = iArr[mountedMiniAppSource.ordinal()];
        if (i2 != 2) {
            if (i2 != 3) {
                mapMapOf = MapsKt__MapsKt.emptyMap();
            } else {
                mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "icon"));
            }
        } else {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "card"));
        }
        linkedHashMap.putAll(mapMapOf);
        linkedHashMap.putAll(map);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    private final void commonShow(String str, MountedMiniAppSource mountedMiniAppSource, Map<String, String> map) {
        Map<String, String> connectionPanelLogParams;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = C1469860oFB.LIZ[mountedMiniAppSource.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    connectionPanelLogParams = MapsKt__MapsKt.emptyMap();
                } else {
                    connectionPanelLogParams = getToolbarDirectMicroAppLogParams();
                }
            } else {
                connectionPanelLogParams = getExplainCardLogParams("show");
            }
        } else {
            connectionPanelLogParams = getConnectionPanelLogParams();
        }
        linkedHashMap.putAll(connectionPanelLogParams);
        linkedHashMap.putAll(getLogParams());
        linkedHashMap.putAll(getAdLogParams());
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getLiveCastParams());
        linkedHashMap.putAll(map);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void reportMpLiveLinkShelfCardShow(ShelfCardInfo cardInfo, boolean z, boolean z2) {
        String str;
        String str2;
        int size;
        String str3;
        boolean zLIZLLL;
        Object obj;
        String str4;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        List<ShelfCardInfo> list2;
        ShelfCardInfo shelfCardInfoPrevious;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        ShelfInfo value3;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk14;
        ShelfInfo value4;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String strLIZJ = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk14 = c1469760oF1LIZ.Zk1()) == null || (value4 = interfaceC1162704ZyZk14.getValue()) == null || (shelfMicroAppInfo2 = value4.a) == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 == null || (interfaceC1162704ZyZk13 = c1469760oF1LIZ2.Zk1()) == null || (value3 = interfaceC1162704ZyZk13.getValue()) == null || (shelfMicroAppInfo = value3.a) == null || (str2 = shelfMicroAppInfo.b) == null) {
            str2 = "";
        }
        linkedHashMap.put("mp_name", str2);
        linkedHashMap.put("enter_position", "live_shelf_card");
        linkedHashMap.put("entrance_form", "live");
        String strLIZ = C1469660oEr.LIZ();
        String logExtra = null;
        if (strLIZ == null || strLIZ.length() <= 0) {
            strLIZ = "natural";
        }
        linkedHashMap.put("is_ad_channel", strLIZ);
        linkedHashMap.putAll(getCommonShelfCardParams(cardInfo.getCardId(), z));
        C1469760oF1 c1469760oF1LIZ3 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ3 != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ3.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (list2 = value2.b) != null) {
            ListIterator<ShelfCardInfo> listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    shelfCardInfoPrevious = listIterator.previous();
                    if (shelfCardInfoPrevious.getCardId() == cardInfo.getCardId()) {
                        break;
                    }
                } else {
                    shelfCardInfoPrevious = null;
                    break;
                }
            }
            ShelfCardInfo shelfCardInfo = shelfCardInfoPrevious;
            if (shelfCardInfo != null) {
                logExtra = shelfCardInfo.getLogExtra();
            }
        }
        insertLogExtra(logExtra, linkedHashMap);
        String schema = cardInfo.getSchema();
        if (schema != null) {
            strLIZJ = C1469650oEq.LIZJ(schema);
        }
        linkedHashMap.put("page_path", strLIZJ);
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getProductInfoShowMap(cardInfo));
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ4 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ4 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ4.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        linkedHashMap.put("shelf_card_num", String.valueOf(size));
        ProductInfo productInfo = cardInfo.getProductInfo();
        if (productInfo != null && (str4 = productInfo.a) != null && !StringsKt__StringsKt.isBlank(str4)) {
            str3 = "go_purchase";
        } else {
            str3 = "view";
        }
        linkedHashMap.put("click_icon_type", str3);
        linkedHashMap.put("icon_link_type", getLinkType(cardInfo));
        linkedHashMap.put("card_page_id", String.valueOf(cardInfo.getCardId()));
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        int iLJIILL = C1470590oGM.LIZ.getValue().LJIILL();
        if (iLJIILL != 1) {
            if (iLJIILL != 2) {
                zLIZLLL = false;
            } else {
                zLIZLLL = C1469960oFL.LIZLLL(shelfInfoLIZIZ);
            }
        } else {
            zLIZLLL = true;
        }
        String str5 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_larger", obj);
        List<ProductLabelInfo> listLIZ = C1469990oFO.LIZ(cardInfo);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((ProductLabelInfo) it.next()).h));
        }
        String string = Arrays.toString(arrayList.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("card_tag_list", string);
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZIZ(C1461940o2P.LIZIZ()) == 0) {
            str5 = "0";
        }
        linkedHashMap.put("if_has_sell_point", str5);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_shelf_card_show", false, linkedHashMap, Room.class, getCommonParams(), C274780Aj3.class);
    }

    private final void reportMpLivePopupCardShowAnim(boolean z, boolean z2, boolean z3, ExplainCardAnimType explainCardAnimType) {
        String str;
        String str2;
        Object obj;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        if (z) {
            str = "mp_live_popup_card_show_anim_start";
        } else {
            str = "mp_live_popup_card_show_anim_end";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str2 = shelfMicroAppInfo.a) == null) {
            str2 = "";
        }
        linkedHashMap.put("mp_id", str2);
        String str3 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_enter_room", obj);
        if (!z3) {
            str3 = "0";
        }
        linkedHashMap.put("is_lynx_card", str3);
        linkedHashMap.put("anim_type", String.valueOf(explainCardAnimType.getValue()));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, Room.class);
    }

    public final void reportMpLiveLinkShelfCardClick(ShelfCardInfo cardInfo, String clickPosition, boolean z, boolean z2) {
        String str;
        String str2;
        Object obj;
        int size;
        String str3;
        Object obj2;
        String str4;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        List<ShelfCardInfo> list2;
        ShelfCardInfo shelfCardInfoPrevious;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        ShelfInfo value3;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk14;
        ShelfInfo value4;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        String strLIZJ = "";
        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk14 = c1469760oF1LIZ.Zk1()) == null || (value4 = interfaceC1162704ZyZk14.getValue()) == null || (shelfMicroAppInfo2 = value4.a) == null || (str = shelfMicroAppInfo2.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 == null || (interfaceC1162704ZyZk13 = c1469760oF1LIZ2.Zk1()) == null || (value3 = interfaceC1162704ZyZk13.getValue()) == null || (shelfMicroAppInfo = value3.a) == null || (str2 = shelfMicroAppInfo.b) == null) {
            str2 = "";
        }
        linkedHashMap.put("mp_name", str2);
        linkedHashMap.put("enter_position", "live_shelf_card");
        linkedHashMap.put("entrance_form", "live");
        linkedHashMap.putAll(getCommonShelfCardParams(cardInfo.getCardId(), z));
        linkedHashMap.put("click_position", clickPosition);
        String strLIZ = C1469660oEr.LIZ();
        String logExtra = null;
        if (strLIZ == null || strLIZ.length() <= 0) {
            strLIZ = "natural";
        }
        linkedHashMap.put("is_ad_channel", strLIZ);
        C1469760oF1 c1469760oF1LIZ3 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ3 != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ3.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (list2 = value2.b) != null) {
            ListIterator<ShelfCardInfo> listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    shelfCardInfoPrevious = listIterator.previous();
                    if (shelfCardInfoPrevious.getCardId() == cardInfo.getCardId()) {
                        break;
                    }
                } else {
                    shelfCardInfoPrevious = null;
                    break;
                }
            }
            ShelfCardInfo shelfCardInfo = shelfCardInfoPrevious;
            if (shelfCardInfo != null) {
                logExtra = shelfCardInfo.getLogExtra();
            }
        }
        insertLogExtra(logExtra, linkedHashMap);
        String schema = cardInfo.getSchema();
        if (schema != null) {
            strLIZJ = C1469650oEq.LIZJ(schema);
        }
        linkedHashMap.put("page_path", strLIZJ);
        linkedHashMap.putAll(getCommonParams());
        linkedHashMap.putAll(getProductInfoShowMap(cardInfo));
        String str5 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_security_deposit_tag", obj);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ4 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ4 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ4.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        linkedHashMap.put("shelf_card_num", String.valueOf(size));
        ProductInfo productInfo = cardInfo.getProductInfo();
        if (productInfo != null && (str4 = productInfo.a) != null && !StringsKt__StringsKt.isBlank(str4)) {
            str3 = "go_purchase";
        } else {
            str3 = "view";
        }
        linkedHashMap.put("click_icon_type", str3);
        linkedHashMap.put("icon_link_type", getLinkType(cardInfo));
        linkedHashMap.put("card_page_id", String.valueOf(cardInfo.getCardId()));
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        int iLJIILL = C1470590oGM.LIZ.getValue().LJIILL();
        if (iLJIILL != 1 && (iLJIILL != 2 || !C1469960oFL.LIZLLL(shelfInfoLIZIZ))) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_larger", obj2);
        List<ProductLabelInfo> listLIZ = C1469990oFO.LIZ(cardInfo);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((ProductLabelInfo) it.next()).h));
        }
        String string = Arrays.toString(arrayList.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("card_tag_list", string);
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZIZ(C1461940o2P.LIZIZ()) == 0) {
            str5 = "0";
        }
        linkedHashMap.put("if_has_sell_point", str5);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_live_link_shelf_card_click", false, linkedHashMap, Room.class, getCommonParams(), C274780Aj3.class);
    }
}
