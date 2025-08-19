package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320780kMj {
    public static DetailPagePanelParams LIZ(Fragment panelFragment, VideoItemParams vip) {
        Intrinsics.checkNotNullParameter(vip, "vip");
        Intrinsics.checkNotNullParameter(panelFragment, "panelFragment");
        DetailPagePanelParams detailPagePanelParams = new DetailPagePanelParams(panelFragment, vip);
        detailPagePanelParams.LJJLIIIJJI(vip.getAweme());
        detailPagePanelParams.LJLIIIL(vip.getEventType());
        detailPagePanelParams.LJLL(vip.getPageType());
        detailPagePanelParams.LJLLL(vip.LJJIJIIJIL());
        detailPagePanelParams.LJJZZIII(vip.LJIJI());
        detailPagePanelParams.LJJLIIIJJIZ(vip.LJI());
        detailPagePanelParams.mFeedContext = vip.mFeedContext;
        detailPagePanelParams.LJLILLLLZI(vip.LJJ());
        detailPagePanelParams.mOnInternalEventListener = vip.mOnInternalEventListener;
        detailPagePanelParams.feedItemFragment = vip.feedItemFragment;
        detailPagePanelParams.fragment = vip.fragment;
        detailPagePanelParams.mDataCenter = vip.mDataCenter;
        return detailPagePanelParams;
    }
}
