package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.init.FetchIMFollowListRequest;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0y54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847990y54<TTaskResult, TContinuationResult> implements Continuation {
    public static final C1847990y54<TTaskResult, TContinuationResult> a = new C1847990y54<>();

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
        int followingCount;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delayFetchRelation, maxTime:");
        sb.append(C1754050vdY.LJ().LJJIJIIJIL());
        sb.append(", dbCount:");
        C194974119t.LJIILLIIL().getClass();
        sb.append(C194974119t.LJIIL("IMInitTaskManager-delayFetchRelation-1", false));
        sb.append(", followingCount:");
        User userLIZIZ = C0FQE.LIZIZ();
        int followingCount2 = -1;
        if (userLIZIZ != null) {
            followingCount = userLIZIZ.getFollowingCount();
        } else {
            followingCount = -1;
        }
        sb.append(followingCount);
        IMLog.i(StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.INIT;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("maxTime", Long.valueOf(C1754050vdY.LJ().LJJIJIIJIL()));
        C194974119t.LJIILLIIL().getClass();
        pairArr[1] = TuplesKt.to("dbCount", Integer.valueOf(C194974119t.LJIIL("IMInitTaskManager-delayFetchRelation-2", false)));
        User userLIZIZ2 = C0FQE.LIZIZ();
        if (userLIZIZ2 != null) {
            followingCount2 = userLIZIZ2.getFollowingCount();
        }
        pairArr[2] = TuplesKt.to("followingCount", Integer.valueOf(followingCount2));
        IMLog2.LJIIJ(iMModuleTag, "delayFetchRelation", MapsKt__MapsKt.mapOf(pairArr));
        PlatformAbility.LIZIZ.getLego().LIZLLL(new FetchIMFollowListRequest());
        return null;
    }
}
