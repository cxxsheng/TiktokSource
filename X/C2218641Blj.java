package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeCloseMobEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsClickMobEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsItemClickEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsShowMobEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeSearchBarShowEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeSearchLayerClickEvent;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeSearchLayerShowEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Blj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218641Blj {
    public static final void LJIILL() {
        TranscodeSearchBarShowEvent transcodeSearchBarShowEvent = new TranscodeSearchBarShowEvent();
        transcodeSearchBarShowEvent.enterFrom("toutiao_web_detail");
        transcodeSearchBarShowEvent.appendCustomParams("is_search_button", ProfileManager.VERSION);
        transcodeSearchBarShowEvent.appendCustomParams("search_entrance_style", "input");
        transcodeSearchBarShowEvent.post();
    }

    public static final String LIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("search_type");
        if (strOptString != null && strOptString.length() != 0) {
            String strOptString2 = jSONObject.optString("search_type");
            Intrinsics.checkNotNull(strOptString2);
            return strOptString2;
        }
        if (Intrinsics.areEqual(jSONObject.optString("search_subtab_name"), "synthesis")) {
            return "total_website";
        }
        return "";
    }

    public static final String LIZIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("token_type");
        if (strOptString != null && strOptString.length() != 0) {
            String strOptString2 = jSONObject.optString("token_type");
            Intrinsics.checkNotNull(strOptString2);
            return strOptString2;
        }
        String strOptString3 = jSONObject.optString("result_type");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return strOptString3;
    }

    public static final void LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsClickMobEvent transcodeMoreOptionsClickMobEvent = new TranscodeMoreOptionsClickMobEvent();
        transcodeMoreOptionsClickMobEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsClickMobEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsClickMobEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsClickMobEvent.appendCustomParams("toutiao_web_button_type", "more");
        transcodeMoreOptionsClickMobEvent.post();
    }

    public static final void LJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "report");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJFF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJI(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("close_change", "close_all");
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJII(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("close_change", "close_cancel");
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJIIIIZZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("close_change", "close_confirm_cancel");
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJIIIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("close_change", "close_confirm");
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_off");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJIIJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "transcode_on");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJIIJJI(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
        transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsItemClickEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "report_cancel");
        transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_feedback_content", "report");
        transcodeMoreOptionsItemClickEvent.post();
    }

    public static final void LJIIL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeMoreOptionsShowMobEvent transcodeMoreOptionsShowMobEvent = new TranscodeMoreOptionsShowMobEvent();
        transcodeMoreOptionsShowMobEvent.LJIL(jSONObject.optString("search_id"));
        transcodeMoreOptionsShowMobEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeMoreOptionsShowMobEvent.LJJI(LIZ(jSONObject));
        transcodeMoreOptionsShowMobEvent.appendCustomParams("toutiao_web_function_type", "report");
        transcodeMoreOptionsShowMobEvent.post();
    }

    public static final void LIZJ(String webType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(webType, "webType");
        if (jSONObject == null) {
            return;
        }
        TranscodeCloseMobEvent transcodeCloseMobEvent = new TranscodeCloseMobEvent();
        transcodeCloseMobEvent.LJIL(jSONObject.optString("search_id"));
        transcodeCloseMobEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeCloseMobEvent.LJJI(LIZ(jSONObject));
        transcodeCloseMobEvent.appendCustomParams("token_type", LIZIZ(jSONObject));
        transcodeCloseMobEvent.appendCustomParams("web_type", webType);
        transcodeCloseMobEvent.post();
    }

    public static final void LJIILLIIL(int i, String str) {
        try {
            ALog.d("search_bullet", "reportErrorCode, errorCode: " + i + ", msg: " + str);
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("msg", str);
            TerminalMonitor.monitorStatusRate("search_web_transcode", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.mob.tra41", "rercod", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(String.valueOf(i));
        }
    }

    public static final void LJIILJJIL(String str, String str2, String str3, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeSearchLayerShowEvent transcodeSearchLayerShowEvent = new TranscodeSearchLayerShowEvent();
        transcodeSearchLayerShowEvent.LJIL(jSONObject.optString("search_id"));
        transcodeSearchLayerShowEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeSearchLayerShowEvent.LJJI(LIZ(jSONObject));
        transcodeSearchLayerShowEvent.appendCustomParams("token_type", str2);
        transcodeSearchLayerShowEvent.enterFrom("general_search");
        transcodeSearchLayerShowEvent.appendCustomParams("page_name", str3);
        transcodeSearchLayerShowEvent.appendCustomParams("source_from", str);
        transcodeSearchLayerShowEvent.post();
    }

    public static final void LJIILIIL(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TranscodeSearchLayerClickEvent transcodeSearchLayerClickEvent = new TranscodeSearchLayerClickEvent();
        transcodeSearchLayerClickEvent.appendCustomParams("button_type", str2);
        transcodeSearchLayerClickEvent.LJIL(jSONObject.optString("search_id"));
        transcodeSearchLayerClickEvent.LJJ(jSONObject.optString("search_result_id"));
        transcodeSearchLayerClickEvent.LJJI(LIZ(jSONObject));
        transcodeSearchLayerClickEvent.appendCustomParams("token_type", str3);
        transcodeSearchLayerClickEvent.enterFrom("general_search");
        transcodeSearchLayerClickEvent.appendCustomParams("page_name", str4);
        transcodeSearchLayerClickEvent.appendCustomParams("source_from", str);
        transcodeSearchLayerClickEvent.post();
    }
}
