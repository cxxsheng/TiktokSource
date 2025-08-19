package com.bytedance.android.live.openplatform.impl.miniappanchor.applog;

import X.AbstractC1461890o2K;
import X.AbstractC1469250oEC;
import X.C09V4;
import X.C09VA;
import X.C1461930o2O;
import X.C1461940o2P;
import X.C1462200o2p;
import X.C1469960oFL;
import X.C2359291HGy;
import X.InterfaceC1162704Zy;
import android.net.Uri;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.ShelfCardTradeData;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnchorMiniAppAppLogContextService extends AbstractC1469250oEC {
    public final void reportExplainCardOnOffSet() {
        C2359291HGy.LIZLLL().sendLog("livesdk_small_program_explanation_card_on_off_set", getCommonParams(), Room.class);
    }

    public final void reportExplainCardSettingShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_small_program_explanation_card_set_show", getCommonParams(), Room.class);
    }

    public final void reportReSetMiniCardCover() {
        C2359291HGy.LIZLLL().sendLog("livesdk_small_program_explanation_card_picture_set", getCommonParams(), Room.class);
    }

    public final void reportReSetMiniCardTitle() {
        C2359291HGy.LIZLLL().sendLog("livesdk_small_program_explanation_card_title_set", getCommonParams(), Room.class);
    }

    public final void reportAnchorCancelExplain() {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("bind_source", "app");
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("if_coexist", str2);
        linkedHashMap.putAll(getCoexistParams());
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_cancel_explain", linkedHashMap, Room.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorMiniAppAppLogContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void reportCoexistExplainFrequencyLimit(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_coexist_bind_frequency_push", linkedHashMap, Room.class);
    }

    public final void reportCoexistShelfDisplayDialogBannerClick(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_coexist_bind_guide_click", linkedHashMap, Room.class);
    }

    public final void reportCoexistShelfDisplayDialogBannerShow(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_coexist_bind_guide_show", linkedHashMap, Room.class);
    }

    public final void reportExplainCardClickEdit(String mpId) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_click_edit_card", linkedHashMap, Room.class);
    }

    public final void reportOpenExplainCardNotice(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_default_popup_card_reminder", linkedHashMap, Room.class);
    }

    public final void reportShowImportantCardClose(String mpId) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_key_info_card_close", linkedHashMap, Room.class);
    }

    public final void reportAnchorExplainCardSettingsShow(String mpId) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_explanation_card_settings_show", linkedHashMap, Room.class);
    }

    public final void reportAnchorStartExplain(boolean z) {
        String str;
        Object obj;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("bind_source", "app");
        AbstractC1461890o2K.d.getClass();
        boolean zLIZJ = C1469960oFL.LIZJ(C1461940o2P.LIZIZ());
        String str2 = ProfileManager.VERSION;
        if (!zLIZJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_coexist", obj);
        linkedHashMap.putAll(getCoexistParams());
        if (!z) {
            str2 = "0";
        }
        linkedHashMap.put("if_change", str2);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_start_explain", linkedHashMap, Room.class);
    }

    public final void reportEditSellingPointPanelShow(String mpId) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("room_id", String.valueOf(getOpenPlatformContext().f));
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_sell_point_settings_show", linkedHashMap, new Object[0]);
    }

    public final void reportEditSellingPointStart(String mpId) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("room_id", String.valueOf(getOpenPlatformContext().f));
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_sell_point_edit", linkedHashMap, new Object[0]);
    }

    public final void reportExplainCardSettingChangeCover(String mpId) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_click_change_pic", linkedHashMap, Room.class);
    }

    public final void reportPageShelfAuditResult(ShelfCardInfo cardInfo) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String str3 = "";
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        linkedHashMap.put("mp_id", str);
        int iLJIILIIL = cardInfo.LJIILIIL();
        if (iLJIILIIL == ShelfCardInfo.Source.Phone.getValue()) {
            str3 = "app";
        } else if (iLJIILIIL == ShelfCardInfo.Source.PC.getValue()) {
            str3 = "live_assistant";
        }
        linkedHashMap.put("bind_source", str3);
        if (cardInfo.LJJJI()) {
            str2 = "pass";
        } else if (cardInfo.LJJJIL(1)) {
            str2 = "reject";
        } else {
            str2 = "end_live";
        }
        linkedHashMap.put("result", str2);
        insertCreateInfo(cardInfo.LJIILJJIL(), linkedHashMap);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_audit_result", linkedHashMap, Room.class);
    }

    public final void reportMpClick(String mpId, String enterPosition) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        C2359291HGy.LIZLLL().sendLogNoPrefix("mp_click", getMpShowOrClickCommonParams(mpId, enterPosition), Room.class);
    }

    public final void reportMpShow(String mpId, String enterPosition) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        C2359291HGy.LIZLLL().sendLogNoPrefix("mp_show", getMpShowOrClickCommonParams(mpId, enterPosition), Room.class);
    }

    private final void insertCreateInfo(String str, Map<String, String> map) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.app1.anc54", "insci", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void reportDefaultOpenFirstExplainCardOn(String mpId, String source) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("open_source", source);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_default_popup_card_open", linkedHashMap, Room.class);
    }

    private final Map<String, String> getMpShowOrClickCommonParams(String str, String str2) {
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("entrance_form", "solid_entrance");
        linkedHashMap.put("enter_position", str2);
        linkedHashMap.put("enter_from_merge", "live_take_page");
        String str4 = LaunchParamConstant$Scene.LIZ;
        linkedHashMap.put(Scene.SCENE_SERVICE, LaunchParamConstant$Scene.LIZ);
        linkedHashMap.put("launch_from", "live");
        linkedHashMap.put("location", "preview");
        if (getOpenPlatformContext().LJ()) {
            str3 = "in_live";
        } else {
            str3 = "before_live";
        }
        linkedHashMap.put("live_status", str3);
        return linkedHashMap;
    }

    public final void reportCardMorePanelClick(String mpId, String operatePosition) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(operatePosition, "operatePosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("room_id", String.valueOf(getOpenPlatformContext().f));
        linkedHashMap.put("operate_position", operatePosition);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_setting_page_more_panel_operate", linkedHashMap, new Object[0]);
    }

    public final void reportCardMorePanelShow(String mpId, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("room_id", String.valueOf(getOpenPlatformContext().f));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_has_set_explanation_card", str2);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_setting_page_more_panel_show", linkedHashMap, new Object[0]);
    }

    public final void reportCouponEntranceClick(String mpId, String pageLocation) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("page_location", pageLocation);
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_coexist", str);
        linkedHashMap.putAll(getCoexistParams());
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_coupon_config_entrance_click", linkedHashMap, Room.class);
    }

    public final void reportCouponEntranceShow(String mpId, String pageLocation) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("page_location", pageLocation);
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_coexist", str);
        linkedHashMap.putAll(getCoexistParams());
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_coupon_config_entrance_show", linkedHashMap, Room.class);
    }

    public final void reportExitBindPushShow(String mpId, String exitSource) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("exit_source", exitSource);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_exit_bind_push_show", linkedHashMap, Room.class);
    }

    public final void reportGiveUpRemainder(String appId, String str) {
        String str2;
        String str3;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(appId, "appId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> commonParams = getCommonParams();
        if (getOpenPlatformContext().LJ()) {
            str2 = "in_live";
        } else {
            str2 = "before_live";
        }
        commonParams.put("live_status", str2);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String str4 = null;
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && interfaceC1162704ZyZk1.getValue() != null) {
            C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
            if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk12 = c1462200o2pLIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk12.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                str4 = shelfMicroAppInfo.a;
            }
            if (Intrinsics.areEqual(appId, str4)) {
                str3 = "change_page";
            } else {
                str3 = "change_mp";
            }
        } else {
            str3 = "add_new";
        }
        commonParams.put("add_type", str3);
        commonParams.put("page_path", String.valueOf(str));
        iLiveLoggerLIZLLL.sendLog("livesdk_small_program_giveup_reminder", commonParams, Room.class);
    }

    public final void reportPageShelfBubblePush(String mpId, String bubbleType) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("bubble_type", bubbleType);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_bubble_push", linkedHashMap, Room.class);
    }

    public final void reportPageShelfTitleChangeResult(String mpId, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        if (i != 1) {
            if (i != 2) {
                str2 = "";
            } else {
                str2 = "reject";
            }
        } else {
            str2 = "pass";
        }
        linkedHashMap.put("result", str2);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_title_change_result", linkedHashMap, Room.class);
    }

    public final void reportShelfSettingPageStayDuration(String mpId, long j) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_setting_page_stay_duration", linkedHashMap, Room.class);
    }

    public final void reportAnchorShelfDisplayDialogShowDuration(String mpId, String clickSource, long j) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("click_source", clickSource);
        linkedHashMap.put("duration", String.valueOf(j));
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_half_page_stay_time", linkedHashMap, Room.class);
    }

    public final void reportExitBindPushClick(String mpId, String exitSource, String clickPosition) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("exit_source", exitSource);
        linkedHashMap.put("click_position", clickPosition);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_exit_bind_push_icon_click", linkedHashMap, Room.class);
    }

    public final void reportAnchorShelfDisplayDialogCardShow(String mpId, String clickSource, ShelfCardInfo cardInfo) {
        String str;
        InterfaceC1162704Zy<ShelfTradeData> interfaceC1162704ZyDl1;
        ShelfTradeData value;
        Map<Long, ShelfCardTradeData> map;
        ShelfCardTradeData shelfCardTradeData;
        List<C09V4> list;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("click_source", clickSource);
        if (cardInfo.LJJIJLIJ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_product", str);
        linkedHashMap.put("card_page_id", String.valueOf(cardInfo.getCardId()));
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyDl1 = c1462200o2pLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (map = value.e) != null && (shelfCardTradeData = map.get(Long.valueOf(cardInfo.getCardId()))) != null && (list = shelfCardTradeData.c) != null) {
            linkedHashMap.put("data_list", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS357S0000000_5.get$arr$(31), 30, null));
        }
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_card_show", linkedHashMap, Room.class);
    }

    public final void reportAddShelfPageSuccess(String enterPosition, boolean z, String mpId, String bindSource) {
        String str;
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(bindSource, "bindSource");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("mp_position", enterPosition);
        if (z) {
            str = "before_live";
        } else {
            str = "in_live";
        }
        linkedHashMap.put("adding_page_live_status", str);
        linkedHashMap.put("bind_source", bindSource);
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_add_shelf_page_success", linkedHashMap, Room.class);
    }

    public final void reportEditSellingPointResult(String mpId, boolean z, int i, String rejectReason) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(rejectReason, "rejectReason");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("room_id", String.valueOf(getOpenPlatformContext().f));
        if (z) {
            str2 = "pass";
        } else {
            str2 = "reject";
        }
        linkedHashMap.put("result", str2);
        linkedHashMap.put("sell_point_num", String.valueOf(i));
        linkedHashMap.put("reject_reason", rejectReason);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_sell_point_edit_result", linkedHashMap, new Object[0]);
    }

    public final void reportPageShelfSubmitAudit(String isChangePic, String isChangeTitle, String str, String mpId) {
        Intrinsics.checkNotNullParameter(isChangePic, "isChangePic");
        Intrinsics.checkNotNullParameter(isChangeTitle, "isChangeTitle");
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("bind_source", "app");
        linkedHashMap.put("if_change_pic", isChangePic);
        linkedHashMap.put("if_change_title", isChangeTitle);
        insertCreateInfo(str, linkedHashMap);
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_submit_audit", linkedHashMap, Room.class);
    }

    public final void reportShelfSettingPageOperate(String mpId, String operatePosition, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(operatePosition, "operatePosition");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("adding_page_num", String.valueOf(i));
        linkedHashMap.put("operate_position", operatePosition);
        if (i2 != -1) {
            linkedHashMap.put("delete_page_num", String.valueOf(i2));
        }
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_setting_page_operate", linkedHashMap, new Object[0]);
    }

    public final void reportShelfSettingPageShow(String mpId, int i, String source, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        linkedHashMap.put("live_status", str);
        linkedHashMap.put("adding_page_num", String.valueOf(i));
        linkedHashMap.put("click_source", source);
        linkedHashMap.put("has_sell_point_num", String.valueOf(i2));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_setting_page_show", linkedHashMap, new Object[0]);
    }

    public final void reportAnchorShelfDisplayDialogShow(String mpId, String clickSource, int i, boolean z) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfTradeData> interfaceC1162704ZyDl1;
        ShelfTradeData value;
        List<C09VA> list;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("click_source", clickSource);
        linkedHashMap.put("shelf_card_num", String.valueOf(i));
        AbstractC1461890o2K.d.getClass();
        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_coexist", str);
        if (z) {
            if (i > 1) {
                str2 = "multi_with_product";
            } else {
                str2 = "single_with_product";
            }
        } else {
            str2 = "no_product";
        }
        linkedHashMap.put("top_content_type", str2);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyDl1 = c1462200o2pLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (list = value.d) != null) {
            linkedHashMap.put("top_content_list", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS357S0000000_5.get$arr$(32), 30, null));
        }
        linkedHashMap.putAll(getCoexistParams());
        linkedHashMap.put("has_sell_point_card_num", String.valueOf(C1469960oFL.LIZIZ(C1461940o2P.LIZIZ())));
        linkedHashMap.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLogNoPrefix("mp_anchor_page_shelf_half_page_show", linkedHashMap, Room.class);
    }

    public final void reportSmallProgramAdd(String appId, String startPageUrl, String homePath, String enterPosition) {
        String str;
        String str2;
        boolean z;
        Object obj;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(startPageUrl, "startPageUrl");
        Intrinsics.checkNotNullParameter(homePath, "homePath");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        String path = Uri.parse(startPageUrl).getPath();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        map.put("live_status", str);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String str3 = null;
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk12 = c1462200o2pLIZ.Zk1()) != null && interfaceC1162704ZyZk12.getValue() != null) {
            C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
            if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk13 = c1462200o2pLIZ2.Zk1()) != null && (value2 = interfaceC1162704ZyZk13.getValue()) != null && (shelfMicroAppInfo = value2.a) != null) {
                str3 = shelfMicroAppInfo.a;
            }
            if (Intrinsics.areEqual(appId, str3)) {
                str2 = "change_page";
            } else {
                str2 = "change_mp";
            }
        } else {
            str2 = "add_new";
        }
        map.put("add_type", str2);
        map.put("page_path", startPageUrl);
        map.put("mp_position", enterPosition);
        C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ3 != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ3.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && value.q) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_auto", obj);
        if (homePath.length() <= 0 || !Intrinsics.areEqual(homePath, path)) {
            str4 = "0";
        }
        map.put("if_change_home_page", str4);
        map.putAll(getCommonParams());
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_add", map, Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reportAnchorExitBindSuccess(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService.reportAnchorExitBindSuccess(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void reportCoexistStatusChangedStart(boolean z, String mpId, String enterPosition, boolean z2, String bindSource, String endSource, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(bindSource, "bindSource");
        Intrinsics.checkNotNullParameter(endSource, "endSource");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (z) {
            str = "mp_anchor_coexist_bind_start";
        } else {
            str = "mp_anchor_coexist_bind_end";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("mp_id", mpId);
        linkedHashMap.put("mp_position", enterPosition);
        if (z2) {
            str2 = "before_live";
        } else {
            str2 = "in_live";
        }
        linkedHashMap.put("adding_page_live_status", str2);
        linkedHashMap.put("bind_source", bindSource);
        linkedHashMap.put("end_source", endSource);
        linkedHashMap.putAll(getCoexistParams());
        linkedHashMap.put("shelf_card_num", String.valueOf(i));
        iLiveLoggerLIZLLL.sendLogNoPrefix(str, linkedHashMap, Room.class);
    }
}
