package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.19pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702319pq {
    public static boolean LIZ;
    public static final Bundle LIZIZ = new Bundle();
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;

    public static void LIZ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_check_sdk_to_glue_start", System.currentTimeMillis());
        }
    }

    public static void LIZIZ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_construct_sdk_to_glue_wrapper_start", System.currentTimeMillis());
        }
    }

    public static void LIZJ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_get_provider_instance_start", System.currentTimeMillis());
        }
    }

    public static void LIZLLL() {
        LJFF = System.currentTimeMillis();
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_get_type_cross_process_start", System.currentTimeMillis());
        }
    }

    public static void LJI() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_load_check_start", System.currentTimeMillis());
        }
    }

    public static void LJII() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_apply_setting_to_engine_start", System.currentTimeMillis());
        }
    }

    public static void LJIIIIZZ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_init_shm_start", System.currentTimeMillis());
        }
    }

    public static void LJIIIZ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_init_ttwebview_classloader_start", System.currentTimeMillis());
        }
    }

    public static void LJIIJ() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_load_library_start", System.currentTimeMillis());
        }
    }

    public static void LJIIJJI() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_sdk_to_glue_wrapper_start", System.currentTimeMillis());
        }
    }

    public static void LJIILIIL() {
        Bundle bundle = LIZIZ;
        synchronized (bundle) {
            bundle.putLong("tick_render_start_render_process_end", System.currentTimeMillis());
        }
    }

    public static void LJ() {
        if (LIZ) {
            Bundle bundle = LIZIZ;
            synchronized (bundle) {
                bundle.putLong("tick_init_ttwebview_end", System.currentTimeMillis());
            }
        } else {
            Bundle bundle2 = LIZIZ;
            synchronized (bundle2) {
                bundle2.putLong("tick_render_init_ttwebview_end", System.currentTimeMillis());
            }
        }
    }

    public static void LJIIL() {
        try {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = LIZIZ;
            synchronized (bundle) {
                bundle.putLong("tick_start_impl_end", System.currentTimeMillis());
                for (String str : bundle.keySet()) {
                    jSONObject.put(str, LIZIZ.get(str));
                }
            }
            EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_HOOK, Long.valueOf(LJ - LIZLLL));
            EventStatistics.LJFF(EventType.INIT_TT_WEBVIEW_TIMING.getEventCode(), jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.StartupRecorder", "onStartImplEnd", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartImplEnd with expception");
            sb.append(th.toString());
            C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
        }
    }

    public static void LJFF(boolean z) {
        LIZ = z;
        if (z) {
            Bundle bundle = LIZIZ;
            synchronized (bundle) {
                bundle.putLong("tick_init_ttwebview_start", System.currentTimeMillis());
            }
        } else {
            Bundle bundle2 = LIZIZ;
            synchronized (bundle2) {
                bundle2.putLong("tick_render_init_ttwebview_start", System.currentTimeMillis());
            }
        }
    }
}
