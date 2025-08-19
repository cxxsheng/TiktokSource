package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656510t6E implements IPlayerContext {
    public final /* synthetic */ CommonHorizonPresenter a;

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LiveData<MusicProgressParams> getProgressLiveData() {
        return this.a.L0;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isInFastSpeedMode() {
        return this.a.C;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LifecycleOwner getLifeCycleOwner() {
        if (ViewLeakFixV3.LIZ()) {
            C1025120cfr c1025120cfr = this.a.videoItemParams.feedItemFragment;
            if (c1025120cfr == null || !c1025120cfr.isAdded()) {
                return null;
            }
            return c1025120cfr;
        }
        Fragment fragment = this.a.c;
        if (fragment == null || !fragment.isAdded() || fragment.getView() == null) {
            return null;
        }
        return fragment.getViewLifecycleOwner();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isPlaying() {
        String first;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM;
        Pair<String, Boolean> pairF80;
        Pair<String, Boolean> pairF802;
        if (!this.a.videoItemParams.mFeedContext.feedPlayerContext().LJIJJLI(this.a.j)) {
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.a.s;
            String aid = null;
            if (iFeedSlidesPhotosVM2 != null && (pairF802 = iFeedSlidesPhotosVM2.f80()) != null) {
                first = pairF802.getFirst();
            } else {
                first = null;
            }
            Aweme aweme = this.a.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!Intrinsics.areEqual(first, aid) || (iFeedSlidesPhotosVM = this.a.s) == null || (pairF80 = iFeedSlidesPhotosVM.f80()) == null || !pairF80.getSecond().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public C1656510t6E(CommonHorizonPresenter commonHorizonPresenter) {
        this.a = commonHorizonPresenter;
    }
}
