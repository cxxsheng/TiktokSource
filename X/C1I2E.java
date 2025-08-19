package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I2E, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2E {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;

    public final void LIZ() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1I2H.LIZ)) {
            return;
        }
        if (this.LIZJ != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZJ);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJ = iCurrentTimeMillis;
    }

    public final void LIZIZ() throws JSONException {
        int i;
        if (Intrinsics.areEqual(this, C1I2H.LIZ) || this.LJI != 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_until_show_duration", this.LJFF);
            jSONObject.put("load_duration", this.LIZLLL);
            if (this.LJ == 0) {
                i = 0;
            } else {
                i = 1;
            }
            jSONObject.put("has_loading", i);
            jSONObject.put("tab_label_name", this.LIZ);
            jSONObject.put("search_id", this.LJII);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_loadmore_show", jSONObject, "com.ss.ugc.android.cachalot.common.monitor.LoadMoreShowRecordEvent", "com.ss.ugc.android.cachalot.common.monitor.LoadMoreShowRecordEvent", "postEvent", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.mon.loa25", "poe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C1I2E(String tabLabelName) {
        Intrinsics.checkNotNullParameter(tabLabelName, "tabLabelName");
        this.LIZ = tabLabelName;
        this.LJI = -1;
    }
}
