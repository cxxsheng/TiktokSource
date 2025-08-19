package X;

import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1D94, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D94 {
    public static long LIZIZ() {
        return NetworkUtils.getServerTime();
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if ((aweme.getGuideBtnType() != 7 && ((aweme.getGuideBtnType() != 8 || !IMFeedShareGuideBarExperiment.LIZ()) && aweme.getGuideBtnType() != 9 && aweme.getGuideBtnType() != 12 && !((Boolean) IMFeedShareGuideBarExperiment.LIZJ.getValue()).booleanValue())) || !AccountProxyService.get().userService().isLogin() || aweme.isFamiliar() || aweme.getFollowStatus() == 2) {
            return false;
        }
        int iLIZ = C1738750vEs.LIZ();
        List<Integer> listLIZ = IMFeedShareGuideBarExperiment.LIZIZ().LIZ();
        if ((listLIZ != null && !listLIZ.isEmpty() && !listLIZ.contains(Integer.valueOf(iLIZ)) && !((Boolean) IMFeedShareGuideBarExperiment.LIZJ.getValue()).booleanValue()) || C193E.LIZIZ(aweme) || CoCreatorUtils.LJI(aweme) != -1) {
            return false;
        }
        return true;
    }

    public static boolean LJ(boolean z) {
        int iLJIILIIL = C1754050vdY.LJ().LJIILIIL();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCanShowInFrequencyControl currentShowCount ");
        sb.append(iLJIILIIL);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        if (iLJIILIIL >= IMFeedShareGuideBarExperiment.LIZIZ().LJII()) {
            double d = 60;
            long jLIZLLL = (long) (IMFeedShareGuideBarExperiment.LIZIZ().LIZLLL() * d * d);
            if (jLIZLLL > 0) {
                long jLIZIZ = LIZIZ() - C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_last_show_time", 0L);
                if (jLIZIZ < jLIZLLL) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("老的时间间隔不满足，还剩");
                    long j = jLIZLLL - jLIZIZ;
                    sb2.append((j / 60.0f) / 60.0f);
                    sb2.append('h');
                    StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("FeedImShareGuidePresentshouldShowInternal exitHours 退场,left=");
                    sb3.append(j);
                    C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb3));
                    return false;
                }
            }
            if (z) {
                C1754050vdY.LJ().LIZ.storeInt("key_feed_share_guide_bar_show_count", 0);
                return true;
            }
            return true;
        }
        return true;
    }

    public static String LIZJ(BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter, String str) {
        if (str == null || baseFeedImShareGuidePresenter == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(baseFeedImShareGuidePresenter.getClass()).getSimpleName());
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LJI(BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter, Aweme aweme, String str) {
        if (aweme == null) {
            return false;
        }
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, 17, str, null) || !LIZLLL(aweme)) {
            return false;
        }
        double d = 60;
        return LJFF(baseFeedImShareGuidePresenter, aweme, C1754050vdY.LJ().LIZ.getLong("key_feed_share_guide_bar_freq_time", 0L), (long) (IMFeedShareGuideBarExperiment.LIZIZ().LJ() * d * d));
    }

    public static void LIZ(final String str, final boolean z, ConcurrentMap... maps) {
        Intrinsics.checkNotNullParameter(maps, "maps");
        int i = 0;
        if (C3262018f.LIZ <= 0 || str == null) {
            return;
        }
        if (C00F4.LIZ == 1) {
            int length = maps.length;
            while (i < length) {
                final ConcurrentMap concurrentMap = maps[i];
                if (!Intrinsics.areEqual(concurrentMap.get(str), Boolean.valueOf(z))) {
                    Task.call(new Callable() { // from class: X.03pC
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            concurrentMap.put(str, Boolean.valueOf(z));
                            return Unit.INSTANCE;
                        }
                    });
                }
                i++;
            }
            return;
        }
        int length2 = maps.length;
        while (i < length2) {
            ConcurrentMap concurrentMap2 = maps[i];
            if (!Intrinsics.areEqual(concurrentMap2.get(str), Boolean.valueOf(z))) {
                concurrentMap2.put(str, Boolean.valueOf(z));
            }
            i++;
        }
    }

    public static boolean LJFF(BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter, Aweme aweme, long j, long j2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if ((j2 > 0 && LIZIZ() - j < j2 && !C2248961CtX.LIZ(LIZJ(baseFeedImShareGuidePresenter, aweme.getAid()))) || !LJ(false)) {
            return false;
        }
        return true;
    }
}
