package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Gym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437410Gym {
    public float[] LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final int LIZ(float f) {
        float[] fArr = this.LIZ;
        if (fArr.length > 50) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bitrateFitterParams num: ");
                sb.append(fArr.length);
                TTVideoEngineLog.e("FitterInfo", StringBuilderCache.release(sb));
            }
            return 0;
        }
        double d = 0.0d;
        for (int i = 0; i < fArr.length; i++) {
            double d2 = 1.0d;
            for (int i2 = 0; i2 < (fArr.length - i) - 1; i2++) {
                d2 *= f;
            }
            d += d2 * fArr[i];
        }
        return (int) (((d * f) * 1024.0d) / 8.0d);
    }

    public final int LIZIZ(float f) {
        float[] fArr = this.LIZ;
        if (fArr == null) {
            TTVideoEngineLog.e("FitterInfo", "fitter params empty");
            return 0;
        }
        if (f <= this.LIZJ && f > 0.0f) {
            int i = this.LIZLLL;
            if (i == 0) {
                return LIZ(f);
            }
            if (i == 1) {
                if (fArr.length != 3) {
                    return 0;
                }
                double d = f;
                return (int) (((((fArr[0] / Math.pow(d, fArr[2])) + fArr[1]) * d) * 1024.0d) / 8.0d);
            }
            return LIZ(f);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.e("FitterInfo", String.format("preload second:%f, fitter duration:%d", Float.valueOf(f), Integer.valueOf(this.LIZJ)));
        }
        return 0;
    }

    public final void LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("func_params")) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "func_params");
                if (jSONArray.length() <= 0) {
                    return;
                }
                this.LIZ = new float[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.LIZ[i] = (float) jSONArray.optDouble(i);
                }
            }
            this.LIZIZ = jSONObject.optInt("header_size");
            this.LIZJ = jSONObject.optInt("duration");
            this.LIZLLL = jSONObject.optInt("func_method");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.med21", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
    }
}
