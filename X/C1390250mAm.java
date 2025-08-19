package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390250mAm extends C1384410m1M {
    public IFeedViewHolder a;
    public Fragment b;

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final Aweme LJIIJ(Aweme aweme) {
        if (!C21629519e6.LJJIII(aweme) || C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme) || aweme == null) {
            return null;
        }
        return aweme.sharePostOriginItem;
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIILIIL(Aweme aweme) {
        QViewModelOwner qViewModelOwner;
        if (ABManager.getInstance().getBooleanValue(true, "forward_post_play_same_aweme_fix", 31744, true)) {
            ViewModelStoreOwner viewModelStoreOwner = this.b;
            String strHashOfVideoView = null;
            if ((viewModelStoreOwner instanceof QViewModelOwner) && (qViewModelOwner = (QViewModelOwner) viewModelStoreOwner) != null) {
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(viewModelStoreOwner, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
                IFeedViewHolder iFeedViewHolder = this.a;
                if (iFeedViewHolder != null) {
                    strHashOfVideoView = iFeedViewHolder.hashOfVideoView();
                }
                feedItemFragmentVM.V6 = strHashOfVideoView;
            }
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILL(itemFragment, videoItemParams, ability, holder);
        if (ABManager.getInstance().getBooleanValue(true, "forward_post_play_same_aweme_fix", 31744, true)) {
            this.b = itemFragment;
            this.a = holder;
        }
    }
}
