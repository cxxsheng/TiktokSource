package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedPresenterSkipBindOpt;
import kotlin.Lazy;

/* renamed from: X.03lY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C979703lY {
    public static final boolean LIZ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Lazy lazy = FeedPresenterSkipBindOpt.LIZ;
        if (!((Boolean) FeedPresenterSkipBindOpt.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return false;
        }
        return true;
    }
}
