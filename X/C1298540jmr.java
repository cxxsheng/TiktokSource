package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;

/* renamed from: X.0jmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298540jmr {
    public int LIZ;

    public final void LIZIZ(Activity activity) {
        if (activity.getResources().getConfiguration() != null) {
            this.LIZ = activity.getResources().getConfiguration().screenWidthDp;
        } else {
            this.LIZ = 0;
        }
    }

    public final void LIZ(Activity activity, Configuration configuration) {
        boolean zIsInMultiWindowMode;
        if (Build.VERSION.SDK_INT >= 24) {
            zIsInMultiWindowMode = activity.isInMultiWindowMode();
        } else {
            zIsInMultiWindowMode = false;
        }
        C860380XiL.LIZLLL(configuration.screenWidthDp, configuration.screenHeightDp, zIsInMultiWindowMode);
        if (this.LIZ != configuration.screenWidthDp) {
            C20279914Gs.LJII(activity);
            this.LIZ = configuration.screenWidthDp;
            FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
            feedScreenAdaptVn.LIZ.clear();
            feedScreenAdaptVn.LIZIZ.clear();
        }
    }
}
