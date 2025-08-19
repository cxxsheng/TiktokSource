package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.075t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18486075t {
    public final HashMap<String, String> LIZ;

    public final void LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.put("action_type", str);
        }
    }

    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.put("enter_from_merge", str);
        }
    }

    public final void LJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.put("enter_method", str);
        }
    }

    public final void LJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.put("is_other_channel", str);
        }
    }

    public final void LJIIIIZZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.put("group_id", str);
        }
    }

    public final void LIZIZ(Map map) {
        if (map != null) {
            Object obj = map.get("value");
            Object obj2 = map.get("log_extra");
            if (obj != null && obj2 != null) {
                this.LIZ.put("aweme_ad_type", "dou_plus");
                this.LIZ.put("creative_id", obj.toString());
                this.LIZ.put("log_extra", obj2.toString());
            }
        }
    }

    public final void LIZJ(Map map) {
        if (map != null) {
            Object obj = map.get("value");
            Object obj2 = map.get("log_extra");
            if (obj != null && obj2 != null) {
                this.LIZ.put("aweme_ad_type", "effect_ad");
                this.LIZ.put("creative_id", obj.toString());
                this.LIZ.put("log_extra", obj2.toString());
            }
        }
    }

    public final void LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("creativeID");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString("creative_id");
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    this.LIZ.put("creative_id", strOptString);
                }
                String strOptString2 = jSONObject.optString("logExtra");
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = jSONObject.optString("log_extra");
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.LIZ.put("log_extra", strOptString2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.com2.ecc6", "seieslivefadtraexserk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJII(Map<String, String> map) {
        if (map != null) {
            String str = map.get("search_id");
            String str2 = map.get("search_type");
            String str3 = map.get("search_params");
            if (str != null && str2 != null) {
                this.LIZ.put("search_id", str);
                this.LIZ.put("search_type", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("search_params", str3);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.com2.ecc6", "seseap", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LIZ.put("live_tracker_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }

    public C18486075t(InterfaceC18487075u interfaceC18487075u) {
        String strValueOf;
        HashMap<String, String> map = new HashMap<>();
        this.LIZ = map;
        String str = "0";
        if (interfaceC18487075u == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(interfaceC18487075u.getId());
        }
        map.put("room_id", strValueOf);
        map.put("request_id", ((IMiddlewareRoomFilter) MiddlewareLiveLogger.inst().getFilter(Room.class)).getRoomRequestId(strValueOf));
        if (interfaceC18487075u != null) {
            if (interfaceC18487075u.getOwner() != null) {
                map.put("anchor_id", interfaceC18487075u.getOwner().getUserId());
            }
            if (!TextUtils.isEmpty(interfaceC18487075u.getRequestId())) {
                map.put("request_id", interfaceC18487075u.getRequestId());
            }
            if (interfaceC18487075u.getOwner() != null && interfaceC18487075u.getOwner().isFollowing()) {
                str = ProfileManager.VERSION;
            }
            map.put("follow_status", str);
        }
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("_param_live_platform", "live");
        map.put("device_id", ((IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class)).getServerDeviceId());
        if (interfaceC18487075u instanceof Room) {
            Room room = (Room) interfaceC18487075u;
            if (room.isMergeVSRoom()) {
                LiveVSLog.p.getClass();
                map.putAll(C930870aDq.LIZIZ(room).LIZ());
            }
        }
    }
}
