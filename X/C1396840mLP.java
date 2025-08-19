package X;

import Y.AObserverS259S0100000_29;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1396840mLP extends AbstractC1400490mRI {
    @Override // X.AbstractC1400490mRI
    public final void b0(Throwable th) {
    }

    @Override // X.AbstractC1400490mRI
    public void c0() {
        super.c0();
    }

    @Override // X.AbstractC1400490mRI
    public final void a0(int i) {
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.Zk1(i);
        }
    }

    @Override // X.AbstractC1400490mRI, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        MomentRoundedImageView momentRoundedImageView = this.n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setPlaceholderImage((Drawable) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> hideCover;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (hideCover = feedItemFragmentVM.getHideCover()) != null) {
            hideCover.observe(fragment, new AObserverS259S0100000_29(this, 51));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.s5) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 52));
        }
    }
}
