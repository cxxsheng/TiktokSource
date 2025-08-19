package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19572911bA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(C19573011bB c19573011bB, int i) {
        if (c19573011bB != null) {
            i = c19573011bB.LJII;
        }
        if (c19573011bB != null) {
            if (!c19573011bB.LJIIJJI) {
                if (c19573011bB.LJIIIIZZ) {
                    return "star_map";
                }
                if (c19573011bB.LJJIFFI) {
                    return "comment_app_ad";
                }
            } else {
                return "live";
            }
        }
        if (i == 1) {
            return "feed";
        }
        if (i == 2) {
            return "detail";
        }
        if (i == 3) {
            return UGCMonitor.EVENT_COMMENT;
        }
        if (i == 4) {
            return "wap";
        }
        if (i == 5) {
            return "search";
        }
        if (i == 6) {
            return "comment_ad";
        }
        if (i == 7) {
            return "exciting";
        }
        if (i != 8) {
            return "ad";
        }
        return "live";
    }

    public static void LJ(C19573011bB params, AdDownloadModel adDownloadModel, AdDownloadEventConfig adDownloadEventConfig) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lp_web_");
        if (params.LJJ) {
            str = "appAd";
        } else {
            str = "nonAppAd";
        }
        sb.append(str);
        LIZLLL(params, adDownloadModel, adDownloadEventConfig, StringBuilderCache.release(sb));
    }

    public static Pair LIZ(C19573011bB c19573011bB, AdDownloadModel adDownloadModel, int i) {
        int i2;
        String str;
        String str2;
        boolean z = false;
        if (i != 1) {
            i2 = 1;
        } else if (c19573011bB != null && !c19573011bB.LJIIL) {
            i2 = 2;
        } else if (adDownloadModel.getDeepLink() == null) {
            i2 = -2;
        } else {
            String webUrl = adDownloadModel.getDeepLink().getWebUrl();
            if (webUrl != null && webUrl.length() > 0) {
                i2 = 0;
            } else {
                i2 = -1;
            }
        }
        if (c19573011bB != null && (((str = c19573011bB.LJIJJLI) != null && str.length() > 0) || ((str2 = c19573011bB.LJIL) != null && str2.length() > 0))) {
            z = true;
        }
        return TuplesKt.to(Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public static JSONObject LIZIZ(C19573011bB c19573011bB, AdDownloadModel adDownloadModel, int i) throws JSONException {
        Pair pairLIZ = LIZ(c19573011bB, adDownloadModel, i);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ad_id", String.valueOf(c19573011bB.LJFF()));
        jSONObject.put("call_scene", adDownloadModel.getCallScene());
        jSONObject.put("download_scene", i);
        jSONObject.put("enable_show_compliance_dialog", c19573011bB.LJIIL ? 1 : 0);
        jSONObject.put("is_ad", c19573011bB.LJIILL ? 1 : 0);
        jSONObject.put("web_url_check", ((Number) pairLIZ.getFirst()).intValue());
        jSONObject.put("web_url_can_fix", ((Boolean) pairLIZ.getSecond()).booleanValue() ? 1 : 0);
        jSONObject.put("compliance_data", adDownloadModel.getComplianceData());
        jSONObject.put("compliance_data_from", adDownloadModel.isComplianceDataFromLogExtra() ? 1 : 0);
        jSONObject.put("log_extra", c19573011bB.LIZLLL);
        return jSONObject;
    }

    public static void LIZLLL(C19573011bB c19573011bB, AdDownloadModel adDownloadModel, AdDownloadEventConfig adDownloadEventConfig, String str) {
        if (adDownloadModel != null && adDownloadEventConfig != null) {
            JSONObject jSONObjectLIZIZ = LIZIZ(c19573011bB, adDownloadModel, adDownloadEventConfig.getDownloadScene());
            jSONObjectLIZIZ.put("from", str);
            jSONObjectLIZIZ.put("biz_id", c19573011bB.LJJJI);
            jSONObjectLIZIZ.put("biz_tag", LIZJ(c19573011bB, 0));
            jSONObjectLIZIZ.put("ignore_interceptor", c19573011bB.LJJIL ? 1 : 0);
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Json("ad_download_check", jSONObjectLIZIZ);
            }
        }
    }
}
