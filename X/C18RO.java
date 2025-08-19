package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18RO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RO {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;

    public final void LIZIZ() {
        if (Intrinsics.areEqual(this, C18RN.LIZ)) {
            return;
        }
        long j = this.LIZLLL;
        if (j == 0) {
            j = this.LIZJ;
        }
        this.LJ = (int) (System.currentTimeMillis() - j);
    }

    public final void LIZ() {
        String str;
        if (!Intrinsics.areEqual(this, C18RN.LIZ) && (str = this.LIZ) != null) {
            Map<String, C18RO> map = C18RP.LIZ;
            C18RO c18ro = (C18RO) ((LinkedHashMap) map).get(str);
            if (c18ro != null && c18ro.LIZJ != 0 && c18ro.LJFF != -1) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("search_type", c18ro.LIZIZ);
                        jSONObject.put("pull_type", "0");
                        jSONObject.put("search_keyword", c18ro.LJIIIZ);
                        jSONObject.put("search_source_gs", 0);
                        jSONObject.put("filter_search", 0);
                        jSONObject.put("flow_net", 0);
                        jSONObject.put("impr_id", c18ro.LJII);
                        jSONObject.put("status", String.valueOf(c18ro.LJFF));
                        jSONObject.put("errorCode", c18ro.LJI);
                        jSONObject.put("itemCount", c18ro.LJIIIIZZ);
                        jSONObject.put("netCost", c18ro.LJ);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_finish", jSONObject, "com.ss.android.ugc.aweme.challenge.recommend.SearchCoreEventTracker", "com.ss.android.ugc.aweme.challenge.recommend.SearchCoreEventTracker", "end", "(Ljava/lang/String;)V", "0");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.rec2.sea364", "end", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        map = C18RP.LIZ;
                    }
                    map.remove(str);
                } catch (Throwable th) {
                    C18RP.LIZ.remove(str);
                    throw th;
                }
            }
        }
    }

    public final void LIZJ(int i) {
        if (Intrinsics.areEqual(this, C18RN.LIZ)) {
            return;
        }
        this.LJFF = i;
        if (i == 0) {
            this.LJI = 0;
        } else {
            this.LJI = 1;
        }
    }

    public C18RO(String key, String searchType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.LIZ = key;
        this.LIZIZ = searchType;
        this.LJFF = -1;
    }
}
