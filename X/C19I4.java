package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19I4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19I4 {
    public static final C19I4 LIZ = new C19I4();

    public final JSONObject LJIIIIZZ() throws JSONException {
        boolean z = C19IA.LIZ;
        C19IA.LJIJI = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ("playable_inner_video_selected");
            jSONObjectLIZJ.put("single_leave_duration", System.currentTimeMillis() - C19IA.LJIJJ);
            String strValueOf = String.valueOf(C19IA.LIZJ);
            String str = C19IA.LIZLLL;
            getClass();
            LIZLLL("embeded_ad", "playable_track", strValueOf, str, "playable", jSONObjectLIZJ);
            return jSONObjectLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3sel1e", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LIZ(Aweme aweme) throws JSONException {
        if (AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("play_order", C19IA.LJIIJJI + 1);
        jSONObject.put("ad_rit", 40001);
        jSONObject.put("pricing_type", C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(aweme)));
        jSONObject.put("business_type", "feed_ad");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_extra_data", jSONObject);
        jSONObject2.put("log_extra", C19IA.LIZLLL);
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        jSONObject2.put("nt", C19IA.LJJIII);
        return jSONObject2;
    }

    public final JSONObject LIZIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            try {
                String strValueOf = String.valueOf(C19IA.LIZJ);
                String str = C19IA.LIZLLL;
                JSONObject jSONObjectLIZ = C19IA.LIZ();
                getClass();
                LIZLLL("draw_ad", label, strValueOf, str, "playable", jSONObjectLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "mfe", "java/lang/Exception", ProfileManager.VERSION);
                boolean z = C19IA.LIZ;
            }
            C19IA.LJIILIIL = "";
            try {
                JSONObject jSONObjectLIZ2 = C19IA.LIZ();
                jSONObjectLIZ2.put("tag", "draw_ad");
                jSONObjectLIZ2.put("label", label);
                return jSONObjectLIZ2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla5.f.ut.fee15", "mfe", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        } catch (Throwable th) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "";
            throw th;
        }
    }

    public final JSONObject LIZJ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            try {
                String strValueOf = String.valueOf(C19IA.LIZJ);
                String str = C19IA.LIZLLL;
                JSONObject jSONObjectLIZIZ = C19IA.LIZIZ();
                getClass();
                LIZLLL("background_ad", label, strValueOf, str, "playable", jSONObjectLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "mmas", "java/lang/Exception", ProfileManager.VERSION);
                boolean z = C19IA.LIZ;
            }
            C19IA.LJIILIIL = "";
            try {
                JSONObject jSONObjectLIZ = C19IA.LIZ();
                jSONObjectLIZ.put("tag", "background_ad");
                jSONObjectLIZ.put("label", label);
                return jSONObjectLIZ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla5.f.ut.fee15", "mmas", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        } catch (Throwable th) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "";
            throw th;
        }
    }

    public final JSONObject LJFF(int i, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = C19IA.LIZ;
        C19IA.LJIJJ = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ("playable_alpha_player_show");
            jSONObjectLIZJ.put("playable_alpha_player_show_success", i);
            jSONObjectLIZJ.put("playable_alpha_video_url", url);
            String strValueOf = String.valueOf(C19IA.LIZJ);
            String str = C19IA.LIZLLL;
            getClass();
            LIZLLL("embeded_ad", "playable_track", strValueOf, str, "playable", jSONObjectLIZJ);
            return jSONObjectLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3alpplase", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJII(String event, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ(event);
            jSONObjectLIZJ.put("playable_bgm_state", "loading");
            jSONObjectLIZJ.put("playable_bgm_url", url);
            String strValueOf = String.valueOf(C19IA.LIZJ);
            String str = C19IA.LIZLLL;
            getClass();
            LIZLLL("embeded_ad", "playable_track", strValueOf, str, "playable", jSONObjectLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3loaaue", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final JSONObject LJIIIZ(int i, long j) throws JSONException {
        boolean z = C19IA.LIZ;
        C19IA.LJIJJ = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ("playable_inner_video_unselected");
            jSONObjectLIZJ.put("single_video_duration", System.currentTimeMillis() - C19IA.LJIJI);
            jSONObjectLIZJ.put("playable_left", i);
            jSONObjectLIZJ.put("play_duration", j);
            String strValueOf = String.valueOf(C19IA.LIZJ);
            String str = C19IA.LIZLLL;
            getClass();
            LIZLLL("embeded_ad", "playable_track", strValueOf, str, "playable", jSONObjectLIZJ);
            return jSONObjectLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3uns5e", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LJIIJ(String tag, String label, String refer, Map adExtraData) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        try {
            JSONObject jSONObjectLIZ = C19IA.LIZ();
            jSONObjectLIZ.put("task_id", C19IA.LJJIJ);
            for (Map.Entry entry : adExtraData.entrySet()) {
                jSONObjectLIZ.put((String) entry.getKey(), entry.getValue());
            }
            LIZLLL(tag, label, String.valueOf(C19IA.LIZJ), C19IA.LIZLLL, refer, jSONObjectLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senligtae", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        String str6 = str3;
        String str7 = str;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("playable_scenes_type", 3);
        jSONObject2.put("is_ad_event", 1);
        jSONObject2.put("refer", str5);
        jSONObject2.put("log_extra", str4);
        jSONObject2.put("ad_extra_data", jSONObject);
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        if (str2 != null) {
            str8 = str2;
        }
        if (str6 == null) {
            str6 = "0";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str7, str8, str6, null, "0", "umeng");
        c19818112ZcLIZ.LJIIJ(jSONObject2);
        c19818112ZcLIZ.LJIIIZ();
    }

    public final void LJI(int i, int i2, int i3, String url, String cid, String logExtra) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        boolean z = C19IA.LIZ;
        C19IA.LJIJJ = System.currentTimeMillis();
        try {
            JSONObject jSONObjectLIZJ = C19IA.LIZJ("playable_alpha_player_resource_load_result");
            jSONObjectLIZJ.put("playable_alpha_player_resource_load_success", i);
            jSONObjectLIZJ.put("playable_alpha_video_url", url);
            jSONObjectLIZJ.put("pricing_type", i2);
            jSONObjectLIZJ.put("direct_playable_type", i3);
            getClass();
            LIZLLL("embeded_ad", "playable_track", cid, logExtra, "playable", jSONObjectLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3alpres2lorese", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
