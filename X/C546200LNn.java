package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.detail.DetailFeedPagerAdapter;
import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C546200LNn extends DetailFeedPagerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546200LNn(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        if (VideoDetailLaunchOptAB.LIZIZ().LJ() && VideoDetailLaunchOptAB.LIZJ(baseFeedPageParams.LIZIZ())) {
            this.C = true;
            this.D = VideoDetailLaunchOptAB.LIZ();
        }
    }
}
