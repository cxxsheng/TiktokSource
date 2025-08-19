package X;

import Y.AObserverS259S0100000_29;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365560lWx extends MomentSyncPresenter {
    public final Map<String, Long> n;

    public C1365560lWx() {
        super(0);
        this.n = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 47));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 48));
        }
    }
}
