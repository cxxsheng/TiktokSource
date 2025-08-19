package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647790PMg {
    public static final C647790PMg LIZ = new C647790PMg();

    public final void LIZ(String step, int i, int i2, String statusMsg, Map map) {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trace, step: ");
        sb.append(step);
        sb.append(",statusCode: ");
        sb.append(i2);
        sb.append(", statusMsg: ");
        sb.append(statusMsg);
        ALogger.i("HamletAvatarTraceMonitor", StringBuilderCache.release(sb));
        if (!((Boolean) C0Q6W.I2.getValue(null, C0Q6W.LIZ[422])).booleanValue()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                Set<String> setKeySet = map.keySet();
                if (setKeySet != null) {
                    for (String str : setKeySet) {
                        jSONObject.put(str, map.get(str));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.ham3", "tra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (i != 1) {
            if (i == 2) {
                multiTraceData$TraceEvent = MultiTraceData$TraceEvent.GameAvatarEnd;
            } else {
                return;
            }
        } else {
            multiTraceData$TraceEvent = MultiTraceData$TraceEvent.GameAvatarStart;
        }
        if (multiTraceData$TraceEvent != null) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GameAvatar, multiTraceData$TraceEvent, step, i2, statusMsg, jSONObject, 64);
        }
    }
}
