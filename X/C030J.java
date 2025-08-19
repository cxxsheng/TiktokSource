package X;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030J {
    public static final List<QIPresenter> LIZ(FeedDecoupleScene scene, QIPresenter hostPresenter) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(hostPresenter, "hostPresenter");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_extend_FeedDecoupleService = MonsterSingleTon.com_ss_android_ugc_aweme_feed_extend_FeedDecoupleService(true);
        if (setCom_ss_android_ugc_aweme_feed_extend_FeedDecoupleService == null) {
            setCom_ss_android_ugc_aweme_feed_extend_FeedDecoupleService = SetsKt__SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_feed_extend_FeedDecoupleService) {
            if (((FeedDecoupleService) obj).scene() == scene) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FeedDecoupleService) it.next()).LIZIZ();
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS55S0000000_1(18));
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            ((FeedDecoupleService) next).LIZIZ();
            arrayList3.add(next);
        }
        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS55S0000000_1(19));
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = listSortedWith.iterator();
        while (it3.hasNext()) {
            QIPresenter qIPresenterLIZ = ((FeedDecoupleService) it3.next()).LIZ();
            if (qIPresenterLIZ != null) {
                arrayList4.add(qIPresenterLIZ);
            }
        }
        arrayList4.add(hostPresenter);
        Iterator it4 = listSortedWith2.iterator();
        while (it4.hasNext()) {
            QIPresenter qIPresenterLIZ2 = ((FeedDecoupleService) it4.next()).LIZ();
            if (qIPresenterLIZ2 != null) {
                arrayList4.add(qIPresenterLIZ2);
            }
        }
        return arrayList4;
    }
}
