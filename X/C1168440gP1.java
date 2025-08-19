package X;

import bolts.Task;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168440gP1 {
    public static C1168460gP3 LIZ;
    public static C1168380gOv LIZIZ;
    public static C1167380gNJ LIZJ;
    public static C1167340gNF LIZLLL;
    public static int LJ;
    public static final long LJFF = C997103oM.LIZ.LJIIIIZZ;
    public static long LJI;

    public static void LIZ() {
        C1168460gP3 c1168460gP3 = LIZ;
        if (c1168460gP3 != null) {
            Intrinsics.checkNotNull(c1168460gP3);
            if (c1168460gP3.LIZ != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1168460gP3 c1168460gP32 = LIZ;
                Intrinsics.checkNotNull(c1168460gP32);
                final int i = (int) (jCurrentTimeMillis - c1168460gP32.LIZ);
                C1168460gP3 c1168460gP33 = LIZ;
                Intrinsics.checkNotNull(c1168460gP33);
                c1168460gP33.getClass();
                C1168460gP3 c1168460gP34 = LIZ;
                Intrinsics.checkNotNull(c1168460gP34);
                c1168460gP34.getClass();
                C1168460gP3 c1168460gP35 = LIZ;
                Intrinsics.checkNotNull(c1168460gP35);
                c1168460gP35.getClass();
                C1168460gP3 c1168460gP36 = LIZ;
                Intrinsics.checkNotNull(c1168460gP36);
                c1168460gP36.getClass();
                C1168460gP3 c1168460gP37 = LIZ;
                Intrinsics.checkNotNull(c1168460gP37);
                final long j = c1168460gP37.LIZ;
                C1168460gP3 c1168460gP38 = LIZ;
                Intrinsics.checkNotNull(c1168460gP38);
                c1168460gP38.getClass();
                C1168460gP3 c1168460gP39 = LIZ;
                Intrinsics.checkNotNull(c1168460gP39);
                c1168460gP39.getClass();
                final C1168380gOv c1168380gOv = LIZIZ;
                Task.callInBackground(new Callable() { // from class: X.0gOz
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cost", i);
                        jSONObject.put("netCost", 0);
                        jSONObject.put("status", 0);
                        jSONObject.put("triggerNetStart", 0L);
                        jSONObject.put("triggerStart", j);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("netLogId", (Object) null);
                        jSONObject2.put("errorMsg", (Object) null);
                        SearchCrossPlatformServiceImpl.LIZ().LJII("search_intermediate_show_monitor", "open_search_square");
                        jSONObject.put("netLogId", (Object) null);
                        jSONObject.put("errorMsg", (Object) null);
                        C1168380gOv c1168380gOv2 = c1168380gOv;
                        if (c1168380gOv2 != null) {
                            jSONObject.put("how_long_have_app_launched", c1168380gOv2.LJIILIIL - C1168440gP1.LJFF);
                            long j2 = c1168380gOv2.LJIIL;
                            if (j2 != 0) {
                                jSONObject.put("before_intent_start", c1168380gOv2.LJIILIIL - j2);
                            }
                            jSONObject.put("first_frame", c1168380gOv2.LJIIJJI - c1168380gOv2.LJIILIIL);
                            jSONObject.put("before_container", c1168380gOv2.LJ - c1168380gOv2.LJIILIIL);
                            jSONObject.put("container_init", c1168380gOv2.LJFF - c1168380gOv2.LJ);
                            jSONObject.put("container_engine", c1168380gOv2.LJII - c1168380gOv2.LJI);
                            jSONObject.put("global_props", c1168380gOv2.LJIIIZ - c1168380gOv2.LJIIIIZZ);
                            jSONObject.put("type", c1168380gOv2.LJIL);
                            jSONObject.put("page_show_time", C1168440gP1.LJ);
                            jSONObject.put("lynx_load_model_success", c1168380gOv2.LIZIZ - c1168380gOv2.LIZLLL);
                            jSONObject.put("kit_view_create", c1168380gOv2.LIZJ - c1168380gOv2.LIZIZ);
                            jSONObject.put("lynx_load_success", c1168380gOv2.LIZ - c1168380gOv2.LIZJ);
                            jSONObject.put("lynx_render_cost", c1168380gOv2.LIZ - c1168380gOv2.LIZLLL);
                            jSONObject.put("start_to_activity_create", c1168380gOv2.LJIILJJIL - c1168380gOv2.LJIILIIL);
                            jSONObject.put("activity_create", c1168380gOv2.LJIILL);
                            jSONObject.put("start_to_activity_start", c1168380gOv2.LJIILLIIL - c1168380gOv2.LJIILIIL);
                            jSONObject.put("activity_start", c1168380gOv2.LJIIZILJ);
                            jSONObject.put("start_to_activity_resume", c1168380gOv2.LJIJ - c1168380gOv2.LJIILIIL);
                            jSONObject.put("activity_resume", c1168380gOv2.LJIJI);
                            jSONObject.put("activity_resume_to_fragment_create", c1168380gOv2.LJIJJ - c1168380gOv2.LJIJ);
                            jSONObject.put("intermediate_fragment", c1168380gOv2.LJIJJLI);
                            jSONObject.put("fragment_created_to_lynx_load", c1168380gOv2.LIZLLL - (c1168380gOv2.LJIJJ + c1168380gOv2.LJIJJLI));
                        }
                        TerminalMonitor.monitorCommonLog("search_intermediate_show_monitor", jSONObject);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_intermediate_show_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.SearchIntermediatePageShowEventTracker", "com.ss.android.ugc.aweme.discover.metrics.SearchIntermediatePageShowEventTracker$end$1", "call", "()V", "0");
                        Lazy lazy = SearchTools.LIZ;
                        if (SearchTools.LJIJ()) {
                            Log.e("intermediate_wcq", "search_intermediate_show_monitor: " + jSONObject);
                        }
                        return Unit.INSTANCE;
                    }
                });
                LIZ = null;
                LIZIZ = null;
            }
        }
    }
}
