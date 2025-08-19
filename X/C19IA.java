package X;

import com.ss.android.ugc.aweme.playable.feed.PlayableRenderStage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19IA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IA {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static long LIZJ;
    public static int LJ;
    public static long LJFF;
    public static Function0<Integer> LJII;
    public static Function0<String> LJIIIIZZ;
    public static Function0<Boolean> LJIIIZ;
    public static long LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;
    public static int LJIILLIIL;
    public static int LJIIZILJ;
    public static boolean LJIJ;
    public static long LJIJI;
    public static long LJIJJ;
    public static long LJJI;
    public static long LJJIFFI;
    public static long LJJII;
    public static Function0<Long> LJJIIJ;
    public static Function0<Long> LJJIIJZLJL;
    public static int LJJIIZ;
    public static int LJJIIZI;
    public static String LIZLLL = "";
    public static String LJI = "";
    public static String LJIILIIL = "";
    public static String LJIILJJIL = "";
    public static String LJIILL = "";
    public static String LJIJJLI = "";
    public static String LJIL = "";
    public static PlayableRenderStage LJJ = PlayableRenderStage.EMPTY;
    public static String LJJIII = "";
    public static String LJJIJ = "";

    public static JSONObject LIZ() throws JSONException {
        Object objInvoke;
        Object objInvoke2;
        Object objInvoke3;
        Object objInvoke4;
        JSONObject jSONObject = new JSONObject();
        Function0<Integer> function0 = LJII;
        Object objInvoke5 = null;
        if (function0 != null) {
            objInvoke = function0.invoke();
        } else {
            objInvoke = null;
        }
        jSONObject.put("playable_sequence", objInvoke);
        Function0<String> function02 = LJIIIIZZ;
        if (function02 != null) {
            objInvoke2 = function02.invoke();
        } else {
            objInvoke2 = null;
        }
        jSONObject.put("playable_current_section", objInvoke2);
        jSONObject.put("playable_gap", System.currentTimeMillis() - LJIIJ);
        Function0<Boolean> function03 = LJIIIZ;
        if (function03 != null) {
            objInvoke3 = function03.invoke();
        } else {
            objInvoke3 = null;
        }
        jSONObject.put("is_playable_finish", objInvoke3);
        jSONObject.put("playable_replay_count", LJIIJJI);
        jSONObject.put("playable_retry_count", LJIIL);
        jSONObject.put("failed_reason", LJI);
        Function0<Long> function04 = LJJIIJ;
        if (function04 != null) {
            objInvoke4 = function04.invoke();
        } else {
            objInvoke4 = null;
        }
        jSONObject.put("playable_play_duration", objInvoke4);
        Function0<Long> function05 = LJJIIJZLJL;
        if (function05 != null) {
            objInvoke5 = function05.invoke();
        }
        jSONObject.put("playable_stay_duration", objInvoke5);
        jSONObject.put("click_type", LJIILIIL);
        jSONObject.put("playable_full_url", LJIILJJIL);
        jSONObject.put("playable_url", LJIILL);
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("playable_network_type", LJJIII);
        jSONObject.put("playable_card_session", LJIJJLI);
        jSONObject.put("playable_video_session", LJIL);
        jSONObject.put("playable_render_type", LIZIZ ? 1 : 0);
        jSONObject.put("direct_playable_type", LJJIIZ);
        jSONObject.put("pricing_type", LJJIIZI);
        return jSONObject;
    }

    public static JSONObject LIZIZ() throws JSONException {
        Object objInvoke;
        Object objInvoke2;
        Object objInvoke3;
        Object objInvoke4;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("background_show_reason", LJ);
        jSONObject.put("background_show_type", 0);
        jSONObject.put("background_stay_duration", System.currentTimeMillis() - LJFF);
        jSONObject.put("failed_reason", LJI);
        Function0<Integer> function0 = LJII;
        Object objInvoke5 = null;
        if (function0 != null) {
            objInvoke = function0.invoke();
        } else {
            objInvoke = null;
        }
        jSONObject.put("playable_sequence", objInvoke);
        Function0<String> function02 = LJIIIIZZ;
        if (function02 != null) {
            objInvoke2 = function02.invoke();
        } else {
            objInvoke2 = null;
        }
        jSONObject.put("playable_current_section", objInvoke2);
        jSONObject.put("playable_gap", System.currentTimeMillis() - LJIIJ);
        Function0<Boolean> function03 = LJIIIZ;
        if (function03 != null) {
            objInvoke3 = function03.invoke();
        } else {
            objInvoke3 = null;
        }
        jSONObject.put("is_playable_finish", objInvoke3);
        jSONObject.put("playable_replay_count", LJIIJJI);
        jSONObject.put("playable_retry_count", LJIIL);
        Function0<Long> function04 = LJJIIJ;
        if (function04 != null) {
            objInvoke4 = function04.invoke();
        } else {
            objInvoke4 = null;
        }
        jSONObject.put("playable_play_duration", objInvoke4);
        Function0<Long> function05 = LJJIIJZLJL;
        if (function05 != null) {
            objInvoke5 = function05.invoke();
        }
        jSONObject.put("playable_stay_duration", objInvoke5);
        jSONObject.put("click_type", LJIILIIL);
        jSONObject.put("playable_full_url", LJIILJJIL);
        jSONObject.put("playable_url", LJIILL);
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("playable_network_type", LJJIII);
        jSONObject.put("playable_card_session", LJIJJLI);
        jSONObject.put("playable_video_session", LJIL);
        jSONObject.put("playable_render_type", LIZIZ ? 1 : 0);
        jSONObject.put("direct_playable_type", LJJIIZ);
        jSONObject.put("pricing_type", LJJIIZI);
        return jSONObject;
    }

    public static JSONObject LIZJ(String playableEvent) throws JSONException {
        Object objInvoke;
        boolean z;
        Intrinsics.checkNotNullParameter(playableEvent, "playableEvent");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playable_event", playableEvent);
        jSONObject.put("playable_retry_count", LJIIL);
        jSONObject.put("playable_replay_count", LJIIJJI);
        jSONObject.put("playable_enter_from", LJIILLIIL);
        Function0<Integer> function0 = LJII;
        Object objInvoke2 = null;
        if (function0 != null) {
            objInvoke = function0.invoke();
        } else {
            objInvoke = null;
        }
        jSONObject.put("playable_sequence", objInvoke);
        Function0<String> function02 = LJIIIIZZ;
        if (function02 != null) {
            objInvoke2 = function02.invoke();
        }
        jSONObject.put("playable_current_section", objInvoke2);
        jSONObject.put("playable_full_url", LJIILJJIL);
        jSONObject.put("playable_url", LJIILL);
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("playable_network_type", LJJIII);
        jSONObject.put("prerender_stage", LJJ.getValue());
        long jCurrentTimeMillis = LJJII;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        jSONObject.put("prerender_duration", jCurrentTimeMillis - LJJI);
        long jCurrentTimeMillis2 = LJJIFFI;
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        jSONObject.put("container_load_time", jCurrentTimeMillis2 - LJJI);
        long jCurrentTimeMillis3 = LJJII;
        if (jCurrentTimeMillis3 == 0) {
            jCurrentTimeMillis3 = System.currentTimeMillis();
        }
        jSONObject.put("content_load_time", jCurrentTimeMillis3 - LJJIFFI);
        if (LJJ == PlayableRenderStage.CUSTOM_LOAD_MAIN_SCENE) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_prerender_finish", z);
        jSONObject.put("playable_card_session", LJIJJLI);
        jSONObject.put("playable_video_session", LJIL);
        jSONObject.put("playable_render_type", LIZIZ ? 1 : 0);
        jSONObject.put("direct_playable_type", LJJIIZ);
        jSONObject.put("pricing_type", LJJIIZI);
        return jSONObject;
    }
}
