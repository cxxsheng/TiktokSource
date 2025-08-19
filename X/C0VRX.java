package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0VRX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRX {
    public static JSONObject LIZ;
    public static JSONObject LIZIZ;
    public static final C444940HQb LIZJ = new C444940HQb(null, true);
    public static final C444940HQb LIZLLL = new C444940HQb(null, false);
    public static final C444940HQb LJ = new C444940HQb(null, true);
    public static final C444940HQb LJFF = new C444940HQb(null, true);
    public static final C444940HQb LJI = new C444940HQb(null, false);
    public static final C444940HQb LJII = new C444940HQb(null, true);
    public static final C444940HQb LJIIIIZZ = new C444940HQb(null, true);
    public static final C444940HQb LJIIIZ = new C444940HQb(null, false);
    public static final C444940HQb LJIIJ = new C444940HQb(null, true);
    public static final C444940HQb LJIIJJI = new C444940HQb(null, true);
    public static boolean LJIIL = false;
    public static boolean LJIILIIL = false;
    public static boolean LJIILJJIL = false;
    public static boolean LJIILL = false;
    public static boolean LJIILLIIL = false;
    public static boolean LJIIZILJ = false;
    public static boolean LJIJ = true;
    public static boolean LJIJI = false;
    public static boolean LJIJJ = false;
    public static boolean LJIJJLI = false;
    public static boolean LJIL = false;
    public static int LJJ = 1;
    public static boolean LJJI = true;
    public static boolean LJJIFFI = false;
    public static boolean LJJII = true;
    public static C0VRR LJJIII;

    public static JSONObject LIZIZ() {
        JSONObject jSONObjectLJFF;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null || (jSONObjectLJFF = C803780VYf.LJIIIIZZ(tTAccountConfig.getApplicationContext()).LJFF()) == null) {
            return null;
        }
        return jSONObjectLJFF.optJSONObject("common_config");
    }

    static {
        C0VRR.LJI.getClass();
        LJJIII = new C0VRR(false, new LinkedHashSet(), new LinkedHashSet(), false, new LinkedHashSet(), "");
    }

    public static void LIZ() {
        C0VRR c0vrr;
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (LIZ != jSONObjectLIZIZ) {
            LIZ = jSONObjectLIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("common config settings = ");
            sb.append(LIZ);
            C0VYC.LIZ("CommonConfigManager", StringBuilderCache.release(sb));
            JSONObject jSONObject = LIZ;
            if (jSONObject != null) {
                LJIIL = jSONObject.optBoolean("enable_passport_full_path_track", false);
                LJIILIIL = LIZ.optBoolean("enable_net_request_monitor", false);
                LIZJ.LJ(LIZ.optJSONArray("net_request_monitor_path"));
                LIZLLL.LJ(LIZ.optJSONArray("net_request_monitor_path_prefix"));
                LJ.LJ(LIZ.optJSONArray("net_request_monitor_path_exclude"));
                LJIILJJIL = LIZ.optBoolean("enable_request_retry_interceptor", false);
                LJFF.LJ(LIZ.optJSONArray("request_retry_interceptor_path"));
                LJI.LJ(LIZ.optJSONArray("request_retry_interceptor_path_prefix"));
                LJII.LJ(LIZ.optJSONArray("request_retry_interceptor_path_exclude"));
                LJIILL = LIZ.optBoolean("enable_request_retry_monitor", false);
                LJIIIIZZ.LJ(LIZ.optJSONArray("request_retry_monitor_path"));
                LJIIIZ.LJ(LIZ.optJSONArray("request_retry_monitor_path_prefix"));
                LJIIJ.LJ(LIZ.optJSONArray("request_retry_monitor_path_exclude"));
                LJIILLIIL = LIZ.optBoolean("user_mix_enable_same_token_check", false);
                LJIIZILJ = LIZ.optBoolean("user_mix_enable_info_reveal", false);
                LJIJ = LIZ.optBoolean("user_mix_enable_reveal_condition_filter", true);
                LJIJI = LIZ.optBoolean("user_mix_enable_stat_sync_reveal", false);
                LJIJJ = LIZ.optBoolean("bd_account_uid_str_replace", false);
                LJIIJJI.LJ(LIZ.optJSONArray("user_mix_stat_sync_reveal_paths"));
                LJIJJLI = LIZ.optBoolean("enable_group_one_login_opt", false);
                LJIL = LIZ.optBoolean("enable_group_one_login_pre_get_token", false);
                LJJ = LIZ.optInt("common_request_parse_user_info_decision", 1);
                LJJI = LIZ.optBoolean("enable_header_sessionid", true);
                LJJIFFI = LIZ.optBoolean("enable_third_party_bind_csrf_opt", false);
                JSONObject jSONObjectOptJSONObject = LIZ.optJSONObject("request_use_cellular_config");
                C801930VRc c801930VRc = C0VRR.LJI;
                if (jSONObjectOptJSONObject == null) {
                    c801930VRc.getClass();
                    c0vrr = new C0VRR(false, new LinkedHashSet(), new LinkedHashSet(), false, new LinkedHashSet(), "");
                } else {
                    c801930VRc.getClass();
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable", false);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("carrier");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (C0VZU.LIZ(strOptString)) {
                                linkedHashSet.add(strOptString);
                            }
                        }
                    }
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                            if (C0VZU.LIZ(strOptString2)) {
                                linkedHashSet2.add(strOptString2);
                            }
                        }
                    }
                    linkedHashSet2.add("/passport/auth/one_login/");
                    linkedHashSet2.add("/passport/auth/one_login_only/");
                    linkedHashSet2.add("/passport/auth/validate_mobile_login/");
                    linkedHashSet2.add("/passport/mobile/bind_login/");
                    linkedHashSet2.add("/passport/auth/one_login_with_mask_mobile/");
                    linkedHashSet2.add("/passport/complex_env/one_login/");
                    boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("enable_ipv4_opt", false);
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("ipv4_opt_carrier");
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        int length3 = jSONArrayOptJSONArray3.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            String strOptString3 = jSONArrayOptJSONArray3.optString(i3);
                            if (C0VZU.LIZ(strOptString3)) {
                                linkedHashSet3.add(strOptString3);
                            }
                        }
                    }
                    String ipv4Host = jSONObjectOptJSONObject.optString("ipv4_host", "");
                    Intrinsics.checkExpressionValueIsNotNull(ipv4Host, "ipv4Host");
                    c0vrr = new C0VRR(zOptBoolean, linkedHashSet, linkedHashSet2, zOptBoolean2, linkedHashSet3, ipv4Host);
                }
                LJJIII = c0vrr;
                LIZIZ = LIZ.optJSONObject("error_code_transfer");
                LJJII = LIZ.optBoolean("enable_account_badger", true);
                return;
            }
            LJIIL = false;
            LJIILIIL = false;
            LIZJ.LJ(null);
            LIZLLL.LJ(null);
            LJ.LJ(null);
            LJIILJJIL = false;
            LJFF.LJ(null);
            LJI.LJ(null);
            LJII.LJ(null);
            LJIILL = false;
            LJIIIIZZ.LJ(null);
            LJIIIZ.LJ(null);
            LJIIJ.LJ(null);
            LJIILLIIL = false;
            LJIIZILJ = false;
            LJIJ = true;
            LJIJI = false;
            LJIJJ = false;
            LJIIJJI.LJ(null);
            LJIJJLI = false;
            LJIL = false;
            LJJ = 1;
            LJJI = true;
            LJJIFFI = false;
            C0VRR.LJI.getClass();
            LJJIII = new C0VRR(false, new LinkedHashSet(), new LinkedHashSet(), false, new LinkedHashSet(), "");
            LJJII = true;
            LIZIZ = null;
        }
    }

    public static boolean LIZJ(String str, C444940HQb c444940HQb, C444940HQb c444940HQb2, C444940HQb c444940HQb3) {
        if (c444940HQb3 != null && c444940HQb3.LIZJ.contains(str)) {
            return false;
        }
        if (c444940HQb != null && c444940HQb.LIZJ.contains(str)) {
            return true;
        }
        if (c444940HQb2 != null) {
            for (String str2 : c444940HQb2.LIZJ) {
                if (!TextUtils.isEmpty(str) && str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
