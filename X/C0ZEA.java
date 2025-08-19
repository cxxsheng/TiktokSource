package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZEA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEA {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public final Map<String, Object> LJIIIIZZ;

    public final void LIZIZ() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C0Z7O.LIZ)) {
            return;
        }
        if (this.LIZLLL != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZLLL);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJI = iCurrentTimeMillis;
    }

    public final void LIZ() throws JSONException {
        if (Intrinsics.areEqual(this, C0Z7O.LIZ)) {
            return;
        }
        try {
            this.LJ = (int) (System.currentTimeMillis() - this.LIZIZ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_duration", this.LJ);
            jSONObject.put("status", this.LJII);
            jSONObject.put("draw_duration", this.LJFF);
            jSONObject.put("loading_duration", this.LJI);
            jSONObject.put("tab_label_name", this.LIZ);
            jSONObject.put("is_fullscreen", C697600RHv.LIZ);
            for (Map.Entry entry : ((LinkedHashMap) this.LJIIIIZZ).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_trigger_loadmore_monitor", jSONObject, "com.ss.ugc.android.cachalot.common.monitor.LoadMoreRecordEvent", "com.ss.ugc.android.cachalot.common.monitor.LoadMoreRecordEvent", "end", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.mon.loa24", "end", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C0ZEA(String tabLabelName) {
        Intrinsics.checkNotNullParameter(tabLabelName, "tabLabelName");
        this.LIZ = tabLabelName;
        this.LJII = -1;
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
