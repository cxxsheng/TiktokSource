package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791430UuQ {
    public static int LIZIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel == null && MuteModeService.LIZIZ.LIZIZ()) {
            return 0;
        }
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (C1678840tgF.LIZ(videoItemParams)) {
            return 0;
        }
        return 8;
    }

    public static View LIZ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d21bb);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.LISTEN_AWEME;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        return viewLIZ;
    }
}
