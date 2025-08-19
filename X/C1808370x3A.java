package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import org.json.JSONException;

/* renamed from: X.0x3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808370x3A {
    public static void LIZ(BdpAppContext bdpAppContext, Boolean bool) throws JSONException {
        String str;
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_ads_skipbanner_click";
        if (bool.booleanValue()) {
            str = "claim";
        } else {
            str = "not_claim";
        }
        c1805400wyN.LIZIZ(str, "ad_skip_click_result");
        c1805400wyN.LIZ();
    }

    public static void LJFF(BdpAppContext bdpAppContext, String str, String str2) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_game_interstitial_ad_operate";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "operation_type");
        c1805400wyN.LIZ();
    }

    public static void LIZLLL(BdpAppContext bdpAppContext, String str, String str2) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_game_ad_request_result";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ(str2, "request_time");
        c1805400wyN.LIZIZ("success", "result_type");
        c1805400wyN.LIZ();
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, int i, String str, String str2) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_game_ad_create_result";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ("fail", "result_type");
        c1805400wyN.LIZIZ(Integer.valueOf(i), "err_code");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "err_msg");
        c1805400wyN.LIZ();
    }

    public static void LJ(BdpAppContext bdpAppContext, int i, String str, String str2) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_game_interstitial_ad_create_result";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ("fail", "result_type");
        c1805400wyN.LIZIZ(Integer.valueOf(i), "err_code");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "err_msg");
        c1805400wyN.LIZ();
    }

    public static void LJI(BdpAppContext bdpAppContext, int i, String str, String str2) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_video_ad_create_result";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ("fail", "result_type");
        c1805400wyN.LIZIZ(Integer.valueOf(i), "err_code");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "err_msg");
        c1805400wyN.LIZ();
    }

    public static void LIZJ(BdpAppContext bdpAppContext, String str, int i, String str2, String str3) throws JSONException {
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_game_ad_request_result";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        c1805400wyN.LIZIZ(str2, "request_time");
        c1805400wyN.LIZIZ("fail", "result_type");
        c1805400wyN.LIZIZ(Integer.valueOf(i), "err_code");
        if (str3 == null) {
            str3 = "";
        }
        c1805400wyN.LIZIZ(str3, "err_msg");
        c1805400wyN.LIZ();
    }
}
