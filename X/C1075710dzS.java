package X;

import Y.AObserverS393S0200000_24;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075710dzS extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final String f2913m = "24StoryDialogPresenter";

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.k) != null) {
            qLiveData.observe(fragment, new AObserverS393S0200000_24(this, fragment, 1));
        }
    }
}
