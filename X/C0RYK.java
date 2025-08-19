package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RYK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYK {
    public static final void LIZ(MainBusinessContext mainBusinessContext, EditContextModel editContextModel, EditReportModel editReportModel) {
        ShareContext shareContext;
        String str;
        Integer numValueOf;
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (str = shareContext.mExtras) != null) {
            if (str.length() > 0) {
                try {
                    String strOptString = new JSONObject(str).optString("jianying_red_pack");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject = new JSONObject(strOptString);
                        int iOptInt = jSONObject.optInt("activity_video_type", -1);
                        if (iOptInt != -1 && editContextModel != null) {
                            editContextModel.setActivityVideoType(iOptInt);
                        }
                        String strOptString2 = jSONObject.optString("activity_extra_json");
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() > 0 && editReportModel != null) {
                            editReportModel.setActivityExtraJson(strOptString2);
                        }
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("type = ");
                        String activityExtraJson = null;
                        if (editContextModel == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(editContextModel.getActivityVideoType());
                        }
                        sb.append(numValueOf);
                        sb.append(" , activity_extra_json = ");
                        if (editReportModel != null) {
                            activityExtraJson = editReportModel.getActivityExtraJson();
                        }
                        sb.append(activityExtraJson);
                        C1G59.LJIILJJIL(c1776250wDM, "parseActivityExtraOnPublish", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.coi17", "paacexocoita", "org/json/JSONException", ProfileManager.VERSION);
                    C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "parseActivityExtraOnPublish", e.getMessage());
                    return;
                }
            }
            return;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "parseActivityExtraOnPublish", "extra is null");
    }
}
