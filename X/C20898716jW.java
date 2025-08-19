package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898716jW {
    public final InterfaceC20901816k1 LIZ;

    public C20898716jW(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tag", tag);
        LIZLLL(0, 1, "lynx_init_when_destroyed", tag, linkedHashMap);
    }

    public final void LIZJ(int i, boolean z) {
        int i2;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        if (z) {
            str = "pk_stuck";
        } else {
            str = "penal_stuck";
        }
        LIZLLL(i2, Integer.valueOf(i), "pk_time_stuck", str, linkedHashMap);
    }

    public static void LIZ(C20912516lk c20912516lk, Map map) {
        InterfaceC20910516lQ interfaceC20910516lQ = c20912516lk.LIZ;
        if (interfaceC20910516lQ != null) {
            map.put("start_time_ms", Long.valueOf(interfaceC20910516lQ.getStartTimeMs()));
            map.put("pk_duration", Long.valueOf(interfaceC20910516lQ.getDuration()));
            map.put("punish_start_time_ms", Long.valueOf(interfaceC20910516lQ.getPunishStartTimeMs()));
            map.put("punish_duration", Long.valueOf(interfaceC20910516lQ.getPunishDuration()));
            map.put("punish_optimize_on", Boolean.valueOf(interfaceC20910516lQ.getPunishOptimizeOn()));
            map.put("cur_server_time", Long.valueOf(C946800adX.LIZIZ()));
        }
    }

    public final void LIZLLL(int i, Integer num, String str, String str2, Map map) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        LiveTracingMonitorKt.EventModule eventModule;
        JSONObject jSONObject = new JSONObject(new HashMap(map));
        HashMap map2 = new HashMap();
        map2.put("android_event_key", str);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            if (num != null && num.intValue() == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            interfaceC20945216r1LLFII.LIZJ(str, eventModule, i, str2, map2, jSONObject, null, null);
        }
    }
}
