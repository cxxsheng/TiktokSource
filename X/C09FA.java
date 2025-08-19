package X;

import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.09FA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FA {
    public static boolean LJFF;
    public static String LJIIJJI;
    public static String LJIIL;
    public static boolean LJIILIIL;
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static long LIZLLL = -1;
    public static long LJ = -1;
    public static long LJI = -1;
    public static long LJII = -1;
    public static long LJIIIIZZ = -1;
    public static int LJIIIZ = -1;
    public static int LJIIJ = -1;

    public static void LIZJ() {
        if (!LJIILIIL && LIZJ == -1) {
            LIZJ = SystemClock.elapsedRealtime() - LIZ;
        }
    }

    public static void LIZLLL() {
        if (!LJIILIIL && LIZLLL == -1) {
            LIZLLL = SystemClock.elapsedRealtime() - LIZ;
        }
    }

    public static void LIZ(Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            C0YR2.LIZ(map, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            C0YR2.LIZ(map, jSONObject2);
            ApmAgent.monitorEvent("landscape_page_monitor", jSONObject, jSONObject2, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_page_monitor", jSONObject, "com.ss.android.ugc.aweme.longervideo.monitor.LandscapePageMonitor", "com.ss.android.ugc.aweme.longervideo.monitor.LandscapePageMonitor", "mob", "(Ljava/util/Map;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.mon.lan36", "m", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LJIILIIL) {
            return;
        }
        if (LJ == -1) {
            LJ = SystemClock.elapsedRealtime() - LIZ;
        } else if (LJFF) {
            LJI = (SystemClock.elapsedRealtime() - LIZ) - LJ;
        }
        if (LIZ >= 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParamIfNotNull(Scene.SCENE_SERVICE, LJIIL);
            long j = LIZIZ;
            if (j > 0) {
                eventMapBuilderNewBuilder.appendParam("enter_duration", j);
            }
            long j2 = LIZJ;
            if (j2 > 0) {
                eventMapBuilderNewBuilder.appendParam("show_duration", j2);
            }
            long j3 = LIZLLL;
            if (j3 > 0) {
                eventMapBuilderNewBuilder.appendParam("start_duration", j3);
            }
            long j4 = LJ;
            if (j4 > 0) {
                eventMapBuilderNewBuilder.appendParam("play_duration", j4);
            }
            long j5 = LJI;
            if (j5 > 0) {
                eventMapBuilderNewBuilder.appendParam("t_duration", j5);
            }
            if (LJFF) {
                eventMapBuilderNewBuilder.appendParam("source", 1);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            LIZ(mapBuilder);
        }
        LIZ = -1L;
        LIZIZ = -1L;
        LIZJ = -1L;
        LJ = -1L;
        LJI = -1L;
        LJFF = false;
        LJIILIIL = false;
        LJIIL = null;
    }
}
