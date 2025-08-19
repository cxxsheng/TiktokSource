package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167100gMr {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;

    public final void LIZ() {
        String str;
        if (!Intrinsics.areEqual(this, C1165890gKu.LIZ) && (str = this.LIZ) != null) {
            Map<String, C1167100gMr> map = C1165900gKv.LIZ;
            C1167100gMr c1167100gMr = (C1167100gMr) ((LinkedHashMap) map).get(str);
            if (c1167100gMr != null && c1167100gMr.LIZIZ != 0 && c1167100gMr.LIZLLL != -1) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("search_type", "sug");
                        jSONObject.put("pull_type", "0");
                        jSONObject.put("search_keyword", c1167100gMr.LIZ);
                        jSONObject.put("search_source_gs", 0);
                        jSONObject.put("filter_search", 0);
                        jSONObject.put("flow_net", 0);
                        jSONObject.put("impr_id", c1167100gMr.LJFF);
                        jSONObject.put("status", String.valueOf(c1167100gMr.LIZLLL));
                        jSONObject.put("errorCode", c1167100gMr.LJ);
                        jSONObject.put("itemCount", c1167100gMr.LJI);
                        jSONObject.put("netCost", 0);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_finish", jSONObject, "com.ss.android.ugc.aweme.search.monitor.SearchCoreSugEventTracker", "com.ss.android.ugc.aweme.search.monitor.SearchCoreSugEventTracker", "end", "(Ljava/lang/String;)V", "0");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.sea421", "end", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        map = C1165900gKv.LIZ;
                    }
                    map.remove(str);
                } catch (Throwable th) {
                    C1165900gKv.LIZ.remove(str);
                    throw th;
                }
            }
        }
    }

    public C1167100gMr(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZLLL = -1;
    }
}
