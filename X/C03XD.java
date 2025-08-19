package X;

import Y.AObjectS141S0100000_1;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* renamed from: X.03XD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XD extends C818150VwQ {
    public final FeedRootModuleConfig a;

    public C03XD(FeedRootModuleConfig feedRootModuleConfig) {
        this.a = feedRootModuleConfig;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObjectS141S0100000_1(this, 78));
        }
    }
}
