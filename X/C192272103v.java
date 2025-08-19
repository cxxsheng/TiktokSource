package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.103v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192272103v {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static boolean LJIIL;
    public static int LJIILIIL;
    public static int LJIILL;
    public static String LJ = "";
    public static int LJIIJJI = 3;
    public static final Map<String, Object> LJIILJJIL = new LinkedHashMap();
    public static boolean LJIILLIIL = true;

    public static void LIZJ() {
        LJ = "";
        LIZ = 0L;
        LIZIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJFF = 0L;
        LJI = 0L;
        LJII = 0L;
        LJIIIIZZ = 0L;
        LJIIJ = 0L;
        LJIIJJI = 3;
        LJIILIIL = 0;
        ((LinkedHashMap) LJIILJJIL).clear();
        LJIILL = 0;
        LJIIIZ = 0L;
        LJIIL = false;
    }

    public static void LIZIZ() {
        if (LJIILL >= ((Number) LIZ(1, 2)).intValue()) {
            long jLongValue = ((Number) LIZ(Long.valueOf(LIZJ), Long.valueOf(LIZLLL))).longValue();
            long jLongValue2 = ((Number) LIZ(Long.valueOf(LJII), Long.valueOf(LJI))).longValue();
            long jLongValue3 = ((Number) LIZ(Long.valueOf(LJIIIIZZ), Long.valueOf(LJIIIZ))).longValue();
            if (LIZ > 0 && LIZIZ > 0 && LIZJ > 0 && jLongValue > 0 && jLongValue2 > 0 && jLongValue3 > 0 && LJIIJ > 0 && (!LJIILJJIL.isEmpty())) {
                long jLongValue4 = ((Number) LIZ(Long.valueOf(LIZJ), Long.valueOf(LIZLLL))).longValue();
                long jLongValue5 = ((Number) LIZ(Long.valueOf(LJII), Long.valueOf(LJI))).longValue();
                String str = (String) LIZ(UGCMonitor.TYPE_VIDEO, UGCMonitor.EVENT_COMMENT);
                long jLongValue6 = ((Number) LIZ(Long.valueOf(LJIIIIZZ), Long.valueOf(LJIIIZ))).longValue();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJ);
                eventMapBuilderNewBuilder.appendParam("total_duration", jLongValue6 - LJFF);
                eventMapBuilderNewBuilder.appendParam("before_request_duration", LIZIZ - LJFF);
                eventMapBuilderNewBuilder.appendParam("request_lynx_duration", LIZ - LIZIZ);
                eventMapBuilderNewBuilder.appendParam("before_load_lynx_duration", LJIIJ - LIZ);
                eventMapBuilderNewBuilder.appendParam("before_load_tab_duration", jLongValue5 - LIZ);
                eventMapBuilderNewBuilder.appendParam("request_tab_duration", jLongValue4 - LIZIZ);
                eventMapBuilderNewBuilder.appendParam("cover_duration", LJIIIIZZ - LJII);
                eventMapBuilderNewBuilder.appendParam("comment_duration", LJIIIZ - LJI);
                eventMapBuilderNewBuilder.appendParam("is_retry", LJIIL ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("tab_name", str);
                eventMapBuilderNewBuilder.appendParam("has_video", LJIILLIIL ? 1 : 0);
                for (Map.Entry entry : ((LinkedHashMap) LJIILJJIL).entrySet()) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("book_launch_statistics", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookLaunchStatistics", "com.bytedance.ies.ugc.aweme.book.book.helper.BookLaunchStatistics", "report", "()V", "0");
                LIZJ();
            }
        }
    }

    public static Object LIZ(Object obj, Object obj2) {
        if (LJIILIIL != 0) {
            return obj2;
        }
        return obj;
    }
}
