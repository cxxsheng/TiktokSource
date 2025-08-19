package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1971407h7 {
    public final InterfaceC19895112m2 LIZ;

    public C1971407h7(InterfaceC19895112m2 panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
    }

    public final View LIZ(Aweme aweme) {
        IFeedViewHolder viewHolderByAwemeId;
        IFeedPlayerView feedPlayerView;
        if (aweme == null || (viewHolderByAwemeId = this.LIZ.getViewHolderByAwemeId(aweme.getAid())) == null || (feedPlayerView = viewHolderByAwemeId.getFeedPlayerView()) == null) {
            return null;
        }
        return feedPlayerView.getVideoView();
    }
}
