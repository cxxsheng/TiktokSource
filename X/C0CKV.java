package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.livelinksdk.model.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKV {
    public static final C0CKV LIZ = new C0CKV();

    public final void LIZJ(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_ext_info", str);
        LIZ(jSONObject);
        C0CKR.LJJIJ(C0CKR.LJIJJLI(), "stop_forward_stream", jSONObject);
    }

    public final void LJFF(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_ext_info", str);
        LIZ(jSONObject);
        LJII(this, "stop_forward_stream_to_rooms", jSONObject);
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        InterfaceC1162204Zt<AbstractC308590BwU> interfaceC1162204ZtAl1;
        AbstractC308590BwU value;
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtAl1 = linkRoomFightContextLIZ.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null) {
            jSONObject.put("fight_state", value.LIZIZ);
        }
        C0CKR.LIZ.LJIIZILJ(jSONObject);
    }

    public static void LIZLLL(Object obj, Object obj2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", obj);
        jSONObject.put("param", obj2);
        LIZ(jSONObject);
        C0CKR.LJJIJIL(C0CKR.LJIJJLI(), "forward_stream_state", jSONObject);
    }

    public final void LJI(Config.MixStreamType mixStreamType, Config.MixStreamType mixStreamType2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_type", mixStreamType);
        jSONObject.put("to_type", mixStreamType2);
        LIZ(jSONObject);
        LJII(this, "switch_mix_type", jSONObject);
    }

    public static void LJII(C0CKV c0ckv, String str, JSONObject jSONObject) {
        LiveTracingMonitor.EventModule eventModuleLJIJJLI = C0CKR.LJIJJLI();
        c0ckv.getClass();
        C0CKR.LJJIJIIJI(eventModuleLJIJJLI, str, jSONObject);
    }

    public final void LJ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_room_id", str);
        jSONObject.put("rtc_ext_info", str2);
        jSONObject.put("remote_rtc_ext_info", str3);
        LIZ(jSONObject);
        LJII(this, "start_forward_stream_to_rooms", jSONObject);
    }

    public final void LIZIZ(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_room_id", str);
        jSONObject.put("rtc_ext_info", str2);
        jSONObject.put("remote_rtc_ext_info", str3);
        LIZ(jSONObject);
        C0CKR.LJJIJ(C0CKR.LJIJJLI(), "start_forward_stream", jSONObject);
    }
}
