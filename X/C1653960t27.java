package X;

import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653960t27 extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public boolean f3547m;

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Pair<Integer, Integer>> qLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1653950t26 c1653950t26 = C1653940t25.LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LJI()) {
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.Q5) != null) {
                mutableLiveData.observe(fragment, new AObserverS263S0100000_33(this, 57));
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.e;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.N5) != null) {
                qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 40));
            }
        }
    }
}
