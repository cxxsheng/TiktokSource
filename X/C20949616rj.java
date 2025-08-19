package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20949616rj extends BaseMonitor {
    public final IRoom LIZ;
    public final boolean LIZIZ;
    public final HashMap<LiveTracingMonitorKt.EventModule, InterfaceC20949716rk> LIZJ;

    public C20949616rj(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = true;
        this.LIZJ = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(JSONObject jSONObject) throws JSONException {
        String strLLIFFJFJJ;
        String strLLJJIJI;
        AbstractC20956016sl abstractC20956016sl;
        String string;
        C20991216yR c20991216yRLJLJLJ;
        long j;
        String idStr;
        C20991216yR c20991216yRLJLJLJ2;
        C20991216yR c20991216yRLJLJLJ3;
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        String strValueOf = "";
        if (interfaceC20862716diLIZJ == null || (c20991216yRLJLJLJ3 = interfaceC20862716diLIZJ.LJLJLJ()) == null || (strLLIFFJFJJ = c20991216yRLJLJLJ3.LLIFFJFJJ()) == null) {
            strLLIFFJFJJ = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "channel_id", strLLIFFJFJJ);
        BaseMonitor.LJIILJJIL(jSONObject, "event_session_id", strLLIFFJFJJ);
        InterfaceC20862716di interfaceC20862716diLIZJ2 = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ2 == null || (c20991216yRLJLJLJ2 = interfaceC20862716diLIZJ2.LJLJLJ()) == null || (strLLJJIJI = c20991216yRLJLJLJ2.LLJJIJI()) == null) {
            strLLJJIJI = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "linker_session_id", strLLJJIJI);
        IRoom iRoom = this.LIZ;
        if (!C20946316rC.LIZ(iRoom)) {
            iRoom = null;
        }
        String str = "0";
        if (iRoom != null) {
            if (!C20946316rC.LIZ(this.LIZ)) {
                idStr = "0";
            } else {
                idStr = iRoom.getIdStr();
            }
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            if (C20946316rC.LIZ(this.LIZ)) {
                strValueOf = String.valueOf(C1639270seQ.LIZ(iRoom.getOwner()));
            }
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", strValueOf);
        }
        InterfaceC20862716di interfaceC20862716diLIZJ3 = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ3 != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZJ3.LJLJLJ()) != null) {
            if (c20991216yRLJLJLJ.LJJLL()) {
                j = 1;
            } else {
                j = 0;
            }
            BaseMonitor.LJIILIIL(jSONObject, "is_client_mixstream", j);
        }
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20936616pd.LIZ();
        if (interfaceC20920216mzLIZ != null) {
            MutableLiveData mutableLiveDataCg = interfaceC20920216mzLIZ.Cg();
            if (mutableLiveDataCg != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && (string = Integer.valueOf(abstractC20956016sl.LIZJ).toString()) != null) {
                str = string;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "biz_type", str);
        }
    }

    public final void LJIJJ(String sdkApiName) throws JSONException {
        String strLLIFFJFJJ;
        String strLLJJIJI;
        String str;
        String idStr;
        C20991216yR c20991216yRLJLJLJ;
        C20991216yR c20991216yRLJLJLJ2;
        Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
        if (C20936616pd.LJFF().LIZ(sdkApiName)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "sdk_api_name", sdkApiName);
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        String strValueOf = "";
        if (interfaceC20862716diLIZJ == null || (c20991216yRLJLJLJ2 = interfaceC20862716diLIZJ.LJLJLJ()) == null || (strLLIFFJFJJ = c20991216yRLJLJLJ2.LLIFFJFJJ()) == null) {
            strLLIFFJFJJ = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "channel_id", strLLIFFJFJJ);
        BaseMonitor.LJIILJJIL(jSONObject, "event_session_id", strLLIFFJFJJ);
        InterfaceC20862716di interfaceC20862716diLIZJ2 = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ2 == null || (c20991216yRLJLJLJ = interfaceC20862716diLIZJ2.LJLJLJ()) == null || (strLLJJIJI = c20991216yRLJLJLJ.LLJJIJI()) == null) {
            strLLJJIJI = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "linker_session_id", strLLJJIJI);
        IRoom iRoom = this.LIZ;
        if (C20946316rC.LIZ(iRoom) && iRoom != null) {
            if (C20946316rC.LIZ(this.LIZ)) {
                idStr = iRoom.getIdStr();
            } else {
                idStr = "0";
            }
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            if (C20946316rC.LIZ(this.LIZ)) {
                strValueOf = String.valueOf(C1639270seQ.LIZ(iRoom.getOwner()));
            }
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", strValueOf);
        }
        HashMap map = new HashMap();
        map.put("sdk_api_name", sdkApiName);
        map.put("business_api_name", sdkApiName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rtc_");
        sb.append(sdkApiName);
        map.put("android_event_key", StringBuilderCache.release(sb));
        if (this.LIZIZ) {
            str = "2";
        } else {
            str = "3";
        }
        map.put("role_type", str);
        C20936616pd.LJFF().LIZLLL("ttlive_interact_sdk_api_call", LiveTracingMonitorKt.EventModule.MULTI_LINKER, map, jSONObject, 0L);
    }

    public final void LJIJ(LiveTracingMonitorKt.EventModule eventModule, String sdkApiName, Map<String, ? extends Object> map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
        if (C20936616pd.LJFF().LIZ(sdkApiName)) {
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
            InterfaceC20949716rk interfaceC20949716rk = this.LIZJ.get(eventModule);
            if (interfaceC20949716rk != null) {
                interfaceC20949716rk.LIZ(sdkApiName, jSONObject);
            }
        }
        HashMap map2 = new HashMap();
        map2.put("sdk_api_name", sdkApiName);
        if (C0QEJ.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("biz_");
            sb.append(sdkApiName);
            map2.put("business_api_name", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rtc_");
        sb2.append(sdkApiName);
        map2.put("android_event_key", StringBuilderCache.release(sb2));
        if (this.LIZIZ) {
            str = "2";
        } else {
            str = "3";
        }
        map2.put("role_type", str);
        C20936616pd.LJFF().LIZLLL("ttlive_interact_sdk_api_call", eventModule, map2, jSONObject, 0L);
    }

    public final void LJJ(LiveTracingMonitorKt.EventModule eventModule, String eventName, Map<String, ? extends Object> map, int i, String statusMsg, Map<String, Object> index) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(index, "index");
        if (C20936616pd.LJFF().LIZ(eventName)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        LJIIZILJ(jSONObject);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        index.put("android_event_key", eventName);
        C20936616pd.LJFF().LJ(eventName, eventModule, i, statusMsg, index, jSONObject);
    }

    public final void LJIJJLI(LiveTracingMonitorKt.EventModule eventModule, String rtcCallBackName, String linkmicId, Map<String, ? extends Object> map, int i, String statusMsg) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(rtcCallBackName, "rtcCallBackName");
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (C20936616pd.LJFF().LIZ(rtcCallBackName)) {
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
        InterfaceC20949716rk interfaceC20949716rk = this.LIZJ.get(LiveTracingMonitorKt.EventModule.MULTI_LINKER);
        if (interfaceC20949716rk != null) {
            if (eventModule == LiveTracingMonitorKt.EventModule.PK) {
                z = true;
            } else {
                z = false;
            }
            interfaceC20949716rk.LIZIZ(rtcCallBackName, linkmicId, statusMsg, jSONObject, z);
        }
        HashMap map2 = new HashMap();
        map2.put("sdk_callback_name", rtcCallBackName);
        if (this.LIZIZ) {
            str = "2";
        } else {
            str = "3";
        }
        map2.put("role_type", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback_");
        sb.append(rtcCallBackName);
        map2.put("android_event_key", StringBuilderCache.release(sb));
        C20936616pd.LJFF().LJ("ttlive_interact_sdk_callback", eventModule, i, statusMsg, map2, jSONObject);
    }
}
