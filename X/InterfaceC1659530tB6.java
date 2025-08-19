package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;

/* renamed from: X.0tB6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1659530tB6 {
    C1972207hF feedCoverViewProxy();

    IFeedDataContext feedDataContext();

    InterfaceC1690590tzC feedMobContext();

    InterfaceC2351001Gtj feedOverScroller();

    FeedPlayerContext feedPlayerContext();

    C1971407h7 feedPlayerViewProxy();

    InterfaceC1658440t9L feedStoryContext();

    FeedViewPagerContext feedViewPagerContext();

    Activity getActivityP();

    Context getContextP();

    InterfaceC2195308c8 getCurrentFeedUGViewP();

    IFeedViewHolder getCurrentViewHolderP();

    C1093670eSQ getDialogControllerP();

    int getFeedFromPageP();

    FeedParam getFeedParamP();

    Fragment getFragmentP();

    int getPageTypeP();

    FeedParam getParamP();

    AbstractC21647719h2 getScrollSwitchStateManagerP(FragmentActivity fragmentActivity);

    InterfaceC1067450dm8 getTrackNode();

    IFeedViewHolder getViewHolderByAwemeId(String str);

    boolean handleCleanModeForImageP();
}
