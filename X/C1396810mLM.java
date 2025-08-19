package X;

import Y.AObserverS259S0100000_29;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396810mLM extends MomentSyncPresenter {
    public IPinchViewModel n;

    public C1396810mLM() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void U(C1025120cfr itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        this.n = FeedPinchService.INSTANCE.getPinchViewModel(itemFragment.getActivity(), this.j);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 59));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.p) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 60));
        }
    }
}
