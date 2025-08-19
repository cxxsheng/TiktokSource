package X;

import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideCardPreloadExp;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.13Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CallableC20016413Dj<V> implements Callable {
    public static final CallableC20016413Dj<V> a = new CallableC20016413Dj<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String scene;
        String scene2;
        SmartSceneConfig sceneConfig;
        SmartSceneConfig sceneConfig2;
        C20016513Dk adQuickSlideCardPreloadConfig = AdQuickSlideCardPreloadExp.INSTANCE.getAdQuickSlideCardPreloadConfig();
        if (adQuickSlideCardPreloadConfig != null && adQuickSlideCardPreloadConfig.LIZ()) {
            SmartPlaytimePredictService.Companion.getClass();
            ISmartPlaytimePredictService iSmartPlaytimePredictService = C136J.LIZ;
            iSmartPlaytimePredictService.configOneNewService(adQuickSlideCardPreloadConfig.LIZJ());
            OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ = adQuickSlideCardPreloadConfig.LIZJ();
            if (onePlaytimePredictConfigLIZJ != null && (sceneConfig2 = onePlaytimePredictConfigLIZJ.getSceneConfig()) != null) {
                scene = sceneConfig2.getScene();
            } else {
                scene = null;
            }
            iSmartPlaytimePredictService.ensureEnvAvailable(scene);
            OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ2 = adQuickSlideCardPreloadConfig.LIZJ();
            if (onePlaytimePredictConfigLIZJ2 == null || (sceneConfig = onePlaytimePredictConfigLIZJ2.getSceneConfig()) == null || (scene2 = sceneConfig.getScene()) == null) {
                scene2 = "";
            }
            C1251490iYy.LIZ("start_prepare", scene2, null);
        }
        return Unit.INSTANCE;
    }
}
