package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.dumper.MemoryInfo;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264120itL {
    public static CrashBody LIZ(C1265600ivj c1265600ivj, String str, long j, String str2, Map map, Map map2) throws JSONException {
        CrashBody crashBody = new CrashBody();
        try {
            if (c1265600ivj.getBodyDumper() != null) {
                C1265410ivQ.LIZLLL(crashBody.getJson(), ((C1265380ivN) c1265600ivj.getBodyDumper()).LIZJ(CrashType.DART));
            }
            crashBody.put("is_dart", 1);
            crashBody.put("data", str2);
            crashBody.put("crash_time", Long.valueOf(j));
            crashBody.put("crash_thread_name", str);
            crashBody.put("process_name", C442860HIb.LIZJ());
            crashBody.put("app_start_time", Long.valueOf(C1264990iuk.LIZIZ()));
            crashBody.put("upload_scene", "direct");
            MemoryInfo.LIZIZ(crashBody.getJson(), null);
            Scraps.pushTo(crashBody.getJson());
            if (map != null) {
                JSONObject jSONObject = new JSONObject();
                C1265410ivQ.LJIIJ(map, jSONObject);
                if (map2 != null) {
                    C1265410ivQ.LJIIJ(map2, jSONObject);
                }
                crashBody.put("custom", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dart.DartSummary", "assemblyCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
        }
        crashBody.setHeader(Header.createEventHeader(c1265600ivj, j, CrashType.DART, Process.myPid()));
        return crashBody;
    }
}
