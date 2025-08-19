package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1477650oRk {
    public static void LIZ(InterfaceC311640C3j interfaceC311640C3j, LinkMonitorData linkMonitorData, String str, int i, Integer num, String str2, Boolean bool, Map map, int i2) {
        String str3;
        Boolean bool2 = bool;
        int i3 = i;
        Map map2 = null;
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            bool2 = null;
        }
        if ((i2 & 64) == 0) {
            map2 = map;
        }
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        LinkMonitorData linkMonitorData2 = LinkMonitorData.StartXPlayBasic;
        if (linkMonitorData2 == linkMonitorData) {
            C1477890oS8.LJ = System.currentTimeMillis();
        }
        if (Intrinsics.areEqual(bool2, Boolean.TRUE) && linkMonitorData2 == linkMonitorData) {
            C1477890oS8.LIZLLL = false;
        }
        if (Intrinsics.areEqual(bool2, Boolean.FALSE) && linkMonitorData2 == linkMonitorData) {
            C1477890oS8.LIZLLL = true;
        }
        if (LinkMonitorData.LoadXplayBasic == linkMonitorData && i3 == 0) {
            C1477890oS8.LIZLLL = true;
        }
        if (LinkMonitorData.XplayShowAndFirstFrameSuccess == linkMonitorData && !C1477890oS8.LIZLLL) {
            return;
        }
        if (bool2 != null) {
            bool2.booleanValue();
            C1477890oS8.LIZIZ = bool2.booleanValue();
        }
        if (str != null) {
            C1477890oS8.LIZJ = str;
        }
        JSONObject jSONObject = new JSONObject();
        if (C1477890oS8.LIZIZ) {
            str3 = "first";
        } else {
            str3 = "retry";
        }
        jSONObject.put("create_type", str3);
        jSONObject.put("game_id", C1477890oS8.LIZJ);
        if (num != null) {
            num.intValue();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, num.intValue());
        }
        if (str2 != null) {
            jSONObject.put("failure_reason", str2);
        }
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("duration", System.currentTimeMillis() - C1477890oS8.LJ);
        C0CKT.LJIJJLI(C0CKT.LIZ, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.INTERACT_XPLAY, i3, null, false, null, 112);
    }
}
