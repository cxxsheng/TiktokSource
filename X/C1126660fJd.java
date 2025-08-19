package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.campaign.coin.awardpendant.pipeline.ExpandAwardTaskPipeline;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126660fJd {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1125690fI4 LIZ(C1126590fJW bigAwardTaskInfo, C1125560fHr taskViewManager, C0JYU taskManager) {
        Intrinsics.checkNotNullParameter(bigAwardTaskInfo, "bigAwardTaskInfo");
        Intrinsics.checkNotNullParameter(taskViewManager, "taskViewManager");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        if (Intrinsics.areEqual(bigAwardTaskInfo.LJ(), GeckoXAdapter.INVALID_BUCKET_ID)) {
            return new C1126610fJY(taskViewManager, taskManager);
        }
        return new ExpandAwardTaskPipeline(taskViewManager, taskManager);
    }
}
