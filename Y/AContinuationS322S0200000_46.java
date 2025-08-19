package Y;

import X.C1AHP;
import X.C1AHU;
import X.C1AHW;
import X.C1AQB;
import X.C2181121AHr;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningFetchModel;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class AContinuationS322S0200000_46 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object then$3(AContinuationS322S0200000_46 aContinuationS322S0200000_46, Task task) {
        return ((MvChooseCoverBitmapCreator) aContinuationS322S0200000_46.l0).lambda$onCoverSeekDone$6((C1AQB) aContinuationS322S0200000_46.l1, task);
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS322S0200000_46 aContinuationS322S0200000_46, Task task) {
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig((BaseBannerView) result, (BannerInfo) aContinuationS322S0200000_46.l0, "im_banner_id");
        bannerWindowConfig.setShowDuration(5000);
        Function1 function1 = (Function1) aContinuationS322S0200000_46.l1;
        if (function1 != null) {
            function1.invoke(bannerWindowConfig);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$0(AContinuationS322S0200000_46 aContinuationS322S0200000_46, Task task) throws Exception {
        if (!task.isFaulted()) {
            ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
            if (chunkDataStream != null) {
                final CountDownLatch countDownLatch = (CountDownLatch) aContinuationS322S0200000_46.l0;
                final C1AHP c1ahp = (C1AHP) aContinuationS322S0200000_46.l1;
                chunkDataStream.subscribe(new ChunkDataObserver<LearnAssembleResponse>() { // from class: X.1AHS
                    public final AtomicInteger LIZ = new AtomicInteger(0);
                    public String LIZIZ;
                    public LearnAssembleResponse LIZJ;

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onComplete() {
                        countDownLatch.countDown();
                        C1AHW.LIZIZ(0, 1, null, this.LIZIZ);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onFailed(Throwable th) {
                        String message;
                        countDownLatch.countDown();
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        C1AHW.LIZIZ(1, 1, message, this.LIZIZ);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onNext(LearnAssembleResponse learnAssembleResponse) throws JSONException {
                        String imprId;
                        LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI;
                        FeedLearningResponse feedLearningResponseLIZIZ;
                        List<C414000G5b> listLJJLJ;
                        LogPbBean logPB;
                        LearnAssembleResponse learnAssembleResponse2 = learnAssembleResponse;
                        FeedLearningResponse feedLearningResponseLIZIZ2 = null;
                        if (learnAssembleResponse2 != null && (logPB = learnAssembleResponse2.getLogPB()) != null) {
                            imprId = logPB.getImprId();
                        } else {
                            imprId = null;
                        }
                        this.LIZIZ = imprId;
                        if (learnAssembleResponse2 != null) {
                            int i = this.LIZ.get();
                            if (i == 0) {
                                LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI2 = learnAssembleResponse2.LJJLIIIJLJLI();
                                if (assembleDataLJJLIIIJLJLI2 != null && (feedLearningResponseLIZIZ = assembleDataLJJLIIIJLJLI2.LIZIZ()) != null && (listLJJLJ = feedLearningResponseLIZIZ.LJJLJ()) != null && (!listLJJLJ.isEmpty())) {
                                    LearningFeedFirstDataManager.LJIIL = learnAssembleResponse2;
                                    c1ahp.p.set(true);
                                    countDownLatch.countDown();
                                    C1AHW.LIZ(0, 1, this.LIZIZ);
                                } else {
                                    this.LIZJ = learnAssembleResponse2;
                                    C1AHW.LIZ(1, 1, this.LIZIZ);
                                }
                            } else if (i == 1) {
                                if (LearningFeedFirstDataManager.LJIIL == null) {
                                    LearnAssembleResponse learnAssembleResponse3 = this.LIZJ;
                                    if (learnAssembleResponse3 != null && (assembleDataLJJLIIIJLJLI = learnAssembleResponse3.LJJLIIIJLJLI()) != null) {
                                        LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI3 = learnAssembleResponse2.LJJLIIIJLJLI();
                                        if (assembleDataLJJLIIIJLJLI3 != null) {
                                            feedLearningResponseLIZIZ2 = assembleDataLJJLIIIJLJLI3.LIZIZ();
                                        }
                                        assembleDataLJJLIIIJLJLI.LJ(feedLearningResponseLIZIZ2);
                                    }
                                    LearningFeedFirstDataManager.LJIIL = this.LIZJ;
                                    countDownLatch.countDown();
                                } else {
                                    C1AHP c1ahp2 = c1ahp;
                                    c1ahp2.q = learnAssembleResponse2;
                                    CountDownLatch countDownLatch2 = c1ahp2.o;
                                    if (countDownLatch2 != null) {
                                        countDownLatch2.countDown();
                                    }
                                }
                            }
                            this.LIZ.incrementAndGet();
                            return;
                        }
                        countDownLatch.countDown();
                        C1AHW.LIZIZ(1, 0, "FeedLearningResponse be null", this.LIZIZ);
                        throw new IllegalStateException("FeedLearningResponse cannot  be null");
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("source cannot be null");
        }
        ((CountDownLatch) aContinuationS322S0200000_46.l0).countDown();
        C1AHW.LIZIZ(1, 1, task.getError().toString(), null);
        throw task.getError();
    }

    public static final Object then$1(AContinuationS322S0200000_46 aContinuationS322S0200000_46, final Task task) throws Exception {
        if (!task.isFaulted()) {
            ChunkDataStream chunkDataStream = (ChunkDataStream) task.getResult();
            if (chunkDataStream != null) {
                final FeedLearningFetchModel feedLearningFetchModel = (FeedLearningFetchModel) aContinuationS322S0200000_46.l0;
                final C1AHU c1ahu = (C1AHU) aContinuationS322S0200000_46.l1;
                chunkDataStream.subscribe(new ChunkDataObserver<FeedLearningResponse>() { // from class: X.1AHq
                    public final AtomicInteger LIZ = new AtomicInteger(0);
                    public String LIZIZ;

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onComplete() {
                        C1AHW.LIZIZ(0, 0, null, this.LIZIZ);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onFailed(Throwable th) {
                        String message;
                        feedLearningFetchModel.d.set(false);
                        C2181121AHr c2181121AHr = feedLearningFetchModel.c;
                        String message2 = null;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        new RuntimeException(message);
                        c2181121AHr.getClass();
                        if (c2181121AHr.LJ) {
                            c2181121AHr.LIZJ.countDown();
                        }
                        if (th != null) {
                            message2 = th.getMessage();
                        }
                        C1AHW.LIZIZ(1, 0, message2, this.LIZIZ);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                    public final void onNext(FeedLearningResponse feedLearningResponse) throws JSONException {
                        String imprId;
                        LogPbBean logPB;
                        FeedLearningResponse feedLearningResponse2 = feedLearningResponse;
                        if (feedLearningResponse2 != null && (logPB = feedLearningResponse2.getLogPB()) != null) {
                            imprId = logPB.getImprId();
                        } else {
                            imprId = null;
                        }
                        this.LIZIZ = imprId;
                        if (feedLearningResponse2 == null) {
                            C2181121AHr c2181121AHr = feedLearningFetchModel.c;
                            new RuntimeException("FeedLearningResponse be null");
                            c2181121AHr.getClass();
                            if (c2181121AHr.LJ) {
                                c2181121AHr.LIZJ.countDown();
                            }
                            C1AHW.LIZIZ(1, 0, task.getError().toString(), this.LIZIZ);
                            return;
                        }
                        int i = this.LIZ.get();
                        if (i == 0) {
                            FeedLearningFetchModel feedLearningFetchModel2 = feedLearningFetchModel;
                            C1AHU c1ahu2 = c1ahu;
                            feedLearningFetchModel2.getClass();
                            FeedItemList feedItemListLJIL = FeedLearningFetchModel.LJIL(c1ahu2, feedLearningResponse2);
                            if (feedItemListLJIL.size() > 0) {
                                feedLearningFetchModel.d.set(true);
                                C2181121AHr c2181121AHr2 = feedLearningFetchModel.c;
                                c2181121AHr2.getClass();
                                c2181121AHr2.LIZ = feedItemListLJIL;
                                c2181121AHr2.LIZJ.countDown();
                                C1AHW.LIZ(0, 0, this.LIZIZ);
                            } else {
                                C1AHW.LIZ(1, 0, this.LIZIZ);
                            }
                        } else if (i == 1) {
                            FeedLearningFetchModel feedLearningFetchModel3 = feedLearningFetchModel;
                            C1AHU c1ahu3 = c1ahu;
                            feedLearningFetchModel3.getClass();
                            FeedItemList feedItemList = FeedLearningFetchModel.LJIL(c1ahu3, feedLearningResponse2);
                            C2181121AHr c2181121AHr3 = feedLearningFetchModel.c;
                            c2181121AHr3.getClass();
                            Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
                            c2181121AHr3.LIZIZ = feedItemList;
                            c2181121AHr3.LJ = false;
                            c2181121AHr3.LIZLLL.countDown();
                        }
                        this.LIZ.incrementAndGet();
                    }
                });
                return Unit.INSTANCE;
            }
            throw new RuntimeException("source cannot be null");
        }
        C2181121AHr c2181121AHr = ((FeedLearningFetchModel) aContinuationS322S0200000_46.l0).c;
        new RuntimeException("task.isFaulted");
        c2181121AHr.getClass();
        if (c2181121AHr.LJ) {
            c2181121AHr.LIZJ.countDown();
        }
        C1AHW.LIZIZ(1, 0, task.getError().toString(), null);
        throw task.getError();
    }

    public AContinuationS322S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
