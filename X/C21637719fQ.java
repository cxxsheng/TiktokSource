package X;

import android.R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21637719fQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, VideoItemParams videoItemParams, String schema, AnchorDetailPageInfo detailPageInfo, C21638119fU dismissListener, C20224913y8 c20224913y8) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(detailPageInfo, "detailPageInfo");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        if (fragmentActivity == null || videoItemParams == null) {
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        boolean zLJIIJ = iPadMultiScreenDelegate.LJIIJ(fragmentActivity);
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        String eventType = videoItemParams.getEventType();
        InterfaceC1659530tB6 mFeedContext = videoItemParams.mFeedContext;
        Intrinsics.checkNotNullExpressionValue(mFeedContext, "mFeedContext");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
        C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        Fragment fragment = videoItemParams.fragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(new C21638019fT(fragmentActivity, aweme, eventType, mFeedContext, feedParamLJJ, feedItemFragment, fragment, schema, detailPageInfo, zLJIIJ, dismissListener, c20224913y8), 284);
        if (zLJIIJ) {
            iPadMultiScreenDelegate.LJJIJ(fragmentActivity, "feed_anchor_detail_page", 0, aLambdaS875S0100000_44);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.content, (Fragment) aLambdaS875S0100000_44.invoke(), "feed_anchor_detail_page_view_tag");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
