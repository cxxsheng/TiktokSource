package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0l7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349630l7G {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PoiBackendType poiBackendType) {
        if (poiBackendType == null) {
            return "";
        }
        try {
            return GsonUtil.toJson(poiBackendType);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi21", "gpoibac2tyj", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static double LIZIZ(String str) throws NumberFormatException {
        double d = 0.0d;
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        if (str != null) {
            try {
                d = Double.parseDouble(str);
                return d;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi21", "safpadou1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return d;
    }

    public static void LIZJ(POIModel poiModel, String str) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Intrinsics.checkNotNullParameter(poiModel, "poiModel");
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("mSelectPoiId") && (string6 = JSONObjectProtectorUtils.getString(jSONObject, "mSelectPoiId")) != null && string6.length() != 0) {
                    Intrinsics.checkNotNull(string6);
                    poiModel.setSelectPoiId(string6);
                }
                if (jSONObject.has("mSelectPoiName") && (string5 = JSONObjectProtectorUtils.getString(jSONObject, "mSelectPoiName")) != null && string5.length() != 0) {
                    Intrinsics.checkNotNull(string5);
                    poiModel.setSelectPoiName(string5);
                }
                if (jSONObject.has("mShootPoiId") && (string4 = JSONObjectProtectorUtils.getString(jSONObject, "mShootPoiId")) != null && string4.length() != 0) {
                    Intrinsics.checkNotNull(string4);
                    poiModel.setSourcePoiId(string4);
                }
                if (jSONObject.has("mShootPoiName") && (string3 = JSONObjectProtectorUtils.getString(jSONObject, "mShootPoiName")) != null && string3.length() != 0) {
                    Intrinsics.checkNotNull(string3);
                    poiModel.setSourcePoiName(string3);
                }
                if (jSONObject.has("mPoiRateId") && (string2 = JSONObjectProtectorUtils.getString(jSONObject, "mPoiRateId")) != null && string2.length() != 0) {
                    Intrinsics.checkNotNull(string2);
                    poiModel.setPoiRatingId(string2);
                }
                if (jSONObject.has("mPoiRatePrompt") && (string = JSONObjectProtectorUtils.getString(jSONObject, "mPoiRatePrompt")) != null && string.length() != 0) {
                    Intrinsics.checkNotNull(string);
                    poiModel.setPoiRatingDesc(string);
                }
                if (jSONObject.has("mShootPoiLat")) {
                    poiModel.setPoiLatitude(Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "mShootPoiLat")));
                }
                if (jSONObject.has("mShootPoiLng")) {
                    poiModel.setPoiLongitude(Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "mShootPoiLng")));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi21", "upoimodwpoicon5j", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
