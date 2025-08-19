package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedRefreshParam;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedUnreadRecommendManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0cdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023550cdK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "not_clear_stash_after_schema_or_request_exp", 31744, false)) {
            return;
        }
        FamiliarFeedPreloadManager familiarFeedPreloadManager = FamiliarFeedPreloadManager.f;
        if (familiarFeedPreloadManager.LJI()) {
            familiarFeedPreloadManager.LJJIJLIJ();
            C1024190ceM c1024190ceM = FamiliarFeedPreloadManager.h;
            KProperty<?>[] kPropertyArr = FamiliarFeedPreloadManager.g;
            c1024190ceM.LIZIZ(familiarFeedPreloadManager, kPropertyArr[0], 0);
            FamiliarFeedPreloadManager.j.LIZIZ(familiarFeedPreloadManager, kPropertyArr[2], 0L);
        }
        FamiliarFeedUnreadRecommendManager familiarFeedUnreadRecommendManager = FamiliarFeedUnreadRecommendManager.f;
        familiarFeedUnreadRecommendManager.LJJIIZ("clear All data");
        familiarFeedUnreadRecommendManager.LJIIL();
    }

    public static void LIZIZ(FamiliarFeedList familiarFeedList) {
        List arrayList;
        List<FamiliarFeed> items;
        FamiliarFeedModelUtils.INSTANCE.getClass();
        FamiliarFeedModelUtils.LJIILIIL(familiarFeedList);
        AnonymousClass1164.LIZIZ.LJIIIIZZ().LIZJ(familiarFeedList);
        FamiliarFeedModelUtils.LJIIL(familiarFeedList);
        FamiliarFeedModelUtils.LIZIZ(familiarFeedList);
        if (familiarFeedList == null || (items = familiarFeedList.getItems()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) items)) == null) {
            arrayList = new ArrayList();
        }
        FamiliarFeedModelUtils.LJIILLIIL(familiarFeedList, arrayList);
        if (familiarFeedList != null) {
            FamiliarFeedModelUtils.LJIILJJIL(familiarFeedList);
        }
    }

    public static FamiliarFeedStashType LIZJ(FTFeedRefreshParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strLIZJ = param.LIZJ();
        FamiliarFeedStashType familiarFeedStashTypeLIZ = param.LIZ();
        boolean zLJ = param.LJ();
        if (FamiliarFeedPreloadManager.f.LJJJI(strLIZJ, zLJ, param.LIZLLL())) {
            return FamiliarFeedStashType.PRELOAD;
        }
        if (FamiliarFeedUnreadRecommendManager.f.LJJIJLIJ(strLIZJ, zLJ)) {
            return FamiliarFeedStashType.CACHE_UNREAD;
        }
        return familiarFeedStashTypeLIZ;
    }

    public static List LIZLLL(FamiliarFeedStashType type) {
        FamiliarFeedList familiarFeedListLJ;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1023560cdL.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (familiarFeedListLJ = FamiliarFeedPreloadManager.f.LJ(true)) != null) {
                    return familiarFeedListLJ.getItems();
                }
                return null;
            }
            FamiliarFeedList familiarFeedListLJ2 = FamiliarFeedUnreadRecommendManager.f.LJ(true);
            if (familiarFeedListLJ2 != null) {
                return familiarFeedListLJ2.getItems();
            }
            return null;
        }
        FamiliarFeedList familiarFeedListLJ3 = C1024130ceG.h.LJ(true);
        if (familiarFeedListLJ3 != null) {
            return familiarFeedListLJ3.getItems();
        }
        return null;
    }
}
