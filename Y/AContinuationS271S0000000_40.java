package Y;

import X.C08D0;
import X.C19946012uF;
import X.C19WB;
import X.C20159913ne;
import X.C202377140m;
import X.RunnableC1294210jfs;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.geckox.GeckoGlobalManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AContinuationS271S0000000_40 implements Continuation {
    public final int $t;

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
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    public AContinuationS271S0000000_40(int i) {
        this.$t = i;
    }

    public static final Object then$0(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        C19946012uF.LIZ(new ARunnableS163S0000000_40(2));
        return null;
    }

    public static final Object then$1(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        C19946012uF.LIZ(new ARunnableS163S0000000_40(0));
        return null;
    }

    public static final Object then$2(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        C19946012uF.LIZ(new ARunnableS163S0000000_40(1));
        return null;
    }

    public static final Object then$4(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        C19WB.LIZJ = ((Boolean) task.getResult()).booleanValue();
        return null;
    }

    public static final Object then$7(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        GeckoGlobalManager.inst().resumeAllUpdate();
        return null;
    }

    public static final Object then$5(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        if (C20159913ne.LIZIZ < 2) {
            GeckoGlobalManager.inst().resumeAllUpdate();
        }
        C20159913ne.LIZIZ--;
        return null;
    }

    public static final Object then$6(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        if (C20159913ne.LIZ < 2) {
            GeckoGlobalManager.inst().resumeAllUpdate();
        }
        C20159913ne.LIZ--;
        return null;
    }

    public static final Object then$3(AContinuationS271S0000000_40 aContinuationS271S0000000_40, Task task) {
        Intrinsics.checkNotNull(task);
        if (((List) task.getResult()) != null && (!r0.isEmpty())) {
            if (!C202377140m.LJIIJJI) {
                FollowColdStartOptManager.LIZ.getClass();
                FollowColdStartOptManager.LIZ();
            } else {
                List<C08D0> list = (List) task.getResult();
                if (list != null) {
                    for (C08D0 c08d0 : list) {
                        FollowColdStartOptManager followColdStartOptManager = FollowColdStartOptManager.LIZ;
                        String strLIZ = c08d0.LIZ();
                        followColdStartOptManager.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1294210jfs(true, strLIZ));
                    }
                }
            }
            TrackerAttributionWrapper.LIZLLL("follow_aid_local_advance_check_cut", "com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedAidCacheAdvanceCheckComponent", "com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedAidCacheAdvanceCheckComponent$checkCachedAid$$inlined$continueWithUi$1", "then", "(Lbolts/Task;)Ljava/lang/Object;", "0");
        }
        return Unit.INSTANCE;
    }
}
