package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647880PMp extends BaseMonitor {
    public static final C647880PMp LIZ = new C647880PMp();

    public static void LJIJI(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        try {
            LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarMainMixerSwitchSuccess;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            LJIIZILJ(linkMonitorData, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorMainMixerSwitchSuccess", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJIIZILJ(LinkMonitorData data, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C0CKT.LJIJJLI(C0CKT.LIZ, data, extra, LiveTracingMonitor.EventModule.HAMLET_AVATAR, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessName:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HamletAvatarFullMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C647880PMp.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (new SSettingKey<Boolean>() { // from class: X.0OpW
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            String eventTypeValue = data.getEventTypeValue();
            HashMap map = new HashMap();
            Iterator<String> itKeys = extra.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = extra.get(next);
                if (obj instanceof String) {
                    map.put(next, obj);
                } else {
                    map.put(next, obj.toString());
                }
            }
            middlewareLiveLoggerInst.sendLog(eventTypeValue, map, new Object[0]);
        }
    }
}
