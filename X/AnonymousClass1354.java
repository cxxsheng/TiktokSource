package X;

import com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalListener;
import com.ss.android.ugc.aweme.ml.infra.FeatureDDPFConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1354, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1354 extends C19948612uf {
    public static final AnonymousClass1354 b = new AnonymousClass1354();
    public static boolean c;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureDDPFConfig fTypeDDPF;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeDDPF = features.getFTypeDDPF()) != null) {
            AnonymousClass1358.LIZIZ.getClass();
            if (!AnonymousClass1358.LIZJ && fTypeDDPF.getEnable()) {
                AnonymousClass1358.LIZJ = true;
                DDPFSignalListener.LIZIZ();
            }
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String feature, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return C19948712ug.LJIIJ(AnonymousClass1358.LIZIZ, feature, Float.valueOf(0.0f));
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && features.getFTypeDDPF() != null) {
            AnonymousClass1358 anonymousClass1358 = AnonymousClass1358.LIZIZ;
            anonymousClass1358.getClass();
            if (!AnonymousClass1358.LIZJ) {
                return;
            }
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            mapLIZLLL.put("ddpf_java_memory_level", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "java_memory_level", 0)));
            mapLIZLLL.put("ddpf_native_memory_level", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "native_memory_level", 0)));
            mapLIZLLL.put("ddpf_java_heap_used_memory", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "java_heap_used_memory", 0.0f)));
            mapLIZLLL.put("ddpf_java_heap_used_rate", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "java_heap_used_rate", 0.0f)));
            mapLIZLLL.put("ddpf_native_heap_used_memory", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "native_heap_used_memory", 0.0f)));
            mapLIZLLL.put("ddpf_java_used_rate", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "java_used_rate", 0.0f)));
            mapLIZLLL.put("ddpf_jank_cnt", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "jank_cnt", 0)));
            mapLIZLLL.put("ddpf_block_duration", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "block_duration", 0)));
            mapLIZLLL.put("ddpf_block_ratio", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "block_ratio", 0.0f)));
            mapLIZLLL.put("ddpf_check_type", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "check_type", 0)));
            mapLIZLLL.put("ddpf_jank_time", Long.valueOf(C19948712ug.LJIIIIZZ(anonymousClass1358, "jank_time", 0L)));
            mapLIZLLL.put("ddpf_jank_release_time", Float.valueOf(C19948712ug.LIZJ(anonymousClass1358, "jank_release_time", 0.0f)));
            mapLIZLLL.put("ddpf_is_jank", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "is_jank", 0)));
            mapLIZLLL.put("ddpf_anr_cnt", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "anr_cnt", 0)));
            mapLIZLLL.put("ddpf_is_anr", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "is_anr", 0)));
            mapLIZLLL.put("ddpf_anr_reason", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "anr_reason", 0)));
            mapLIZLLL.put("ddpf_anr_level", Integer.valueOf(C19948712ug.LJ(anonymousClass1358, "anr_level", 0)));
        }
    }
}
