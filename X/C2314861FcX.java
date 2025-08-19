package X;

import bytekn.foundation.concurrent.executor.ThreadPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314861FcX implements InterfaceC2314811FcS {
    public final EffectConfig LIZ;
    public final ModelConfigArbiter LIZIZ;
    public final C2315271FdC LIZJ;
    public final C2314921Fcd LIZLLL;
    public final C2314851FcW LJ;
    public final InterfaceExecutorC20350214dF LJFF;

    @Override // X.InterfaceC2314811FcS
    public final C2314901Fcb<C2316131Fea> fetchEffect(C2301681EwN arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        C2314901Fcb<C2316131Fea> c2314901FcbFetchEffect = new C2314761FcN(this.LIZ).fetchEffect(arguments);
        arguments.LJ = this.LJFF;
        return new C2314851FcW((C2314841FcV) c2314901FcbFetchEffect, arguments, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LIZ);
    }

    public final void LIZIZ(List list, Map map) {
        C2314851FcW c2314851FcW = this.LJ;
        C2316831Ffi c2316831Ffi = new C2316831Ffi();
        c2314851FcW.getClass();
        C2314851FcW.LJIIJJI(c2314851FcW, new C2301681EwN(C2315021Fcn.LIZ(c2314851FcW.LJIIIIZZ, list, map), null, null, c2316831Ffi));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Collection LIZ(C2314861FcX c2314861FcX, String[] strArr) {
        Object objCreateFailure;
        ModelConfigArbiter.Companion.getClass();
        int i = 0;
        C2314891Fca c2314891FcaLIZIZ = ModelConfigArbiter.LIZIZ(ModelConfigArbiter.Companion.LIZ(), 0);
        if (c2314891FcaLIZIZ == null) {
            return new ArrayList();
        }
        try {
            C2314851FcW c2314851FcW = c2314861FcX.LJ;
            c2314851FcW.getClass();
            objCreateFailure = new FetchModelTask(c2314851FcW.LJIIIIZZ, c2314851FcW.LJFF, c2314851FcW.LJI, c2314851FcW.LJII, null, i, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2032).LJIIJ(0, strArr, c2314891FcaLIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.eff1.alg.AlgorithmEffectFetcher", "collectNeedDownloadModelsListNonBlocking", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ArrayList arrayList = new ArrayList();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = arrayList;
        }
        return (Collection) objCreateFailure;
    }

    public C2314861FcX(EffectConfig algorithmConfig, ModelConfigArbiter modelConfigArbiter, C2315271FdC buildInAssetsManager, C2314921Fcd algorithmModelCache) {
        Intrinsics.checkNotNullParameter(algorithmConfig, "algorithmConfig");
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        this.LIZ = algorithmConfig;
        this.LIZIZ = modelConfigArbiter;
        this.LIZJ = buildInAssetsManager;
        this.LIZLLL = algorithmModelCache;
        this.LJ = new C2314851FcW(null, null, modelConfigArbiter, buildInAssetsManager, algorithmModelCache, algorithmConfig);
        int i = algorithmConfig.LJJIFFI + 8;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[初始化][模型线程池][最大并发任务数:");
        sb.append(i);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        this.LJFF = ThreadPool.LIZ.createFixedExecutor(i, 15000L);
    }
}
