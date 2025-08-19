package X;

import Y.AObserverS259S0100000_29;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396850mLQ extends AbstractC1400490mRI implements ByteXGenericLifecycleObserver {
    @Override // X.AbstractC1400490mRI
    public final void b0(Throwable th) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1400490mRI
    public final void a0(int i) {
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.Zk1(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.j) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 49));
        }
    }
}
