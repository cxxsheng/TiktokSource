package X;

import Y.AObserverS274S0100000_48;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D99, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D99 extends FeedImShareGuideObserver {
    public static final /* synthetic */ int LJIIIZ = 0;

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver
    public final boolean LIZ(PlayEvent playEvent) {
        Intrinsics.checkNotNullParameter(playEvent, "playEvent");
        C1849400y7L c1849400y7L = FeedImShareGuidePresenterV2.Companion;
        VideoItemParams videoItemParams = this.LIZIZ;
        c1849400y7L.getClass();
        int iLIZ = C1849400y7L.LIZ(videoItemParams);
        int i = C1D9B.LIZ[playEvent.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (!C968710bCs.LIZ()) {
                            return false;
                        }
                        List<Integer> listLJFF = C968710bCs.LIZ.LJFF();
                        if (listLJFF == null) {
                            listLJFF = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (!listLJFF.contains(Integer.valueOf(iLIZ))) {
                            return false;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (!C968710bCs.LIZ()) {
                        return false;
                    }
                    List<Integer> listLJI = C968710bCs.LIZ.LJI();
                    if (listLJI == null) {
                        listLJI = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listLJI.contains(Integer.valueOf(iLIZ))) {
                        return false;
                    }
                }
            } else {
                if (!C968710bCs.LIZ()) {
                    return false;
                }
                List<Integer> listLJII = C968710bCs.LIZ.LJII();
                if (listLJII == null) {
                    listLJII = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!listLJII.contains(Integer.valueOf(iLIZ))) {
                    return false;
                }
            }
        } else {
            if (!C968710bCs.LIZ()) {
                return false;
            }
            List<Integer> listLIZ = C968710bCs.LIZ.LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listLIZ.contains(Integer.valueOf(iLIZ))) {
                return false;
            }
        }
        if (!super.LIZ(playEvent)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver
    public final void LIZJ(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        this.LJ = fragment;
        this.LJFF = feedItemViewModel;
        feedItemViewModel.A4.observe(fragment, new AObserverS274S0100000_48(this, 18));
        LJ(fragment, feedItemViewModel);
        LJFF(fragment, feedItemViewModel);
        LIZLLL(fragment, feedItemViewModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D99(QContext qContext, VideoItemParams videoItemParams, Function2<? super String, ? super MobTriggerMode, Unit> prepareShower, Function1<? super String, Boolean> shouldShower) {
        super(qContext, videoItemParams, prepareShower, shouldShower);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(prepareShower, "prepareShower");
        Intrinsics.checkNotNullParameter(shouldShower, "shouldShower");
    }
}
