package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Axw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284010Axw {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
        if (liveSeiUtil.checkSeiValid(str)) {
            try {
                if (((Boolean) LiveSeiUtil.LIZJ.getValue()).booleanValue() && ((Boolean) LiveSeiUtil.LJ.getValue()).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !C284020Axx.LIZ.getValue().booleanValue()) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = liveSeiUtil.getRawSeiJsonObject(str);
                }
                if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                    Object obj = jSONObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.ut.mul49", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("MultiLinkSeiParseUtil", "error message: " + e);
                return null;
            }
        }
        return null;
    }

    public static ParseSeiData LIZIZ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        try {
            JSONObject jSONObjectLIZ = LIZ(sei);
            if (jSONObjectLIZ != null && jSONObjectLIZ.has("app_data")) {
                String string = JSONObjectProtectorUtils.getString(jSONObjectLIZ, "app_data");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strReplace = new Regex("\\\\").replace(string, "");
                if (!Intrinsics.areEqual(strReplace, "") && !Intrinsics.areEqual(strReplace, " ")) {
                    JSONObject jSONObject = new JSONObject(strReplace);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("canvas");
                    int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
                    int iOptInt2 = jSONObject.optInt("ui_layout");
                    int iOptInt3 = jSONObject.optInt("sub_scene");
                    if (jSONObjectOptJSONObject == null) {
                        return new ParseSeiData(iOptInt, iOptInt3, iOptInt2, null, 0, false, null, 0, 248);
                    }
                    return new ParseSeiData(iOptInt, iOptInt3, iOptInt2, jSONObjectOptJSONObject, 0, false, null, 0, ReportExperiment.MASK_REPORT);
                }
                return null;
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.ut.mul49", "paseidbsei", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error message: ");
            sb.append(e);
            ALogger.e("MultiLinkSeiParseUtil", StringBuilderCache.release(sb));
            return null;
        }
    }
}
