package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.listener.IMonitorService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765660vwH implements IMonitorService {
    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorCommonLog(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorDirectOnTimer(String str, String str2, float f) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorOnTimer(String str, String str2, float f) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorStatusRate(String str, final int i, final JSONObject jSONObject) throws JSONException, NumberFormatException {
        C1763960vtX.LIZLLL(str, i, jSONObject);
        CreativeMonitorExperiment.LJII(str, new Function1() { // from class: X.0GCf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1765660vwH c1765660vwH = this.a;
                int i2 = i;
                JSONObject jSONObject2 = jSONObject;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                c1765660vwH.getClass();
                try {
                    eventMapBuilder.appendParam("status", i2);
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.get(next).toString());
                    }
                    eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.eff36", "lam5starat4", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C1DWT.LIZIZ, e);
                    return null;
                }
            }
        });
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IMonitorService
    public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (C1763960vtX.LIZ) {
            C1763960vtX.LIZ();
            if (C1770670w4M.LIZ() != null) {
                C1770670w4M.LIZ().monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
            }
        }
    }
}
