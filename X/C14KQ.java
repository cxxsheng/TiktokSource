package X;

import com.bytedance.dataplatform.ExperimentConfig;
import com.bytedance.dataplatform.ExperimentManager;
import java.util.HashMap;

/* renamed from: X.14KQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14KQ {
    public static Integer LIZ() {
        ExperimentConfig<Integer> experimentConfig = new ExperimentConfig<Integer>() { // from class: X.0UK4
            @Override // com.bytedance.dataplatform.ExperimentConfig
            public final boolean isEnable() {
                return true;
            }

            @Override // com.bytedance.dataplatform.ExperimentConfig
            public final Integer getDefault() {
                return 0;
            }
        };
        return (Integer) ExperimentManager.getExperimentValue("abtest_sdktestaaaa_anchor", Integer.class, 0, true, experimentConfig.isSticky(), true, experimentConfig.isBind2User(), null);
    }

    public static HashMap LIZIZ() {
        ExperimentConfig<HashMap<String, Object>> experimentConfig = new ExperimentConfig<HashMap<String, Object>>() { // from class: X.0UKj
            @Override // com.bytedance.dataplatform.ExperimentConfig
            public final /* bridge */ /* synthetic */ HashMap<String, Object> getDefault() {
                return null;
            }
        };
        return (HashMap) ExperimentManager.getExperimentValue("iesec_live_player_default_resolution", new AnonymousClass1054<HashMap<String, Object>>() { // from class: X.1055
        }.LIZ, null, experimentConfig.isEnable(), experimentConfig.isSticky(), true, experimentConfig.isBind2User(), null);
    }
}
