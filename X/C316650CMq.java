package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316650CMq extends BaseMonitor {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Room LIZ;
    public final boolean LIZIZ;
    public final HashMap<LiveTracingMonitor.EventModule, C0COP> LIZJ;

    public C316650CMq(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = false;
        this.LIZJ = new HashMap<>();
    }

    public final void LJIIZILJ(JSONObject jSONObject) throws JSONException {
        String strLJIJ;
        C20933116p4 c20933116p4LJLJLJ;
        long j;
        String idStr;
        C20933116p4 c20933116p4LJLJLJ2;
        String strLJIIZILJ;
        C20933116p4 c20933116p4LJLJLJ3;
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        String str = "";
        if (c0cpaLIZ == null || (c20933116p4LJLJLJ3 = c0cpaLIZ.LJLJLJ()) == null || (strLJIJ = c20933116p4LJLJLJ3.LJIJ()) == null) {
            strLJIJ = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "channel_id", strLJIJ);
        C0CPA c0cpaLIZ2 = C0CPB.LIZ();
        if (c0cpaLIZ2 != null && (c20933116p4LJLJLJ2 = c0cpaLIZ2.LJLJLJ()) != null && (strLJIIZILJ = c20933116p4LJLJLJ2.LJIIZILJ()) != null) {
            str = strLJIIZILJ;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "linker_session_id", str);
        BaseMonitor.LJIILJJIL(jSONObject, "event_session_id", strLJIJ);
        Room room = this.LIZ;
        if (Room.isValid(room) && room != null) {
            String ownerUserIdString = "0";
            if (!Room.isValid(this.LIZ)) {
                idStr = "0";
            } else {
                idStr = room.getIdStr();
            }
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            if (Room.isValid(this.LIZ)) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", ownerUserIdString);
        }
        C0CPA c0cpaLIZ3 = C0CPB.LIZ();
        if (c0cpaLIZ3 != null && (c20933116p4LJLJLJ = c0cpaLIZ3.LJLJLJ()) != null) {
            if (c20933116p4LJLJLJ.LJJIIJ()) {
                j = 1;
            } else {
                j = 0;
            }
            BaseMonitor.LJIILIIL(jSONObject, "is_client_mixstream", j);
        }
    }

    public final void LJIJ(LiveTracingMonitor.EventModule eventModule, String sdkApiName, Map<String, ? extends Object> map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
        if (C21058017Lz.LIZJ(sdkApiName)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "sdk_api_name", sdkApiName);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        if (!z) {
            LJIIZILJ(jSONObject);
            C0COP c0cop = this.LIZJ.get(eventModule);
            if (c0cop != null) {
                c0cop.LIZIZ();
            }
        }
        HashMap map2 = new HashMap();
        map2.put("sdk_api_name", sdkApiName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtc_");
        sb.append(sdkApiName);
        map2.put("android_event_key", StringBuilderCache.release(sb));
        if (this.LIZIZ) {
            str = "2";
        } else {
            str = "3";
        }
        map2.put("role_type", str);
        C21058017Lz.LJ("ttlive_interact_sdk_api_call", eventModule, map2, jSONObject);
    }

    public final void LJIJI(LiveTracingMonitor.EventModule eventModule, String rtcCallBackName, String linkmicId, Map<String, ? extends Object> map, int i, String statusMsg) {
        String str;
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(rtcCallBackName, "rtcCallBackName");
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (C21058017Lz.LIZJ(rtcCallBackName)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "rtc_callback_name", rtcCallBackName);
        BaseMonitor.LJIILJJIL(jSONObject, "linkmic_id", linkmicId);
        LJIIZILJ(jSONObject);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        C0COP c0cop = this.LIZJ.get(eventModule);
        if (c0cop != null) {
            c0cop.LIZ();
        }
        HashMap map2 = new HashMap();
        map2.put("sdk_callback_name", rtcCallBackName);
        if (this.LIZIZ) {
            str = "2";
        } else {
            str = "3";
        }
        map2.put("role_type", str);
        C21058017Lz c21058017Lz = C21058017Lz.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback_");
        sb.append(rtcCallBackName);
        map2.put("android_event_key", StringBuilderCache.release(sb));
        c21058017Lz.LIZLLL("ttlive_interact_sdk_callback", eventModule, i, statusMsg, map2, jSONObject);
    }
}
