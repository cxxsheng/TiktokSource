package X;

import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656670t6U extends C818380Vwn {
    public final ICommonHorizonView V() {
        C1657820t8L c1657820t8LBh0;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null) {
            return (ICommonHorizonView) c1657820t8LBh0.getValue();
        }
        return null;
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        ICommonHorizonView iCommonHorizonViewV = V();
        if (iCommonHorizonViewV != null && Intrinsics.areEqual(iCommonHorizonViewV, C1656590t6M.LIZ)) {
            C1656590t6M.LIZ = null;
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Set<String> set = C1666140tLl.LIZ;
        if (C1666140tLl.LIZJ(this.j)) {
            C1656590t6M.LIZ = V();
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b6) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 44));
        }
    }
}
