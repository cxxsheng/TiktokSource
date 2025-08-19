package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656780t6f implements IPlayerContext {
    public final /* synthetic */ CommonPhotosInitPresenter a;

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LiveData<MusicProgressParams> getProgressLiveData() {
        return this.a.R;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isInFastSpeedMode() {
        return this.a.q.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LifecycleOwner getLifeCycleOwner() {
        if (ViewLeakFixV3.LIZ()) {
            return this.a.videoItemParams.feedItemFragment;
        }
        Fragment fragment = this.a.c;
        if (fragment != null && fragment.isAdded() && fragment.getView() != null) {
            return fragment.getViewLifecycleOwner();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isPlaying() {
        String first;
        C1657080t79 c1657080t79;
        Pair<String, Boolean> pair;
        Pair<String, Boolean> pair2;
        if (!this.a.videoItemParams.mFeedContext.feedPlayerContext().LJIJJLI(this.a.j)) {
            C1657080t79 c1657080t792 = this.a.x;
            String aid = null;
            if (c1657080t792 != null && (pair2 = c1657080t792.l) != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            Aweme aweme = this.a.j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!Intrinsics.areEqual(first, aid) || (c1657080t79 = this.a.x) == null || (pair = c1657080t79.l) == null || !pair.getSecond().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public C1656780t6f(CommonPhotosInitPresenter commonPhotosInitPresenter) {
        this.a = commonPhotosInitPresenter;
    }
}
