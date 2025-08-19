package X;

import com.bytedance.dataplatform.ExperimentConfig;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14KR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) throws ExecutionException, InterruptedException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (Intrinsics.areEqual(str, "ug_f_project_redpackage_fmp_degradation")) {
            ExperimentConfig<Integer> experimentConfig = new ExperimentConfig<Integer>() { // from class: X.0UK5
                @Override // com.bytedance.dataplatform.ExperimentConfig
                public final /* bridge */ /* synthetic */ Integer getDefault() {
                    return null;
                }
            };
            Object experimentValue = ExperimentManager.getExperimentValue("ug_f_project_redpackage_fmp_degradation", Integer.class, null, experimentConfig.isEnable(), experimentConfig.isSticky(), true, experimentConfig.isBind2User(), null);
            if (experimentValue == null) {
                experimentValue = ABManager.getInstance().getValueSafely(true, "ug_f_project_redpackage_fmp_degradation", 31744, Integer.class, C14KS.LIZ);
            }
            return String.valueOf(experimentValue);
        }
        if (Intrinsics.areEqual(str, "ug_f_project_tasks_fmp_degradation")) {
            ExperimentConfig<Integer> experimentConfig2 = new ExperimentConfig<Integer>() { // from class: X.0UK6
                @Override // com.bytedance.dataplatform.ExperimentConfig
                public final /* bridge */ /* synthetic */ Integer getDefault() {
                    return null;
                }
            };
            Object experimentValue2 = ExperimentManager.getExperimentValue("ug_f_project_tasks_fmp_degradation", Integer.class, null, experimentConfig2.isEnable(), experimentConfig2.isSticky(), true, experimentConfig2.isBind2User(), null);
            if (experimentValue2 == null) {
                experimentValue2 = ABManager.getInstance().getValueSafely(true, "ug_f_project_tasks_fmp_degradation", 31744, Integer.class, C14KT.LIZ);
            }
            return String.valueOf(experimentValue2);
        }
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str);
        if (valueByKey == null) {
            return null;
        }
        return valueByKey.toString();
    }
}
