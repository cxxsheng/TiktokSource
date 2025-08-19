package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ITo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471330ITo {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final double LJII;
    public final double LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedCalculateConfig{mMinRangeRobustFactor=");
        sb.append(this.LIZ);
        sb.append(", mMaxRangeRobustFactor=");
        sb.append(this.LIZIZ);
        sb.append(", mDefaultRangeRobustFactor=");
        sb.append(this.LIZJ);
        sb.append(", mRoughRTTms=");
        sb.append(this.LIZLLL);
        sb.append(", mAdjRangeSizeByte=");
        sb.append(this.LJ);
        sb.append(", mMinTaskSizeByte=");
        sb.append(this.LJFF);
        sb.append(", mMaxTaskSizeByte=");
        sb.append(this.LJI);
        sb.append(", mMinTaskDownloadMs=");
        sb.append(this.LJII);
        sb.append(", mMaxTaskDownloadMs=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C471330ITo(String str) {
        this.LIZ = 1.0f;
        this.LIZIZ = 1.0f;
        this.LIZJ = 1.0f;
        this.LJ = 81920000;
        this.LJI = 52428800L;
        this.LJII = 1.0E-4d;
        this.LJIIIIZZ = 1200000.0d;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.LIZ = (float) jSONObject.optDouble("min_range_robust_factor", 1.0d);
            this.LIZIZ = (float) jSONObject.optDouble("max_range_robust_factor", 1.0d);
            this.LIZJ = (float) jSONObject.optDouble("default_range_robust_factor", 1.0d);
            this.LIZLLL = jSONObject.optInt("rough_rtt_ms", 0);
            this.LJ = jSONObject.optInt("adj_range_size_byte", 81920000);
            this.LJFF = jSONObject.optInt("min_task_size_byte", 0);
            this.LJI = jSONObject.optLong("max_task_size_byte", 52428800L);
            this.LJII = jSONObject.optDouble("min_task_download_ms", 1.0E-4d);
            this.LJIIIIZZ = jSONObject.optDouble("max_task_download_ms", 1200000.0d);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.net17.spe19", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
