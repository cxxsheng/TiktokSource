package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460720o0R {
    public static final C1460720o0R LIZ = new C1460720o0R();
    public static String LIZIZ = "";

    public static void LIZLLL(Long l, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap, l, str, str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_audience_interaction_click", linkedHashMap, Room.class, C274780Aj3.class);
    }

    public static void LJ(Long l, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap, l, str, str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_audience_interaction_show", linkedHashMap, Room.class, C274780Aj3.class);
    }

    public static void LIZ(Map map, Long l, String str, String str2) {
        String str3;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter instanceof C274770Aj2) {
            AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
            if (!abstractC1816306xC.LIZ.containsKey("enter_from")) {
                str3 = "";
            } else {
                str3 = abstractC1816306xC.LIZ.get("enter_from");
            }
            if (abstractC1816306xC.LIZ.containsKey("source")) {
                str4 = abstractC1816306xC.LIZ.get("source");
            }
            Map<String, String> map2 = abstractC1816306xC.LIZ;
            LogValueMapUtil.dataMapping(str3, str4, map2);
            if (LiveFlavorUtils.isDouyin && map2.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(map2.get("enter_from_ad_type"))) {
                str4 = map2.get("enter_from_ad_type");
            } else {
                str4 = map2.get("enter_from_merge");
            }
        }
        map.put("enter_from_merge", String.valueOf(str4));
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        if (l != null) {
            map.put("game_id", String.valueOf(l.longValue()));
        }
        if (str != null) {
            map.put("game_name", str);
        }
        if (str2 != null) {
            map.put("game_category", str2);
        }
    }

    public final void LIZJ(Long l, String str, Long l2, String str2, boolean z) {
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = "cancel";
        } else {
            str3 = "click";
        }
        linkedHashMap.put("action", str3);
        linkedHashMap.put("toast_game_id", String.valueOf(l));
        linkedHashMap.put("toast_game_name", String.valueOf(str));
        getClass();
        LIZ(linkedHashMap, l2, str2, null);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_audience_change_click", linkedHashMap, Room.class);
    }

    public static void LJFF(Long l, String str, String clickPosition, String str2, Boolean bool, String str3) {
        String str4;
        Map<String, String> mapLIZLLL;
        String str5;
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_position", clickPosition);
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str5 = "anchor";
            } else {
                str5 = "user";
            }
            linkedHashMap.put("user_type", str5);
        }
        if (Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource(), "accepted_tool_invited")) {
            str4 = "invited";
        } else {
            str4 = "self_start";
        }
        linkedHashMap.put("game_anchor_type", str4);
        if (str3 != null) {
            linkedHashMap.put("game_app_id", str3);
        }
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
        if (revLinkControlService != null && (mapLIZLLL = revLinkControlService.LIZLLL()) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        LIZ(linkedHashMap, l, str, str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_open_page_more_click_button", linkedHashMap, C274780Aj3.class, Room.class);
    }
}
