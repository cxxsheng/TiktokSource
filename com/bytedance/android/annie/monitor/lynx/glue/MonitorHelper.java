package com.bytedance.android.annie.monitor.lynx.glue;

import X.C1429820nCb;
import X.C1482800oa3;
import android.text.TextUtils;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.lynx.tasm.LynxView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MonitorHelper {
    public static final /* synthetic */ int LIZ = 0;

    public enum SampleLevel {
        NO_SAMPLE(0),
        SAMPLE_LEVEL_2(2);

        public final int level;

        public final int getLevel() {
            return this.level;
        }

        SampleLevel(int i) {
            this.level = i;
        }
    }

    public static String LIZIZ() {
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            Boolean boolLIZ = AnnieConfigSettingKeys.METRIC_TIMING_SWITCH.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "METRIC_TIMING_SWITCH.value");
            if (boolLIZ.booleanValue()) {
                return "perf_ready";
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final String LIZJ(String bizKey) {
        String str;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
            str = "88888";
        }
        if (TextUtils.isEmpty(str)) {
            return "88888";
        }
        return str;
    }

    @JvmStatic
    public static final void LIZ(LynxView lynxView, String key, String value) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LynxViewMonitor.Companion.getINSTANCE().LIZ(lynxView, key, value);
    }

    @JvmStatic
    public static final void LIZLLL(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        int level = SampleLevel.NO_SAMPLE.getLevel();
        LynxViewMonitor.Companion.getINSTANCE().getClass();
        LynxViewMonitor.LJ(lynxView, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, level);
    }
}
