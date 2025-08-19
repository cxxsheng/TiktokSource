package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nhW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448990nhW {
    public static boolean LIZ;

    public static void LIZIZ(String from) {
        String strLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        Intrinsics.checkNotNullParameter(from, "from");
        String value = new SSettingKey<String>() { // from class: X.0OpK
        }.getValue();
        if (value.length() == 0) {
            value = "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=484&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fanchor_more_panel_douyin%2Fpages%2Fstable_mode%2Ftemplate.js";
        }
        String str = value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null) {
            strLIZIZ = C279740Ar3.LIZIZ(interfaceC1162204ZtVn1.getValue().booleanValue());
        } else {
            strLIZIZ = "0";
        }
        Intrinsics.checkNotNull(str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", from), TuplesKt.to("btn_enable", strLIZIZ));
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = UriUtils.removeQueryParameter(uri, "url").buildUpon().appendQueryParameter("url", string).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        ALogger.i("AnchorStableModeScheme", string2);
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(C1621630sBy.LJI(), string2);
        }
    }

    public static void LIZ(String from) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        InterfaceC639450Ovs pushLiveStream;
        String string;
        String anchorId;
        InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
        InterfaceC1455860nsb value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn12;
        Intrinsics.checkNotNullParameter(from, "from");
        ALogger.i("AnchorStableMode", "exitStableMode");
        Room currentRoom = null;
        String str = "";
        if (C1455840nsZ.LIZ()) {
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtVn12 = roomContextLIZLLL.vn1()) != null) {
                interfaceC1162204ZtVn12.setValue(Boolean.FALSE);
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702406epDl1 = roomContextLIZLLL2.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null) {
                value.Yt0(AnchorStrategy.StableMode);
            }
            if (from.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                if (iLiveRoomService == null || (currentRoom = iLiveRoomService.getCurrentRoom()) == null || (string = Long.valueOf(currentRoom.getId()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("room_id", string);
                if (currentRoom != null && (anchorId = currentRoom.getAnchorId()) != null) {
                    str = anchorId;
                }
                linkedHashMap.put("anchor_id", str);
                linkedHashMap.put("anchor_capability_status", "low");
                linkedHashMap.put("capability_issue", "stuck");
                linkedHashMap.put("capability_button_action", "off");
                linkedHashMap.put("button_type", "stable_mode");
                linkedHashMap.put("event_page", from);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_capability_button_click", linkedHashMap, C274780Aj3.class);
                return;
            }
            return;
        }
        IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        if (iPushStreamService != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("face_extra_model_name", "");
            jSONObject.put("matting_model_name", "");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            pushLiveStream.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).broadcastPerfDowngrade(true);
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL3.vn1()) != null) {
            interfaceC1162204ZtVn1.setValue(Boolean.FALSE);
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("live_stable_mode");
    }
}
