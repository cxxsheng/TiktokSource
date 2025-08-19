package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.HelpPageLynxConfig;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.RoomBattleMatchRefactorLynx;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0BP6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BP6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, LIZ(0, null).LIZJ());
    }

    public static void LIZJ(Context context) {
        String str;
        if (context == null) {
            return;
        }
        Map<String, String> modeSelectUrlConfig = C0BP7.LIZ.getValue().getModeSelectUrlConfig();
        String str2 = null;
        if (modeSelectUrlConfig != null) {
            str = modeSelectUrlConfig.get("schema");
        } else {
            str = null;
        }
        if (modeSelectUrlConfig != null) {
            str2 = modeSelectUrlConfig.get("url");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLinkModeSelectDialog configSchema=");
        sb.append(str);
        sb.append(", configUrl=");
        sb.append(str2);
        ALogger.i("LynxUtil", StringBuilderCache.release(sb));
        if (str == null) {
            str = "sslocal://webcast_lynxview?type=popup&gravity=bottom&radius=12&height=484&web_bg_color=#FFFFFF";
        }
        C07Y1 c07y1 = new C07Y1(str);
        if (str2 == null) {
            str2 = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/lynx/linkmic_recommend_room_douyin/pages/multi_link_mode_select_video/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
        }
        c07y1.LIZIZ("url", str2);
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }

    public static C07Y1 LIZ(Integer num, String str) {
        IRoom value;
        String ownerUserIdString;
        String str2;
        String string;
        ReadOnlyProperty readOnlyProperty = C668970Q5s.b1;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        Long lValueOf = null;
        C07Y1 c07y1 = new C07Y1(((RoomBattleMatchRefactorLynx) readOnlyProperty.getValue(null, kPropertyArr[338])).roomBattleMainPanelSchema);
        c07y1.LIZIZ("url", ((RoomBattleMatchRefactorLynx) readOnlyProperty.getValue(null, kPropertyArr[338])).roomBattleMainPanelUrl);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        String str3 = "0";
        c07y1LIZLLL.LIZIZ("enable_debug", "0");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) != null) {
            str3 = string;
        }
        linkedHashMap.put("user_cnt", str3);
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        linkedHashMap.put("live_type", str2);
        linkedHashMap.put("request_page", "match_bubble");
        if (num != null) {
            linkedHashMap.put("match_type", String.valueOf(num.intValue()));
        }
        if (str != null) {
            linkedHashMap.put("request_source", str);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
        return c07y1;
    }

    public static void LIZIZ(Context context, Map map) {
        String strLIZ;
        String strLIZIZ;
        C288340BBt c288340BBtLIZIZ = C668970Q5s.LJFF().LIZIZ();
        if (c288340BBtLIZIZ == null || (strLIZ = c288340BBtLIZIZ.LIZ()) == null) {
            strLIZ = C288350BBu.LJ.LIZ();
            Intrinsics.checkNotNull(strLIZ);
        }
        C07Y1 c07y1 = new C07Y1(strLIZ);
        C288340BBt c288340BBtLIZIZ2 = C668970Q5s.LJFF().LIZIZ();
        if (c288340BBtLIZIZ2 == null || (strLIZIZ = c288340BBtLIZIZ2.LIZIZ()) == null) {
            strLIZIZ = C288350BBu.LJ.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ);
        }
        String debugHost = C0Q6W.LJJLIIIJJIZ().getDebugHost();
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(debugHost)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(debugHost);
            sb.append(":60006/pages/announce_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D");
            strLIZIZ = StringBuilderCache.release(sb);
        }
        c07y1.LIZIZ("url", strLIZIZ);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }

    public static void LIZLLL(Context context, int i, Map map) {
        IRoom value;
        String ownerUserIdString;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        ReadOnlyProperty readOnlyProperty = C668970Q5s.z0;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        Long lValueOf = null;
        String scheme = ((HelpPageLynxConfig) readOnlyProperty.getValue(null, kPropertyArr[310])).getScheme();
        if (scheme == null) {
            scheme = "sslocal://webcast_lynxview?mask_alpha=0.5&type=popup&gravity=bottom&hide_loading=0&show_error=1&radius=12";
        }
        C07Y1 c07y1 = new C07Y1(scheme);
        String url = ((HelpPageLynxConfig) readOnlyProperty.getValue(null, kPropertyArr[310])).getUrl();
        if (url == null) {
            url = "https://tosv.byted.org/obj/gecko-internal/webcast/mono/lynx/social_help_page_common_douyin/pages/index/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
        }
        c07y1.LIZIZ("url", url);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        c07y1LIZLLL.LIZIZ("intro_type", String.valueOf(i));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        ILinkUserInfoCenter<? extends ILinkPlayerInfoBridge> linkUserInfoCenter = ((IMiddlewareBaseInteractService) ServiceManager.LJIIJ(IMiddlewareBaseInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (string = Integer.valueOf(linkUserInfoCenter.LIZJ()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("user_cnt", string);
        linkedHashMap.put("action_from", "start");
        linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry2.getKey(), (String) entry2.getValue());
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
