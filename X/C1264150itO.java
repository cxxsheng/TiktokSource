package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;

/* renamed from: X.0itO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264150itO {
    public static CrashBody LIZ(C1265600ivj c1265600ivj, String str, long j, String str2, String str3, String str4) throws JSONException {
        CrashBody crashBody = new CrashBody();
        try {
            crashBody.put("data", str4);
            crashBody.put("crash_type", CrashType.GAME.getName());
            crashBody.put("crash_time", Long.valueOf(j));
            crashBody.put("crash_name", str2);
            crashBody.put("crash_reason", str3);
            crashBody.put("crash_thread_name", str);
            crashBody.put("process_name", C442860HIb.LIZJ());
            crashBody.put("app_start_time", Long.valueOf(C1264990iuk.LIZIZ()));
            crashBody.put("upload_scene", "direct");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.gam.GameSummary", "assemblyCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
        }
        crashBody.setHeader(Header.createEventHeader(c1265600ivj, j, CrashType.GAME, Process.myPid()));
        return crashBody;
    }
}
