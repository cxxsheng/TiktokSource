package X;

import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;

/* renamed from: X.0cG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009150cG6 extends FullScreenFeedFragment {
    public boolean L;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/share_fission/feed/full_feed/ShareFissionFullFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShareFissionFullFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        setUserVisibleHint(false);
        handlePageStop(true);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        setUserVisibleHint(true);
        super.onResume();
        handlePageResume(true);
        cW(this.L);
    }

    public final void cW(boolean z) {
        VerticalViewPager viewPager;
        this.L = z;
        C1009220cGD c1009220cGDXV = XV();
        if (c1009220cGDXV != null && (viewPager = c1009220cGDXV.getViewPager()) != null) {
            viewPager.setDisableScroll(z);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(!z);
        }
    }
}
