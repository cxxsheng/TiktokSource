package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906590zba {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_fcp_from_last_chunk_duration", String.valueOf(l));
    }

    public static void LIZIZ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_fcp_from_open_page_duration", String.valueOf(l));
    }

    public static void LIZLLL(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_main_thread_occupy_duration", String.valueOf(l));
    }

    public static void LJ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_pre_load_duration", String.valueOf(l));
    }

    public static void LJFF(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_switch_main_duration", String.valueOf(l));
    }

    public static void LJI(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_template_parse_duration", String.valueOf(l));
    }

    public static void LJII(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_template_render_duration", String.valueOf(l));
    }

    public static void LJIIIIZZ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_bind_total_duration", String.valueOf(l));
    }

    public static void LJIIIZ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_view_bind_duration", String.valueOf(l));
    }

    public static void LJIIJ(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_view_render_duration", String.valueOf(l));
    }

    public static void LJIIJJI(C1906590zba c1906590zba, Long l) {
        Map<String, String> map = c1906590zba.LIZ;
        if (l == null) {
            l = null;
        }
        map.put("card_worker_thread_duration", String.valueOf(l));
    }

    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, String.valueOf(obj));
    }
}
