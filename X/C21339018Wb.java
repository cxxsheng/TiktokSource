package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21339018Wb {
    public int LIZ;
    public int LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C21340418Wp LJIIL;
    public long LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public long LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public C19898812md LJJIFFI;
    public JSONArray LJJII;
    public boolean LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI = true;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;

    public static C21339018Wb LIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C21339018Wb c21339018Wb = new C21339018Wb();
        int i = 2;
        int iOptInt = jSONObject.optInt("max_crash_time", 2);
        if (iOptInt > 0) {
            i = iOptInt;
        }
        c21339018Wb.LIZ = i;
        boolean z17 = false;
        c21339018Wb.LIZIZ = jSONObject.optInt("preload_bg_drawable_type", 0);
        c21339018Wb.LIZJ = jSONObject.optLong("preload_request_delay_mills", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        c21339018Wb.LJ = jSONObject.optLong("query_request_interval", 20000L);
        if (jSONObject.optInt("enable_query_request", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        c21339018Wb.LIZLLL = z;
        c21339018Wb.LJFF = Math.max(jSONObject.optInt("query_word_length", 100), 0);
        c21339018Wb.LJI = jSONObject.optInt("query_word_nums", 60);
        if (jSONObject.optInt("enable_keva", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c21339018Wb.LJII = z2;
        if (jSONObject.optInt("enable_kv_double_write", 1) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        c21339018Wb.LJIIIIZZ = z3;
        if (jSONObject.optInt("enable_shake_ad_compliance", 0) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        c21339018Wb.LJIIIZ = z4;
        if (jSONObject.optInt("bda_splash_cold_should_show_realtime_splash", 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        c21339018Wb.LJIIJ = z5;
        if (jSONObject.optInt("bda_splash_hot_should_show_realtime_splash", 0) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        c21339018Wb.LJIIJJI = z6;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("splash_video_config");
        C21340418Wp c21340418Wp = new C21340418Wp();
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.optInt("enable_sr", 0) == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            c21340418Wp.LIZ = z14;
            c21340418Wp.LIZIZ = jSONObjectOptJSONObject.optInt("sr_alg_type", -1);
            if (jSONObjectOptJSONObject.optInt("enable_hard_decode", 0) == 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            c21340418Wp.LIZJ = z15;
            if (jSONObjectOptJSONObject.optInt("enable_async_init_sr", 0) == 1) {
                z16 = true;
            } else {
                z16 = false;
            }
            c21340418Wp.LIZLLL = z16;
            c21340418Wp.LJ = jSONObjectOptJSONObject.optInt("sr_max_texture_height", 2340);
            c21340418Wp.LJFF = jSONObjectOptJSONObject.optInt("sr_max_texture_width", 1080);
        }
        c21339018Wb.LJIIL = c21340418Wp;
        c21339018Wb.LJIILIIL = jSONObject.optLong("key_delay_monitor_shake_sensor_time");
        c21339018Wb.LJIILJJIL = jSONObject.optInt("key_realtime_video_play_mode", 0);
        c21339018Wb.LJIILL = jSONObject.optInt("key_realtime_video_precache_time", 6000);
        if (jSONObject.optInt("key_enable_hot_launch_request_delay", 1) == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        c21339018Wb.LJIJI = z7;
        c21339018Wb.LJIILLIIL = jSONObject.optInt("key_disable_regular_request_config", 0);
        if (jSONObject.optInt("key_smart_request_replace_one_hot_request", 0) == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        c21339018Wb.LJIIZILJ = z8;
        if (jSONObject.optInt("key_pick_adapt_aweme_realtime", 0) == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        c21339018Wb.LJIJ = z9;
        if (jSONObject.optInt("key_enable_new_origin_interface", 0) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        c21339018Wb.LJIJJ = z10;
        c21339018Wb.LJIJJLI = jSONObject.optLong("key_aweme_realtime_data_save_delay", 5000L);
        if (jSONObject.optInt("key_day_scope_repeat_time", 0) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        c21339018Wb.LJIL = z11;
        if (jSONObject.optInt("key_prevent_repeat_show", 0) == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        c21339018Wb.LJJ = z12;
        if (jSONObject.optInt("key_video_splash_prerender", 0) == 1) {
            z13 = true;
        } else {
            z13 = false;
        }
        c21339018Wb.LJJI = z13;
        c21339018Wb.LJJIIJ = jSONObject.optInt("key_alpha_video_priority", 0);
        if (jSONObject.optInt("key_download_fallback_just_when_fail", 0) == 1) {
            z17 = true;
        }
        c21339018Wb.LJJIJL = z17;
        SplashAdLogger.DEFAULT.d("formJson", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return c21339018Wb;
    }
}
