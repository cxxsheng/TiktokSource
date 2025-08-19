package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabRequestSplitOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.util.Status;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933550aIA {
    public static int LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;
    public static int LJIILIIL;
    public static long LJIILJJIL;
    public static long LJIILL;
    public static int LJIJ;
    public static int LJIJI;
    public static int LJIJJ;
    public static int LJIJJLI;
    public static Status LJJI;
    public static Status LJJIFFI;
    public static int LJJII;
    public static String LJJIII;
    public static String LJJIIJ;
    public static boolean LJJIIJZLJL;
    public static boolean LJJIIZ;
    public static boolean LJJIIZI;
    public static boolean LJJIJ;
    public static String LJJIJIIJI;
    public static int LJJIJIIJIL;
    public static long LJJIJIL;
    public static long LJJIJL;
    public static long LJJIJLIJ;
    public static long LJJIL;
    public static long LJJIZ;
    public static long LJJJ;
    public static long LJJJI;
    public static final String LJJJIL;
    public static final TransmitHandler LJJJJ;
    public static final RunnableC933680aIN LJJJJI;
    public static long LJJJJIZL;
    public static long LJJJJJ;
    public static long LJJJJJL;
    public static long LJJJJL;
    public static boolean LJJJJLI;
    public static final C933550aIA LIZ = new C933550aIA();
    public static String LJIILLIIL = "";
    public static String LJIIZILJ = "";
    public static String LJIL = "";
    public static String LJJ = "";

    public static void LJFF() {
        if (LJJIL <= 0) {
            LJJIL = SystemClock.elapsedRealtime() - LIZJ;
        }
    }

    public static void LIZ() {
        if (LIZLLL <= 0) {
            LIZLLL = SystemClock.elapsedRealtime() - LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("firstFrame:");
            sb.append(LIZLLL);
            C932530aGW.LJ("LiveTabOnePageMonitor", StringBuilderCache.release(sb));
            LJII();
        }
    }

    public static void LJII() {
        long jLongValue;
        Long l = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(LIZLLL), Long.valueOf(LJ), Long.valueOf(LJFF), Long.valueOf(LJI)}));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        LJII = jLongValue;
    }

    static {
        String str;
        Status status = Status.DEFAULT_STATUS;
        LJJI = status;
        LJJIFFI = status;
        LJJIII = "";
        LJJIIJ = "";
        LJJIJIIJI = "";
        LJJIJIIJIL = -1;
        LJJIJIL = -1L;
        LJJIJL = -1L;
        if (C932210aG0.LJFF()) {
            str = "native";
        } else {
            str = "kmp";
        }
        LJJJIL = str;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveTabOnePageMonitor_<clinit>_uiHandler");
        LJJJJ = transmitHandler;
        LJJJJI = RunnableC933680aIN.a;
        LJJJJIZL = SystemClock.elapsedRealtime();
        LJJJJJ = -1L;
    }

    public static void LJI() {
        Object obj;
        Object obj2;
        boolean z;
        if (LJJIIZI || LIZJ <= 0) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("first_frame", String.valueOf(LIZLLL));
        map.put("load_offen_time", String.valueOf(LJ));
        map.put("load_paster_time", String.valueOf(LJFF));
        map.put("load_tabs_time", String.valueOf(LJI));
        map.put("total_time", String.valueOf(LJII));
        map.put("preview_data", String.valueOf(LJIIJ));
        map.put("often_watch_data", String.valueOf(LJIIJJI));
        map.put("paster_data", String.valueOf(LJIIL));
        map.put("tabs_data", String.valueOf(LJIILIIL));
        map.put("net_cost_time", String.valueOf(LJIILJJIL));
        map.put("log_id", LJIILLIIL);
        map.put("status_code", String.valueOf(LJIJ));
        map.put("error_code", String.valueOf(LJIJJ));
        map.put("error_msg", LJIL);
        map.put("status", LJJI.getDes());
        map.put("tab_id", String.valueOf(LJJII));
        map.put("tab_name", LJJIII);
        map.put("enter_method", LJJIIJ);
        boolean z2 = LJJIIJZLJL;
        String str = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("use_boot_preload", obj);
        if (!LJJIJ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("view_hit_cache", obj2);
        map.put("report_interval", String.valueOf(SystemClock.elapsedRealtime() - LIZJ));
        String str2 = LJJIJIIJI;
        if (str2.length() == 0) {
            str2 = "0";
        }
        map.put("personal_strategy", str2);
        map.put("has_create_times", String.valueOf(LIZIZ));
        map.put("tab_title_init_type", LJJJIL);
        map.put("live_refresh_time", String.valueOf(LJJIJLIJ));
        map.put("tab_show_time", String.valueOf(LJJIL));
        map.put("measure_time", String.valueOf(LJJIZ));
        map.put("recompose_time", String.valueOf(LJJJ));
        map.put("kmp_view_load_time", String.valueOf(LJJJI));
        map.put("time_since_last_create", String.valueOf(LJJJJJ));
        if (LiveTabRequestSplitOptSetting.LIZ()) {
            map.put("net_cost_time_revisit", String.valueOf(LJIILL));
            map.put("log_id_revisit", LJIIZILJ);
            map.put("status_code_revisit", String.valueOf(LJIJI));
            map.put("error_code_revisit", String.valueOf(LJIJJLI));
            map.put("error_msg_revisit", LJJ);
            map.put("status_revisit", LJJIFFI.getDes());
            if (!LJJIIZ) {
                str = "0";
            }
            map.put("use_boot_preload_revisit", str);
        }
        int i = LJJIJIIJIL;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("first_show_skylight_open", String.valueOf(i));
        }
        long j = LJJIJL;
        if (j >= 0) {
            map.put("first_skylight_manual_open_gap_time", String.valueOf(j));
        }
        long j2 = LJJJJL;
        if (j2 > 0) {
            map.put("common_view_load_time", String.valueOf(j2));
        }
        LJJIIZI = true;
        QmiHandler.removeCallbacks2(LJJJJ, LJJJJI);
        if (LiveTabPerformanceOptSetting.LIZ(16)) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0aIE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C933550aIA c933550aIA = C933550aIA.LIZ;
                    HashMap<String, String> map2 = map;
                    c933550aIA.getClass();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("live_tab_one_page_enter_monitor", map2, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabOnePageMonitor", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabOnePageMonitor", "realReport", "(Ljava/util/HashMap;)V", "0");
                }
            });
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("live_tab_one_page_enter_monitor", map, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabOnePageMonitor", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabOnePageMonitor", "realReport", "(Ljava/util/HashMap;)V", "0");
        }
    }

    public static void LJ(String str) {
        if (LJJIJIIJI.length() <= 0 && str.length() > 0) {
            LJJIJIIJI = str;
        }
    }

    public static void LIZIZ(C933520aI7 c933520aI7, Exception error) {
        RefreshMethod refreshMethod;
        RequestSourceType requestSourceType;
        Intrinsics.checkNotNullParameter(error, "error");
        RequestSourceType requestSourceType2 = null;
        if (c933520aI7 != null) {
            refreshMethod = c933520aI7.LIZ;
        } else {
            refreshMethod = null;
        }
        if (refreshMethod == RefreshMethod.REFRESH_AUTO) {
            if (c933520aI7 != null) {
                requestSourceType = c933520aI7.LJ;
            } else {
                requestSourceType = null;
            }
            if (requestSourceType == RequestSourceType.SPLIT_REVISIT) {
                LJJ = C444680HPb.LIZ(2, error);
                LJJIFFI = Status.REVISIT_ERROR;
                return;
            }
            if (c933520aI7 != null) {
                requestSourceType2 = c933520aI7.LJ;
            }
            if (requestSourceType2 != RequestSourceType.SPLIT_FEED) {
                return;
            }
            LJIL = C444680HPb.LIZ(2, error);
            LJJI = Status.DATA_ERROR;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0149 A[PHI: r2
      0x0149: PHI (r2v5 java.util.LinkedHashMap) = 
      (r2v8 java.util.LinkedHashMap)
      (r2v9 java.util.LinkedHashMap)
      (r2v7 java.util.LinkedHashMap)
      (r2v7 java.util.LinkedHashMap)
      (r2v7 java.util.LinkedHashMap)
      (r2v7 java.util.LinkedHashMap)
     binds: [B:17:0x0034, B:19:0x003a, B:51:0x00cd, B:53:0x00d3, B:55:0x00d9, B:57:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C933520aI7 r9, com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse r10) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C933550aIA.LIZLLL(X.0aI7, com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse):void");
    }

    public static void LIZJ(C933520aI7 c933520aI7, C933170aHY oldData, boolean z, C2005307ma c2005307ma) {
        RefreshMethod refreshMethod;
        RequestSourceType requestSourceType;
        int iIntValue;
        String second;
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        RequestSourceType requestSourceType2 = null;
        if (c933520aI7 != null) {
            refreshMethod = c933520aI7.LIZ;
        } else {
            refreshMethod = null;
        }
        if (refreshMethod == RefreshMethod.REFRESH_AUTO) {
            if (c933520aI7 != null) {
                requestSourceType = c933520aI7.LJ;
            } else {
                requestSourceType = null;
            }
            if (requestSourceType == RequestSourceType.SPLIT_REVISIT) {
                if (LJIIIZ <= 0) {
                    if (c2005307ma != null) {
                        LJIIIZ = SystemClock.elapsedRealtime();
                        Pair<Integer, String> pair = c2005307ma.LIZ;
                        if (pair != null) {
                            iIntValue = pair.getFirst().intValue();
                        } else {
                            iIntValue = -1;
                        }
                        LJJII = iIntValue;
                        Pair<Integer, String> pair2 = c2005307ma.LIZ;
                        if (pair2 == null || (second = pair2.getSecond()) == null) {
                            second = "";
                        }
                        LJJIII = second;
                        LJJIIZ = z;
                        return;
                    }
                    LJIIIZ = SystemClock.elapsedRealtime();
                    C0APH c0aph = oldData.LJ;
                    if (c0aph == null) {
                        return;
                    }
                    LJJII = c0aph.LIZ;
                    String name = c0aph.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    LJJIII = name;
                    LJJIIZ = z;
                    return;
                }
                return;
            }
            if (c933520aI7 != null) {
                requestSourceType2 = c933520aI7.LJ;
            }
            if (requestSourceType2 != RequestSourceType.SPLIT_FEED || LJIIIIZZ > 0) {
                return;
            }
            LJIIIIZZ = SystemClock.elapsedRealtime();
            C0APH c0aph2 = oldData.LJ;
            if (c0aph2 == null) {
                return;
            }
            LJJII = c0aph2.LIZ;
            String name2 = c0aph2.LIZJ;
            Intrinsics.checkNotNullExpressionValue(name2, "name");
            LJJIII = name2;
            LJJIIJZLJL = z;
        }
    }
}
