package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308830Bws implements InterfaceC2359281HGx {
    public static final C308830Bws a = new C308830Bws();
    public static final ContextTraceLogger b = new ContextTraceLogger("LiveAdLogUtils", null);

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
        b.d("removed");
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
        b.d("added");
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) throws JSONException {
        FragmentActivity fragmentActivity;
        JSONObject currentRoomInfo;
        Long lValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "livesdk_recharge_success")) {
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            String ownerUserIdString = null;
            if (!(activityLIZLLL instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLIZLLL) == null || (currentRoomInfo = ((ILiveAdService) ServiceManager.LJIIJ(ILiveAdService.class)).getCurrentRoomInfo(fragmentActivity)) == null) {
                return;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            try {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
                    lValueOf = Long.valueOf(value2.getId());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("room_id", lValueOf);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                }
                jSONObject.put("anchor_id", ownerUserIdString);
                jSONObject.put("amount", params.get("money"));
                map.put("log_extra", currentRoomInfo.optString("log_extra"));
                map.put("value", currentRoomInfo.optString("value"));
                map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.liv375", "osenl", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).logEvent(true, "live_ad", "recharge", map);
            b.i("report ad recharge_success");
        }
    }
}
