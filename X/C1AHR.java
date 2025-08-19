package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedListNewChunkExperiment;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1AHR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHR<V> implements Callable {
    public final /* synthetic */ C1AHP a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public C1AHR(C1AHP c1ahp, boolean z, boolean z2) {
        this.a = c1ahp;
        this.b = z;
        this.c = z2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        LearnAssembleResponse learnAssembleResponseLIZJ;
        FeedLearningResponse feedLearningResponseLIZIZ;
        long j;
        try {
            if (((Number) LearningFeedListNewChunkExperiment.LIZ.getValue()).intValue() == 1) {
                LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
                learnAssembleResponseLIZJ = LearningFeedFirstDataManager.LIZLLL(this.a, this.b);
            } else {
                LearningFeedFirstDataManager learningFeedFirstDataManager2 = LearningFeedFirstDataManager.LIZ;
                learnAssembleResponseLIZJ = LearningFeedFirstDataManager.LIZJ(this.a, this.b);
            }
            if (this.c) {
                LearningFeedFirstDataManager learningFeedFirstDataManager3 = LearningFeedFirstDataManager.LIZ;
                ILearningLaunchStatistics iLearningLaunchStatisticsLIZIZ = LearningFeedFirstDataManager.LIZIZ();
                BaseHttpRequestInfo<?> baseHttpRequestInfo = learnAssembleResponseLIZJ.b;
                long j2 = 0;
                if (baseHttpRequestInfo != null) {
                    j = baseHttpRequestInfo.requestStart;
                } else {
                    j = 0;
                }
                iLearningLaunchStatisticsLIZIZ.LJI(j);
                ILearningLaunchStatistics iLearningLaunchStatisticsLIZIZ2 = LearningFeedFirstDataManager.LIZIZ();
                BaseHttpRequestInfo<?> baseHttpRequestInfo2 = learnAssembleResponseLIZJ.b;
                if (baseHttpRequestInfo2 != null) {
                    j2 = baseHttpRequestInfo2.requestEnd;
                }
                iLearningLaunchStatisticsLIZIZ2.LJIIJ(j2);
                LearningFeedFirstDataManager.LIZIZ().LJIIIZ();
            }
            LearningFeedFirstDataManager.LJIIIIZZ.set(true);
            LearningFeedFirstDataManager.LJFF.set(0);
            LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI = learnAssembleResponseLIZJ.LJJLIIIJLJLI();
            if (assembleDataLJJLIIIJLJLI != null && (feedLearningResponseLIZIZ = assembleDataLJJLIIIJLJLI.LIZIZ()) != null) {
                feedLearningResponseLIZIZ.b = false;
            }
            LearningFeedFirstDataManager.LIZLLL = true;
            LearningFeedFirstDataManager.LJIIIZ.onNext(learnAssembleResponseLIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.lea.man.LearningFeedFirstDataManager$request$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            this.a.b.postValue(C1AHK.LIZIZ);
        }
        return Unit.INSTANCE;
    }
}
