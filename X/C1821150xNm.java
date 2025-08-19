package X;

import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821150xNm {

    @SerializedName("in_blacklist")
    public boolean LIZ;

    @SerializedName("floatwindow_score_threshold")
    public float LIZIZ;

    @SerializedName("score_model")
    public C1821210xNs LIZJ;

    public final C1821210xNs LIZIZ() {
        return this.LIZJ;
    }

    public C1821150xNm() {
        this(false, 5.0f, new C1821210xNs(0.0f, 0.0f, 0.0f, 5.0f, 0.0f));
    }

    public final boolean LIZ() throws JSONException {
        float f;
        float fLIZ;
        boolean z;
        int iLJJ;
        int iLJJ2;
        IXrConfigFetchApi iXrConfigFetchApiLJJJJI = XrConfigFetchImpl.LJJJJI();
        int iLJJ3 = 0;
        if (iXrConfigFetchApiLJJJJI != null && iXrConfigFetchApiLJJJJI.LJJ() > 0) {
            IXrConfigFetchApi iXrConfigFetchApiLJJJJI2 = XrConfigFetchImpl.LJJJJI();
            if (iXrConfigFetchApiLJJJJI2 != null) {
                iLJJ2 = iXrConfigFetchApiLJJJJI2.LJJ();
            } else {
                iLJJ2 = 0;
            }
            f = iLJJ2;
        } else {
            f = this.LIZIZ;
        }
        C1821210xNs c1821210xNs = this.LIZJ;
        if (c1821210xNs != null) {
            fLIZ = c1821210xNs.LIZ();
        } else {
            fLIZ = 0.0f;
        }
        if (!this.LIZ && (fLIZ > f || fLIZ == 0.0f)) {
            z = true;
        } else {
            z = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEnableFloatWindow, enable = ");
        sb.append(z);
        sb.append("isInBlackList = ");
        sb.append(this.LIZ);
        sb.append(", overallScore=");
        sb.append(fLIZ);
        sb.append(", threshold=");
        sb.append(f);
        sb.append("thresholdAB=");
        IXrConfigFetchApi iXrConfigFetchApiLJJJJI3 = XrConfigFetchImpl.LJJJJI();
        if (iXrConfigFetchApiLJJJJI3 != null) {
            iLJJ = iXrConfigFetchApiLJJJJI3.LJJ();
        } else {
            iLJJ = 0;
        }
        sb.append(iLJJ);
        sb.append(", thresholdSetting=");
        sb.append(this.LIZIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "CallFloatWindow", StringBuilderCache.release(sb), 1);
        if (!z) {
            String str = C1817500xHt.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", false);
            jSONObject.put("is_in_blacklist", this.LIZ);
            jSONObject.put("overall_score", Float.valueOf(fLIZ));
            jSONObject.put("threshold", Float.valueOf(f));
            IXrConfigFetchApi iXrConfigFetchApiLJJJJI4 = XrConfigFetchImpl.LJJJJI();
            if (iXrConfigFetchApiLJJJJI4 != null) {
                iLJJ3 = iXrConfigFetchApiLJJJJI4.LJJ();
            }
            jSONObject.put("thresholdAB", iLJJ3);
            jSONObject.put("threshold_setting", Float.valueOf(this.LIZIZ));
            C1817500xHt.LJJIIZI("xrtc_float_window_disable", jSONObject);
        }
        return z;
    }

    public C1821150xNm(boolean z, float f, C1821210xNs score_model) {
        Intrinsics.checkNotNullParameter(score_model, "score_model");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = score_model;
    }
}
