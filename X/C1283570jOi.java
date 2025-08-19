package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.apm6.util.SizeUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import org.json.JSONObject;

/* renamed from: X.0jOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283570jOi implements InterfaceC1283850jPA {
    public C1286900jU5 LIZ;

    @Override // X.InterfaceC1283850jPA
    public final C1286900jU5 getConfig() {
        return this.LIZ;
    }

    public C1283570jOi() {
        if (ApmContext.isDebugMode()) {
            Logger.d("APM6-Traffic-Config", "TrafficConfigManager constructed");
        }
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jTm
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                C1283570jOi c1283570jOi = this.LIZ;
                c1283570jOi.getClass();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("traffic")) != null) {
                    boolean z = true;
                    if (ApmContext.isDebugMode()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseConfig: ");
                        sb.append(jSONObjectOptJSONObject);
                        Logger.d("APM6-Traffic-Config", StringBuilderCache.release(sb));
                    }
                    C1286900jU5 c1286900jU5 = new C1286900jU5();
                    c1286900jU5.LIZ = jSONObjectOptJSONObject;
                    if (jSONObjectOptJSONObject.optInt("cause_analysis", 0) != 1) {
                        z = false;
                    }
                    c1286900jU5.LIZIZ = z;
                    if (z) {
                        long jOptInt = jSONObjectOptJSONObject.optInt("exception_threshold_mb", LivePhotoEditExperiments.DEFAULT);
                        SizeUnit sizeUnit = SizeUnit.MB;
                        c1286900jU5.LIZJ = jOptInt * sizeUnit.getBytes();
                        c1286900jU5.LIZLLL = jSONObjectOptJSONObject.optInt("exception_threshold_bg_mb", LivePhotoEditExperiments.DEFAULT) * sizeUnit.getBytes();
                        c1286900jU5.LJ = jSONObjectOptJSONObject.optInt("high_freq_threshold", CameraPositionSearchWaitTime.DEFAULT);
                        c1286900jU5.LJFF = jSONObjectOptJSONObject.optDouble("large_usage_threshold_mb", 10.0d) * sizeUnit.getBytes();
                        c1286900jU5.LJI = jSONObjectOptJSONObject.optDouble("alog_record_threshold", 100.0d) * SizeUnit.KB.getBytes();
                    }
                    c1286900jU5.LJII = jSONObjectOptJSONObject.optLong("record_usage_kb", 1L) * SizeUnit.KB.getBytes();
                    c1283570jOi.LIZ = c1286900jU5;
                    C1286340jTB.LIZ.LIZIZ(c1286900jU5);
                }
            }
        });
    }
}
