package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0kcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330500kcP {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static int LJIILIIL;

    public static void LIZ() {
        LIZ = 0L;
        LIZIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0L;
        LJFF = 0L;
        LJI = 0L;
        LJII = 0L;
        LJIIIIZZ = 0L;
        LJIILIIL = 0;
        LJIIJJI = false;
        LJIIL = false;
        LJIIJ = false;
        LJIIIZ = false;
    }

    public static void LIZLLL() {
        if (LJIIJ && LJIIIZ) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("header_status", Boolean.valueOf(LJIIJJI));
            eventMapBuilder.appendParam("list_status", Boolean.valueOf(LJIIL));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_detail_network_status", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.metrics.Statistician", "com.ss.android.ugc.aweme.metrics.Statistician", "submitNetStatusInternal", "()V", "0");
        }
    }

    public static void LIZIZ() {
        if (LIZ != 0 && LIZLLL != 0 && LJ != 0 && LJII != 0 && LJIIIIZZ != 0) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("header_render_time", LIZLLL - LIZ);
            eventMapBuilder.appendParam("header_network_time", LJII);
            eventMapBuilder.appendParam("list_render_time", LJ - LIZ);
            eventMapBuilder.appendParam("list_network_time", LJIIIIZZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_detail_refresh_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.metrics.Statistician", "com.ss.android.ugc.aweme.metrics.Statistician", "submitInternal", "()V", "0");
        }
    }

    public static void LIZJ(boolean z) {
        if (!LJIIJ) {
            LJIIL = z;
            LJIIJ = true;
            LIZLLL();
        }
    }
}
