package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GC implements C13GD {
    public static final C13GC LIZ = new C13GC();

    @Override // X.C13GD
    public final boolean cancelAllRankTaskWithScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return false;
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> C13F2<BaseRankModel<ORIGIN_MODEL>> getCandidateManagerByScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return null;
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void registerScene(String sceneName, C20022813Fv<ORIGIN_MODEL> config) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void reportRankResult(C20022813Fv<ORIGIN_MODEL> sceneConfig, Map<String, String> result) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void startAsyncTask(C13GA<ORIGIN_MODEL> originChain) {
        Intrinsics.checkNotNullParameter(originChain, "originChain");
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> String startRankTask(String sceneName, C13GR rankSessionConfig, List<? extends BaseRankModel<ORIGIN_MODEL>> dataSource, C13GQ<ORIGIN_MODEL> callback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(rankSessionConfig, "rankSessionConfig");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return "Dolphin SDK is not ready.";
    }
}
