package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import org.json.JSONObject;

/* renamed from: X.10i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19360910i4 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Long l, Long l2) {
        if (l != null && l2 != null && l.longValue() > 0 && l2.longValue() > 0 && l.longValue() >= l2.longValue()) {
            return l.longValue() - l2.longValue();
        }
        return -1L;
    }

    public static void LIZJ(C19361010i5 c19361010i5, long j, JSONObject jSONObject) {
        long jLIZ;
        long jLIZ2;
        long jLIZ3;
        long jLIZ4;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        C1023060ccX c1023060ccX = c19361010i5.LIZIZ;
        if (c1023060ccX != null) {
            C961200b0l c961200b0lLJ = c1023060ccX.LJ("header_request_user");
            Long lValueOf4 = null;
            if (c961200b0lLJ != null) {
                lValueOf = Long.valueOf(c961200b0lLJ.LIZ);
            } else {
                lValueOf = null;
            }
            jLIZ = LIZ(lValueOf, Long.valueOf(j));
            C961200b0l c961200b0lLJ2 = c1023060ccX.LJ("header_load_user_success");
            if (c961200b0lLJ2 != null) {
                lValueOf2 = Long.valueOf(c961200b0lLJ2.LIZ);
            } else {
                lValueOf2 = null;
            }
            jLIZ3 = LIZ(lValueOf2, Long.valueOf(j));
            C961200b0l c961200b0lLJ3 = c1023060ccX.LJ("header_load_user_failed");
            if (c961200b0lLJ3 != null) {
                lValueOf3 = Long.valueOf(c961200b0lLJ3.LIZ);
            } else {
                lValueOf3 = null;
            }
            jLIZ4 = LIZ(lValueOf3, Long.valueOf(j));
            C961200b0l c961200b0lLJ4 = c1023060ccX.LJ("header_load_user_finished");
            if (c961200b0lLJ4 != null) {
                lValueOf4 = Long.valueOf(c961200b0lLJ4.LIZ);
            }
            jLIZ2 = LIZ(lValueOf4, Long.valueOf(j));
        } else {
            jLIZ = -1;
            jLIZ2 = -1;
            jLIZ3 = -1;
            jLIZ4 = -1;
        }
        try {
            jSONObject.put("startRequestUserTime", jLIZ);
            jSONObject.put("loadUserSuccessTime", jLIZ3);
            jSONObject.put("loadUserFailedTime", jLIZ4);
            jSONObject.put("loadUserFinishTime", jLIZ2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.monitorV3.PandaProfileMonitorReporter", "handleHeaderTime", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PandaProfileMonitorReporter_handleHeaderTime");
        }
    }

    public static void LIZLLL(C19361010i5 c19361010i5, long j, JSONObject jSONObject) {
        long jLIZ;
        long jLIZ2;
        long jLIZ3;
        long jLIZ4;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        C1023060ccX c1023060ccX = c19361010i5.LIZJ;
        if (c1023060ccX != null) {
            C961200b0l c961200b0lLJ = c1023060ccX.LJ("tab_start_request_tab");
            Long lValueOf4 = null;
            if (c961200b0lLJ != null) {
                lValueOf = Long.valueOf(c961200b0lLJ.LIZ);
            } else {
                lValueOf = null;
            }
            jLIZ = LIZ(lValueOf, Long.valueOf(j));
            C961200b0l c961200b0lLJ2 = c1023060ccX.LJ("tab_load_tab_success");
            if (c961200b0lLJ2 != null) {
                lValueOf2 = Long.valueOf(c961200b0lLJ2.LIZ);
            } else {
                lValueOf2 = null;
            }
            jLIZ3 = LIZ(lValueOf2, Long.valueOf(j));
            C961200b0l c961200b0lLJ3 = c1023060ccX.LJ("tab_load_tab_failed");
            if (c961200b0lLJ3 != null) {
                lValueOf3 = Long.valueOf(c961200b0lLJ3.LIZ);
            } else {
                lValueOf3 = null;
            }
            jLIZ4 = LIZ(lValueOf3, Long.valueOf(j));
            C961200b0l c961200b0lLJ4 = c1023060ccX.LJ("tab_image_load_finish");
            if (c961200b0lLJ4 != null) {
                lValueOf4 = Long.valueOf(c961200b0lLJ4.LIZ);
            }
            jLIZ2 = LIZ(lValueOf4, Long.valueOf(j));
        } else {
            jLIZ = -1;
            jLIZ2 = -1;
            jLIZ3 = -1;
            jLIZ4 = -1;
        }
        try {
            jSONObject.put("startRequestTabTime", jLIZ);
            jSONObject.put("loadTabSuccessTime", jLIZ3);
            jSONObject.put("loadTabFailedTime", jLIZ4);
            jSONObject.put("imageLoadFinishTime", jLIZ2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.monitorV3.PandaProfileMonitorReporter", "handleTabTime", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PandaProfileMonitorReporter_handleTabTime");
        }
    }

    public static void LIZIZ(C19361010i5 c19361010i5, long j, JSONObject jSONObject) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        Long lValueOf5;
        Long lValueOf6;
        Long lValueOf7;
        Long lValueOf8;
        Long lValueOf9;
        Long lValueOf10;
        Long lValueOf11;
        Long lValueOf12;
        Long lValueOf13;
        Long lValueOf14;
        Long lValueOf15;
        C1023040ccV c1023040ccV = c19361010i5.LIZ;
        C961200b0l c961200b0lLJ = c1023040ccV.LJ("event_user_swipe_begin");
        if (c961200b0lLJ != null) {
            lValueOf = Long.valueOf(c961200b0lLJ.LIZ);
        } else {
            lValueOf = null;
        }
        long jLIZ = LIZ(lValueOf, Long.valueOf(j));
        C961200b0l c961200b0lLJ2 = c1023040ccV.LJ("event_my_tab_click");
        if (c961200b0lLJ2 != null) {
            lValueOf2 = Long.valueOf(c961200b0lLJ2.LIZ);
        } else {
            lValueOf2 = null;
        }
        long jLIZ2 = LIZ(lValueOf2, Long.valueOf(j));
        C961200b0l c961200b0lLJ3 = c1023040ccV.LJ("event_activity_oncreate_begin");
        if (c961200b0lLJ3 != null) {
            lValueOf3 = Long.valueOf(c961200b0lLJ3.LIZ);
        } else {
            lValueOf3 = null;
        }
        long jLIZ3 = LIZ(lValueOf3, Long.valueOf(j));
        C961200b0l c961200b0lLJ4 = c1023040ccV.LJ("event_panda_fragment_oncreate_begin");
        if (c961200b0lLJ4 != null) {
            lValueOf4 = Long.valueOf(c961200b0lLJ4.LIZ);
        } else {
            lValueOf4 = null;
        }
        long jLIZ4 = LIZ(lValueOf4, Long.valueOf(j));
        C961200b0l c961200b0lLJ5 = c1023040ccV.LJ("event_panda_fragment_oncreate_end");
        if (c961200b0lLJ5 != null) {
            lValueOf5 = Long.valueOf(c961200b0lLJ5.LIZ);
        } else {
            lValueOf5 = null;
        }
        long jLIZ5 = LIZ(lValueOf5, Long.valueOf(j));
        C961200b0l c961200b0lLJ6 = c1023040ccV.LJ("event_panda_fragment_onresume_begin");
        if (c961200b0lLJ6 != null) {
            lValueOf6 = Long.valueOf(c961200b0lLJ6.LIZ);
        } else {
            lValueOf6 = null;
        }
        long jLIZ6 = LIZ(lValueOf6, Long.valueOf(j));
        C961200b0l c961200b0lLJ7 = c1023040ccV.LJ("event_panda_fragment_onresume_end");
        if (c961200b0lLJ7 != null) {
            lValueOf7 = Long.valueOf(c961200b0lLJ7.LIZ);
        } else {
            lValueOf7 = null;
        }
        long jLIZ7 = LIZ(lValueOf7, Long.valueOf(j));
        C961200b0l c961200b0lLJ8 = c1023040ccV.LJ("event_start_get_cache_user");
        if (c961200b0lLJ8 != null) {
            lValueOf8 = Long.valueOf(c961200b0lLJ8.LIZ);
        } else {
            lValueOf8 = null;
        }
        long jLIZ8 = LIZ(lValueOf8, Long.valueOf(j));
        C961200b0l c961200b0lLJ9 = c1023040ccV.LJ("event_load_cache_user_finished");
        if (c961200b0lLJ9 != null) {
            lValueOf9 = Long.valueOf(c961200b0lLJ9.LIZ);
        } else {
            lValueOf9 = null;
        }
        long jLIZ9 = LIZ(lValueOf9, Long.valueOf(j));
        C961200b0l c961200b0lLJ10 = c1023040ccV.LJ("event_start_post_tab_my");
        if (c961200b0lLJ10 != null) {
            lValueOf10 = Long.valueOf(c961200b0lLJ10.LIZ);
        } else {
            lValueOf10 = null;
        }
        long jLIZ10 = LIZ(lValueOf10, Long.valueOf(j));
        C961200b0l c961200b0lLJ11 = c1023040ccV.LJ("event_load_post_tab_success");
        if (c961200b0lLJ11 != null) {
            lValueOf11 = Long.valueOf(c961200b0lLJ11.LIZ);
        } else {
            lValueOf11 = null;
        }
        long jLIZ11 = LIZ(lValueOf11, Long.valueOf(j));
        C961200b0l c961200b0lLJ12 = c1023040ccV.LJ("event_load_post_tab_failed");
        if (c961200b0lLJ12 != null) {
            lValueOf12 = Long.valueOf(c961200b0lLJ12.LIZ);
        } else {
            lValueOf12 = null;
        }
        long jLIZ12 = LIZ(lValueOf12, Long.valueOf(j));
        C961200b0l c961200b0lLJ13 = c1023040ccV.LJ("event_use_post_cache_direct");
        if (c961200b0lLJ13 != null) {
            lValueOf13 = Long.valueOf(c961200b0lLJ13.LIZ);
        } else {
            lValueOf13 = null;
        }
        long jLIZ13 = LIZ(lValueOf13, Long.valueOf(j));
        C961200b0l c961200b0lLJ14 = c1023040ccV.LJ("event_create_first_aweme");
        if (c961200b0lLJ14 != null) {
            lValueOf14 = Long.valueOf(c961200b0lLJ14.LIZ);
        } else {
            lValueOf14 = null;
        }
        long jLIZ14 = LIZ(lValueOf14, Long.valueOf(j));
        C961200b0l c961200b0lLJ15 = c1023040ccV.LJ("event_bind_first_aweme");
        if (c961200b0lLJ15 != null) {
            lValueOf15 = Long.valueOf(c961200b0lLJ15.LIZ);
        } else {
            lValueOf15 = null;
        }
        long jLIZ15 = LIZ(lValueOf15, Long.valueOf(j));
        try {
            jSONObject.put("myTabClickTime", jLIZ2);
            jSONObject.put("userSwipeBeginTime", jLIZ);
            jSONObject.put("userActivityOnCreateBeginTime", jLIZ3);
            jSONObject.put("pandaFragmentOnCreateBeginTime", jLIZ4);
            jSONObject.put("pandaFragmentOnCreateEndTime", jLIZ5);
            jSONObject.put("pandaFragmentOnResumeBeginTime", jLIZ6);
            jSONObject.put("pandaFragmentOnResumeEndTime", jLIZ7);
            jSONObject.put("startGetCacheUserTime", jLIZ8);
            jSONObject.put("loadCacheUserFinishedTime", jLIZ9);
            jSONObject.put("startGetPostCacheTime", jLIZ10);
            jSONObject.put("loadPostCacheSuccessTime", jLIZ11);
            jSONObject.put("loadPostCacheFailedTime", jLIZ12);
            jSONObject.put("usePostCacheDirectTime", jLIZ13);
            jSONObject.put("createFirstAwemeTime", jLIZ14);
            jSONObject.put("bindFirstAwemeTime", jLIZ15);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.monitorV3.PandaProfileMonitorReporter", "handleBaseTime", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "PandaProfileMonitorReporter_handleBaseTime");
        }
    }
}
