package X;

import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideStyleConfig;
import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideStyleExperiment;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.13Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC20016713Dm<V> implements Callable {
    public static final CallableC20016713Dm<V> a = new CallableC20016713Dm<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String scene;
        String scene2;
        SmartSceneConfig sceneConfig;
        SmartSceneConfig sceneConfig2;
        AdQuickSlideStyleConfig adQuickSlideStyleConfig = AdQuickSlideStyleExperiment.INSTANCE.getAdQuickSlideStyleConfig();
        if (adQuickSlideStyleConfig != null && adQuickSlideStyleConfig.getEnableClientAiStyle()) {
            SmartPlaytimePredictService.Companion.getClass();
            ISmartPlaytimePredictService iSmartPlaytimePredictService = C136J.LIZ;
            iSmartPlaytimePredictService.configOneNewService(adQuickSlideStyleConfig.getModel());
            OnePlaytimePredictConfig model = adQuickSlideStyleConfig.getModel();
            if (model != null && (sceneConfig2 = model.getSceneConfig()) != null) {
                scene = sceneConfig2.getScene();
            } else {
                scene = null;
            }
            iSmartPlaytimePredictService.ensureEnvAvailable(scene);
            C20016913Do c20016913Do = C20016913Do.LIZ;
            OnePlaytimePredictConfig model2 = adQuickSlideStyleConfig.getModel();
            if (model2 == null || (sceneConfig = model2.getSceneConfig()) == null || (scene2 = sceneConfig.getScene()) == null) {
                scene2 = "";
            }
            c20016913Do.getClass();
            C20016913Do.LIZJ("start_prepare", scene2, null);
        }
        return Unit.INSTANCE;
    }
}
