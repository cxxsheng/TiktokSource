package X;

import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailAnimConfig4Drag2Exit;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailCoverScaleUpConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDetailAnimOpt;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGH {
    public static final void LIZIZ(DetailFeedRouter detailFeedRouter, Aweme aweme, Function0 getCoverView) {
        View view;
        Intrinsics.checkNotNullParameter(detailFeedRouter, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(getCoverView, "getCoverView");
        C19452410wp.LIZ.getClass();
        if (!C19452410wp.LIZIZ() || (view = (View) getCoverView.invoke()) == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        detailFeedRouter.animConfig(new DetailAnimConfig4Drag2Exit(aid, view, Boolean.TRUE, false, true, DragSwipeType.ZOOM, 8));
    }

    public static final void LIZ(DetailFeedRouter detailFeedRouter, Aweme aweme, View view, Function0 getCoverView) {
        Intrinsics.checkNotNullParameter(detailFeedRouter, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(getCoverView, "getCoverView");
        if (C21629519e6.LJJIJL(aweme)) {
            return;
        }
        if (((Boolean) ProfileDetailAnimOpt.LIZ.getValue()).booleanValue()) {
            detailFeedRouter.animConfig(new DetailCoverScaleUpConfig((View) getCoverView.invoke(), aweme));
        } else {
            if (view == null) {
                return;
            }
            detailFeedRouter.withBundleAnimation(ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
        }
    }
}
