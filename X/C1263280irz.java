package X;

import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experiencemap.config.impl.GcConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0irz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263280irz extends AbstractC1261460ip3<C1263290is0, GcConfig> {
    public static final C1263280irz LIZLLL = new C1263280irz();

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LJI));
    }

    @Override // X.AbstractC1261460ip3
    public final C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return new C1261580ipF(C1282220jMX.LJI, abstractC1261590ipG.LIZ, abstractC1261590ipG, (Map<String, String>) null);
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) throws JSONException {
        JSONObject jSONObject;
        C1263290is0 c1263290is0 = new C1263290is0();
        c1263290is0.LIZ = j;
        c1263290is0.LIZIZ = Debug.getRuntimeStat("art.gc.gc-count");
        c1263290is0.LIZJ = Debug.getRuntimeStat("art.gc.gc-time");
        c1263290is0.LIZLLL = Debug.getRuntimeStat("art.gc.blocking-gc-count");
        c1263290is0.LJ = Debug.getRuntimeStat("art.gc.blocking-gc-time");
        if (C1261280iol.LIZ != null) {
            try {
                jSONObject = new JSONObject();
                C1263270iry.LIZ.getClass();
                jSONObject.put("gcCountV2", C1263270iry.LIZJ);
                jSONObject.put("gcTimeV2", C1263270iry.LIZLLL);
                jSONObject.put("allocGcCount", C1263270iry.LJ);
                jSONObject.put("allocGcTime", C1263270iry.LJFF);
                jSONObject.put("mainAllocGcCount", C1263270iry.LJII);
                jSONObject.put("mainWaitGcCount", C1263270iry.LJI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ja.set1.exp9.ExpMapHostMetric", "getGcInfo", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = null;
            }
            c1263290is0.LJFF = jSONObject;
        }
        return c1263290is0;
    }
}
