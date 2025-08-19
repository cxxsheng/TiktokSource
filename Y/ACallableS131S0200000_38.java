package Y;

import X.C10G5;
import X.C112J;
import X.C1750190vXK;
import X.C1919590zwY;
import X.C1919600zwZ;
import X.C19274710Mc;
import X.C19327310ce;
import X.C2262431DaA;
import X.C2262441DaB;
import X.C2262451DaC;
import X.C2262601DaR;
import X.C412290FzM;
import X.C549160LYx;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDiskCleanDialogSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingGlobalExperiment;
import com.ss.android.ugc.aweme.playlet.profiletab.api.PlayletTabApi;
import com.ss.android.ugc.aweme.playlet.profiletab.presenter.SeriesTabLoadCountSettings;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.tab.smart.ProfileTabDataPreloadHelper;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ACallableS131S0200000_38 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS131S0200000_38 aCallableS131S0200000_38) {
        C10G5 c10g5 = (C10G5) aCallableS131S0200000_38.l0;
        boolean z = true;
        if (((FeedItemList) aCallableS131S0200000_38.l1).getHasMore() != 1) {
            z = false;
        }
        c10g5.f = z;
        ((C10G5) aCallableS131S0200000_38.l0).g = ((FeedItemList) aCallableS131S0200000_38.l1).getCursor();
        return ((FeedItemList) aCallableS131S0200000_38.l1).getItems();
    }

    public static final Object call$2(ACallableS131S0200000_38 aCallableS131S0200000_38) {
        ACallableS131S0200000_38 aCallableS131S0200000_382 = (ACallableS131S0200000_38) aCallableS131S0200000_38.l0;
        FeedItemList feedItemList = (FeedItemList) aCallableS131S0200000_38.l1;
        aCallableS131S0200000_382.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchList() cachePostList other thread: ");
        sb.append(ThreadMethodProxy.currentThread());
        PandaLog.LIZLLL("AwemeModel", StringBuilderCache.release(sb));
        C2262431DaA c2262431DaA = (C2262431DaA) aCallableS131S0200000_382.l1;
        c2262431DaA.LJJJJI(feedItemList, c2262431DaA.e);
        PandaLog.LIZLLL("AwemeModel", "fetchList() cachePostList other thread end");
        return null;
    }

    public static final Object call$1(ACallableS131S0200000_38 aCallableS131S0200000_38) {
        int i;
        C19327310ce c19327310ce = (C19327310ce) aCallableS131S0200000_38.l0;
        C112J c112j = (C112J) aCallableS131S0200000_38.l1;
        c19327310ce.getClass();
        int i2 = C1919600zwZ.LIZJ;
        IMKevaConfig.Companion.getClass();
        int diskCleanDialogShowCount = C1750190vXK.LIZ().getDiskCleanDialogShowCount();
        long diskCleanDialogShowTime = C1750190vXK.LIZ().getDiskCleanDialogShowTime();
        long diskCleanDialogClickTime = C1750190vXK.LIZ().getDiskCleanDialogClickTime();
        long jCurrentTimeMillis = System.currentTimeMillis() - diskCleanDialogShowTime;
        boolean z = false;
        if (diskCleanDialogClickTime != 0 ? System.currentTimeMillis() - diskCleanDialogClickTime > C1919600zwZ.LIZIZ : !((diskCleanDialogShowCount < (i = C1919600zwZ.LIZJ) || jCurrentTimeMillis <= C1919600zwZ.LIZIZ) && (diskCleanDialogShowCount >= i || jCurrentTimeMillis <= C1919600zwZ.LIZ))) {
            if (DeviceInfo.LJI(c112j.LIZ) < ((C1919590zwY) ImDiskCleanDialogSettings.LIZIZ.getValue()).LIZLLL()) {
                z = true;
            }
        }
        C549160LYx.LIZ((C19327310ce) aCallableS131S0200000_38.l0, z);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS131S0200000_38 aCallableS131S0200000_38) throws JSONException {
        C2262441DaB c2262441DaB = (C2262441DaB) aCallableS131S0200000_38.l0;
        String str = ((C2262601DaR) aCallableS131S0200000_38.l1).LIZIZ;
        c2262441DaB.getClass();
        Lazy lazy = ProfileTabDataPreloadHelper.LIZ;
        FeedItemList feedItemListLIZ = ProfileTabDataPreloadHelper.LIZ(PreloadType.COLLECT, str);
        if (feedItemListLIZ == null) {
            feedItemListLIZ = C2262451DaC.LIZ((C2262601DaR) aCallableS131S0200000_38.l1);
        }
        feedItemListLIZ.setFetchType(((C2262601DaR) aCallableS131S0200000_38.l1).LIZ);
        if (feedItemListLIZ.getItems() != null) {
            List<Aweme> items = feedItemListLIZ.getItems();
            Intrinsics.checkNotNull(items);
            for (Aweme aweme : items) {
                LogPbBean logPb = feedItemListLIZ.getLogPb();
                Intrinsics.checkNotNull(logPb);
                aweme.setRequestId(logPb.getImprId());
            }
        }
        return feedItemListLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$3(ACallableS131S0200000_38 aCallableS131S0200000_38) throws JSONException {
        FeedItemList feedItemListLIZ;
        FeedItemList feedItemListM841clone;
        C2262601DaR c2262601DaR = (C2262601DaR) aCallableS131S0200000_38.l0;
        int i = c2262601DaR.LIZ;
        if (i != 10 && i == 2) {
            feedItemListLIZ = C2262451DaC.LIZIZ(c2262601DaR);
        } else {
            feedItemListLIZ = C2262451DaC.LIZ(c2262601DaR);
        }
        if (feedItemListLIZ != null) {
            feedItemListLIZ.setFetchType(((C2262601DaR) aCallableS131S0200000_38.l0).LIZ);
            if (((C2262431DaA) aCallableS131S0200000_38.l1).d == AwemeListFragment.AwemeListCategory.PublishMine && ((C2262601DaR) aCallableS131S0200000_38.l0).LIZLLL == 0) {
                if (SettingsManager.getInstance().getBooleanValue("profile_fix_empty_post_data", true) && ((C2262431DaA) aCallableS131S0200000_38.l1).mData != 0 && CollectionUtils.isEmpty(feedItemListLIZ.getItems())) {
                    ((FeedItemList) ((C2262431DaA) aCallableS131S0200000_38.l1).mData).setItems(feedItemListLIZ.getItems());
                }
                if (((C2262601DaR) aCallableS131S0200000_38.l0).LJIILJJIL != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchList() cachePostList start thread: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    PandaLog.LIZLLL("AwemeModel", StringBuilderCache.release(sb));
                    if (feedItemListLIZ.size() > 9 && feedItemListLIZ.getItems() != null) {
                        feedItemListM841clone = feedItemListLIZ.m841clone();
                        feedItemListM841clone.setItems(feedItemListM841clone.getItems().subList(0, 9));
                    } else {
                        feedItemListM841clone = feedItemListLIZ;
                    }
                    Task.callInBackground(new ACallableS131S0200000_38(aCallableS131S0200000_38, feedItemListM841clone, 2));
                }
            }
            if (feedItemListLIZ.getItems() != null) {
                for (Aweme aweme : feedItemListLIZ.getItems()) {
                    if (feedItemListLIZ.getLogPb() != null) {
                        aweme.setRequestId(feedItemListLIZ.getLogPb().getImprId());
                    }
                }
            }
        }
        return feedItemListLIZ;
    }

    public static final Object call$6(ACallableS131S0200000_38 aCallableS131S0200000_38) {
        String str;
        String str2;
        String str3;
        Long l;
        if (!SeriesTabAutoLandingExperiment.LIZ() && !SeriesTabAutoLandingGlobalExperiment.LIZ()) {
            PlayletTabApi.LIZ.getClass();
            PlayletTabApi playletTabApiLIZ = C412290FzM.LIZ();
            long j = ((C19274710Mc) aCallableS131S0200000_38.l0).a;
            int iLIZ = SeriesTabLoadCountSettings.LIZ();
            Object obj = ((Object[]) aCallableS131S0200000_38.l1)[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = ((Object[]) aCallableS131S0200000_38.l1)[2];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            return playletTabApiLIZ.getPlayletTabList(j, iLIZ, (String) obj, (String) obj2, null, null, null, null).get();
        }
        PlayletTabApi.LIZ.getClass();
        PlayletTabApi playletTabApiLIZ2 = C412290FzM.LIZ();
        long j2 = ((C19274710Mc) aCallableS131S0200000_38.l0).a;
        int iLIZ2 = SeriesTabLoadCountSettings.LIZ();
        Object obj3 = ((Object[]) aCallableS131S0200000_38.l1)[1];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) obj3;
        Object obj4 = ((Object[]) aCallableS131S0200000_38.l1)[2];
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
        String str5 = (String) obj4;
        Object[] objArr = (Object[]) aCallableS131S0200000_38.l1;
        Object obj5 = objArr[3];
        if (obj5 instanceof String) {
            str = (String) obj5;
        } else {
            str = null;
        }
        Object obj6 = objArr[4];
        if (obj6 instanceof String) {
            str2 = (String) obj6;
        } else {
            str2 = null;
        }
        Object obj7 = objArr[5];
        if (obj7 instanceof String) {
            str3 = (String) obj7;
        } else {
            str3 = null;
        }
        Object obj8 = objArr[6];
        if (obj8 instanceof Long) {
            l = (Long) obj8;
        } else {
            l = null;
        }
        return playletTabApiLIZ2.getPlayletTabList(j2, iLIZ2, str4, str5, str, str2, str3, l).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[PHI: r0 r2 r12
      0x0067: PHI (r0v109 com.ss.android.ugc.aweme.feed.model.FeedItemList) = (r0v91 com.ss.android.ugc.aweme.feed.model.FeedItemList), (r0v110 com.ss.android.ugc.aweme.feed.model.FeedItemList) binds: [B:137:0x02dc, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r2v18 ??) = (r2v29 ??), (r2v30 ??) binds: [B:137:0x02dc, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r12v9 com.ss.android.ugc.aweme.feed.model.FeedItemList) = (r12v4 com.ss.android.ugc.aweme.feed.model.FeedItemList), (r12v10 com.ss.android.ugc.aweme.feed.model.FeedItemList) binds: [B:137:0x02dc, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[PHI: r0 r2 r12
      0x0069: PHI (r0v108 com.ss.android.ugc.aweme.feed.model.FeedItemList) = (r0v106 com.ss.android.ugc.aweme.feed.model.FeedItemList), (r0v109 com.ss.android.ugc.aweme.feed.model.FeedItemList) binds: [B:135:0x02d7, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r2v17 ??) = (r2v15 ??), (r2v18 ??) binds: [B:135:0x02d7, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0069: PHI (r12v8 com.ss.android.ugc.aweme.feed.model.FeedItemList) = (r12v6 com.ss.android.ugc.aweme.feed.model.FeedItemList), (r12v9 com.ss.android.ugc.aweme.feed.model.FeedItemList) binds: [B:135:0x02d7, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[PHI: r0 r2 r12
      0x006b: PHI (r0v107 com.ss.android.ugc.aweme.feed.model.FeedItemList) = 
      (r0v108 com.ss.android.ugc.aweme.feed.model.FeedItemList)
      (r0v109 com.ss.android.ugc.aweme.feed.model.FeedItemList)
      (r0v110 com.ss.android.ugc.aweme.feed.model.FeedItemList)
     binds: [B:23:0x0069, B:22:0x0067, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r2v16 ??) = (r2v17 ??), (r2v18 ??), (r2v19 ??) binds: [B:23:0x0069, B:22:0x0067, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r12v7 com.ss.android.ugc.aweme.feed.model.FeedItemList) = 
      (r12v8 com.ss.android.ugc.aweme.feed.model.FeedItemList)
      (r12v9 com.ss.android.ugc.aweme.feed.model.FeedItemList)
      (r12v10 com.ss.android.ugc.aweme.feed.model.FeedItemList)
     binds: [B:23:0x0069, B:22:0x0067, B:21:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0220  */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS131S0200000_38 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS131S0200000_38.call$4(Y.ACallableS131S0200000_38):java.lang.Object");
    }

    public ACallableS131S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
