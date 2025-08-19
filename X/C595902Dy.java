package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManagerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C595902Dy {
    public static final C595902Dy LIZ = new C595902Dy();

    public static void LIZ(List awemeList) {
        List listEmptyList;
        int iIntValue;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ABConfig.LIZ.getClass();
        if (((Number) ABConfig.LJJJI.getValue()).intValue() == 1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : awemeList) {
                if (((C13WP) obj).LJI == -1) {
                    arrayList.add(obj);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortByScoreIfNeed needScore size=");
            sb.append(arrayList.size());
            C13WO.LIZ(StringBuilderCache.release(sb));
            if (arrayList.isEmpty()) {
                if (awemeList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(awemeList, new Comparator() { // from class: X.02Dz
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C13WP) t3).LJI), Integer.valueOf(((C13WP) t2).LJI));
                        }
                    });
                    return;
                }
                return;
            }
            C13WO.LIZLLL(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((C13WP) it.next()).LIZ;
                Intrinsics.checkNotNull(aweme);
                arrayList2.add(aweme);
            }
            ABConfig.LIZ.getClass();
            if (((Number) ABConfig.LJJJI.getValue()).intValue() == 1) {
                C448401i3 c448401i3 = (C448401i3) ABConfig.GoldenHouseContentEvaluateConfigExp.LIZIZ.getValue();
                Object obj2 = null;
                try {
                    ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
                    if (iCommonFeedServiceLJJJ != null) {
                        iCommonFeedServiceLJJJ.LJIIL();
                        FeedEvaluateServiceImpl feedEvaluateServiceImpl = FeedEvaluateServiceImpl.LIZ;
                        String strLIZ = c448401i3.LIZ();
                        Integer[] numArrLIZIZ = c448401i3.LIZIZ();
                        ArrayList arrayList3 = new ArrayList(numArrLIZIZ.length);
                        int i = 0;
                        for (Integer num : numArrLIZIZ) {
                            i++;
                            arrayList3.add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(num.intValue())));
                        }
                        objCreateFailure = feedEvaluateServiceImpl.LIZ(strLIZ, arrayList2, MapsKt__MapsKt.toMap(arrayList3));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.gol2.AiManager", "scoreAwemes", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C13WO.LIZ("scoreAwemes failed:" + thM1869exceptionOrNullimpl.getMessage());
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj2 = objCreateFailure;
                }
                listEmptyList = (List) obj2;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.size() != arrayList.size()) {
                C13WO.LIZ("scoreAwemes size not match");
                return;
            }
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C13WP c13wp = (C13WP) next;
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i2);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                c13wp.LJI = iIntValue;
                String str = DataManagerV2.LIZ;
                C13WR.LIZ(c13wp);
                i2 = i3;
            }
            if (awemeList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(awemeList, new Comparator() { // from class: X.02E0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C13WP) t3).LJI), Integer.valueOf(((C13WP) t2).LJI));
                    }
                });
            }
            C13WO.LIZ("sortByScoreIfNeed after sort");
            C13WO.LIZLLL(awemeList);
        }
    }
}
