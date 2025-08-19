package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0UqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789040UqZ {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static int LIZJ = 5;
    public static final ConcurrentHashMap<String, Long> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LJ = new ConcurrentHashMap<>();

    public static void LIZJ() throws JSONException {
        int i = 1;
        try {
            LIZ = true;
            C997103oM.LIZ.getClass();
            if (!C1259950imc.LJIIJJI()) {
                i = 2;
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Object> entry : LJ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("cold_boot_use_cache", 2);
            jSONObject.put("launch_network_status", LIZJ);
            jSONObject.put("is_new_user", i);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("first_video_tab_show_time", jSONObject, "com.ss.android.ugc.aweme.logger.VideoTabLogger", "com.ss.android.ugc.aweme.logger.VideoTabLogger", "report", "()V", "0");
            LIZLLL.clear();
            LJ.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log3.VideoTabLogger", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (LIZ) {
            return;
        }
        if (Intrinsics.areEqual(stage, "video_tab_feed_total")) {
            LIZIZ = true;
        }
        if (!LIZIZ) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZLLL;
        if (concurrentHashMap.get(stage) != null) {
            return;
        }
        concurrentHashMap.put(stage, Long.valueOf(SystemClock.uptimeMillis()));
    }

    public static void LIZIZ(String stage) {
        Long l;
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (LIZ || !LIZIZ) {
            return;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = LJ;
        if (concurrentHashMap.get(stage) == null && (l = LIZLLL.get(stage)) != null && !concurrentHashMap.containsKey(stage)) {
            concurrentHashMap.put(stage, Long.valueOf(SystemClock.uptimeMillis() - l.longValue()));
        }
    }
}
