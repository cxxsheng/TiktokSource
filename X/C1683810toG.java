package X;

import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683810toG extends C1348700l5l {
    public FeedItemFragmentVM u;

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.u = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 103));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(model, this, 25));
    }
}
