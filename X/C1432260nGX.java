package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchType;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.effect.sticker.presenter.LiveInteractStickerInfoManager;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelClickType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.StickerType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0nGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432260nGX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJII(String keyword, String page) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(page, "page");
        LJI("livesdk_live_sticker_trending_words_click", page, MapsKt__MapsKt.hashMapOf(TuplesKt.to("live_type", "video_live"), TuplesKt.to("word_name", keyword)));
    }

    public static void LJIILJJIL(Sticker sticker, String eventPage) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("sticker_type", sticker.getStickerType().getTypeName());
        LJI("livesdk_interact_effect_instruction_show", eventPage, map);
    }

    public static void LIZ(String str, HashMap map) {
        long jLongValue;
        JSONObject jSONObjectOrNull;
        Map<String, Object> map2;
        List<String> list = LiveEffectContext.LJII;
        LiveInteractStickerInfoManager liveInteractStickerInfoManagerLJIIIIZZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIIIZZ();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C1433020nHl c1433020nHlLIZ = liveInteractStickerInfoManagerLJIIIIZZ.LIZ(jLongValue);
        if (c1433020nHlLIZ != null && (jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(c1433020nHlLIZ.LJI())) != null && (map2 = JsonExtKt.toMap(jSONObjectOrNull)) != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
    }

    public static void LIZLLL(Sticker sticker, long j, String eventPage) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("duration", String.valueOf(j));
        LJI("livesdk_live_aisticker_instruction_watch", eventPage, map);
    }

    public static void LJ(Sticker sticker, String keyword, String eventPage) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("key_word", keyword);
        LJI("livesdk_live_ai_sticker_generate_success", eventPage, map);
    }

    public static void LJFF(Sticker sticker, String eventType, String isLive) {
        String currentUserIdStr;
        String effectId;
        String name;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(isLive, "isLive");
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str = "";
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        map.put("anchor_id", currentUserIdStr);
        map.put("is_live", isLive);
        map.put("event_type", eventType);
        if (sticker == null || (effectId = sticker.getEffectId()) == null) {
            effectId = "";
        }
        map.put("effect_id", effectId);
        if (sticker != null && (name = sticker.getName()) != null) {
            str = name;
        }
        map.put("effect_name", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_effect_panel_hint", map, Room.class);
    }

    public static void LJI(String eventName, String eventPage, HashMap logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        logMap.put("event_page", eventPage);
        if (Intrinsics.areEqual(eventPage, "live_take_page")) {
            logMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            logMap.put("room_id", "");
            C2359291HGy.LIZLLL().sendLog(eventName, logMap, new Object[0]);
            return;
        }
        C2359291HGy.LIZLLL().sendLog(eventName, logMap, Room.class);
    }

    public static void LJIILL(String status, C1432400nGl traceInfo, String page) {
        Integer numValueOf;
        Object obj;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(page, "page");
        HashMap map = new HashMap();
        map.put("status_code", status);
        map.put("panel", traceInfo.LIZIZ);
        EffectDataFetchType effectDataFetchType = traceInfo.LIZLLL;
        if (effectDataFetchType != null) {
            numValueOf = Integer.valueOf(effectDataFetchType.getCode());
        } else {
            numValueOf = null;
        }
        map.put("fetch_type", String.valueOf(numValueOf));
        boolean z = traceInfo.LJ;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_first_show", obj);
        map.put("panel_info_cache_status", String.valueOf(traceInfo.LJFF.getCode()));
        map.put("effect_list_cache_status", String.valueOf(traceInfo.LJI.getCode()));
        map.put("total_duration", String.valueOf(traceInfo.LJIIL - traceInfo.LJII));
        map.put("fetch_panel_info_duration", String.valueOf(traceInfo.LJIIIZ - traceInfo.LJIIIIZZ));
        map.put("fetch_effect_list_duration", String.valueOf(traceInfo.LJIIJJI - traceInfo.LJIIJ));
        map.put("live_handle_duration", String.valueOf(((traceInfo.LJIIL - traceInfo.LJII) - (traceInfo.LJIIIZ - traceInfo.LJIIIIZZ)) - (traceInfo.LJIIJJI - traceInfo.LJIIJ)));
        if (!traceInfo.LIZ) {
            str = "0";
        }
        map.put("is_new_sticker_dialog", str);
        LJI("ttlive_sticker_panel_show", page, map);
    }

    public static void LIZJ(Sticker sticker, String keyword, AigcTaskPanelClickType clickType, String eventPage) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("key_word", keyword);
        map.put("click_type", clickType.getTypeName());
        LJI("livesdk_live_ai_sticker_generation_click", eventPage, map);
    }

    public static void LJIIJ(String tab, boolean z, LiveEffectContextFactoryDelegate$Type type, String page) {
        String str;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        HashMap map = new HashMap();
        map.put("tab", tab);
        if (z) {
            str = "click";
        } else {
            str = "slide";
        }
        map.put("enter_method", str);
        map.put("event_belong", "live_take");
        map.put("event_type", "other");
        LJI("pm_live_sticker_tab_change", page, map);
    }

    public static void LJIILIIL(int i, String tab, LiveEffectContextFactoryDelegate$Type type, String page) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        InterfaceC1432320nGd.LJIJI.LIZJ(type, Integer.valueOf(i));
        HashMap mapLIZ = InterfaceC1432320nGd.LJJ.LIZ(type);
        mapLIZ.clear();
        HashMap<String, C1432000nG7> map = InterfaceC1432320nGd.LJIJJLI.LIZ(type).get(i);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, C1432000nG7> entry : map.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                LJIIJJI(key, entry.getValue().LIZIZ, entry.getValue().LIZJ, tab, type, page, entry.getValue().LIZLLL, entry.getValue().LJ, "");
                mapLIZ.put(String.valueOf(entry.getValue().LIZ), entry.getValue());
            }
        }
    }

    public static void LIZIZ(boolean z, Sticker sticker, String tab, LiveEffectContextFactoryDelegate$Type type, String page) {
        String str;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        HashMap map = new HashMap();
        map.put("impr_position", InterfaceC1432320nGd.LJIILL.LIZ(type).toString());
        map.put("tab", tab);
        map.put("sticker_id", String.valueOf(sticker.getId()));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("isSuccess", str);
        LIZ(String.valueOf(sticker.getId()), map);
        LJI("livesdk_live_take_sticker_mock", page, map);
        LIZ(String.valueOf(sticker.getId()), map);
    }

    public static void LJIIIIZZ(long j, String searchID, boolean z, String keyword, String page, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchID, "searchID");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(page, "page");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("live_type", "video_live");
        pairArr[1] = TuplesKt.to("search_keyword", keyword);
        pairArr[2] = TuplesKt.to("search_id", searchID);
        if (z) {
            str = "search_rec";
        } else {
            str = "search_sug";
        }
        pairArr[3] = TuplesKt.to("search_method", str);
        if (z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_success", str2);
        pairArr[5] = TuplesKt.to("duration", String.valueOf(j));
        LJI("livesdk_live_sticker_search", page, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(Sticker sticker, String tab, LiveEffectContextFactoryDelegate$Type type, String page, boolean z, String subTab) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        HashMap map = new HashMap();
        map.put("impr_position", InterfaceC1432320nGd.LJIILL.LIZ(type).toString());
        map.put("tab", tab);
        String str = "0";
        map.put("status", "0");
        if (!z) {
            objArr = "0";
        } else {
            objArr = ProfileManager.VERSION;
        }
        map.put("is_mock_window", objArr);
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("is_video_sticker", String.valueOf(sticker.isVideoUsedSticker() ? 1 : 0));
        int searchResultType = sticker.getSearchResultType();
        String searchId = sticker.getSearchId();
        if (searchResultType >= 0) {
            LiveStickerDialog.Companion.getClass();
            List<String> list = LiveStickerDialog.SEARCH_RESULT_LIST;
            if (searchResultType < list.size()) {
                map.put("search_result", list.get(searchResultType));
            }
        }
        if (searchId != null && searchId.length() != 0) {
            map.put("search_id", searchId);
        }
        if (MultiAnchorEffectHelper.Companion.LIZ()) {
            map.put("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ());
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(sticker.getTopTips())) {
                str = ProfileManager.VERSION;
            }
            map.put("is_info_public", str);
        }
        LIZ(String.valueOf(sticker.getId()), map);
        map.put("sticker_type", sticker.getStickerType().getTypeName());
        map.put("sub_tab_name", subTab);
        LJI("live_take_sticker_select", page, map);
    }

    public static void LJIIJJI(String stickerId, boolean z, int i, String tab, LiveEffectContextFactoryDelegate$Type type, String page, String str, StickerType stickerType, String subTab) {
        String str2;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        HashMap map = new HashMap();
        map.put("impr_position", String.valueOf(i));
        Integer numLIZ = InterfaceC1432320nGd.LJIJI.LIZ(type);
        map.put("tab", tab);
        if (numLIZ != null && (numLIZ.intValue() == -2 || numLIZ.intValue() == -1)) {
            Integer numLIZ2 = InterfaceC1432320nGd.LJJIIJ.LIZ(type);
            if (numLIZ2.intValue() >= 0) {
                int iIntValue = numLIZ2.intValue();
                LiveStickerDialog.Companion.getClass();
                List<String> list = LiveStickerDialog.SEARCH_RESULT_LIST;
                if (iIntValue < list.size()) {
                    Intrinsics.checkNotNull(numLIZ2);
                    map.put("search_result", list.get(numLIZ2.intValue()));
                }
            }
            map.put("search_id", InterfaceC1432320nGd.LJJIIJZLJL.LIZ(type));
        }
        map.put("sticker_id", stickerId);
        map.put("is_video_sticker", String.valueOf(z ? 1 : 0));
        if (MultiAnchorEffectHelper.Companion.LIZ()) {
            map.put("connect_type", MultiAnchorEffectHelper.Companion.LIZIZ());
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("is_info_public", str2);
        }
        LIZ(stickerId, map);
        map.put("sticker_type", stickerType.getTypeName());
        map.put("sub_tab_name", subTab);
        LJI("live_sticker_show", page, map);
    }
}
