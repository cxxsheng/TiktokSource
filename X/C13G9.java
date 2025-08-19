package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13G9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13G9 implements C13GD {
    public static final C13G9 LIZIZ = new C13G9();
    public static C13GD LIZ = C13GC.LIZ;

    public final synchronized C13GD LIZ() {
        C13GD c13gd;
        Object objNewInstance;
        if (!Intrinsics.areEqual(LIZ, C13GC.LIZ)) {
            return LIZ;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.dolphin_core.rerank.RankRealService").newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dolphin_api.rer.ran5", "getRealImpl", "java/lang/Exception", ProfileManager.VERSION);
            c13gd = C13GC.LIZ;
        }
        if (objNewInstance != null) {
            c13gd = (C13GD) objNewInstance;
            LIZ = c13gd;
            return c13gd;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.dolphin_api.rerank.api.IRankService");
    }

    @Override // X.C13GD
    public final boolean cancelAllRankTaskWithScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return LIZ().cancelAllRankTaskWithScene(sceneName);
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> C13F2<BaseRankModel<ORIGIN_MODEL>> getCandidateManagerByScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return LIZ().getCandidateManagerByScene(sceneName);
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void startAsyncTask(C13GA<ORIGIN_MODEL> originChain) {
        Intrinsics.checkNotNullParameter(originChain, "originChain");
        LIZ().startAsyncTask(originChain);
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void registerScene(String sceneName, C20022813Fv<ORIGIN_MODEL> config) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZ().registerScene(sceneName, config);
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> void reportRankResult(C20022813Fv<ORIGIN_MODEL> sceneConfig, Map<String, String> result) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(result, "result");
        LIZ().reportRankResult(sceneConfig, result);
    }

    @Override // X.C13GD
    public final <ORIGIN_MODEL> String startRankTask(String sceneName, C13GR rankSessionConfig, List<? extends BaseRankModel<ORIGIN_MODEL>> dataSource, C13GQ<ORIGIN_MODEL> callback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(rankSessionConfig, "rankSessionConfig");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LIZ().startRankTask(sceneName, rankSessionConfig, dataSource, callback);
    }
}
