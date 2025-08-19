package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDefaultServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815040VrP {
    public static int LIZ(QModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C21621719cq.LJIJ(model)) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) model;
        if (C1350020l7t.LIZ(videoItemParams.getAweme(), videoItemParams) && !MuteModeService.LIZIZ.LIZLLL()) {
            return 8;
        }
        if (IPadCommonServiceDelegate.INSTANCE.LJII() && Intrinsics.areEqual("homepage_pad_kids", videoItemParams.LJJ().getEventType()) && !MuteModeService.LIZIZ.LIZLLL()) {
            return 8;
        }
        IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        if (iShareFissionFeedServiceLIZ != null) {
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(null, eventType)) {
                return 8;
            }
        }
        return 0;
    }

    @JvmStatic
    public static int LIZIZ(QModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        VideoItemParams videoItemParams = (VideoItemParams) model;
        if ((!AggregatedPlayerRefactorExperiment.LJ(videoItemParams) && videoItemParams.LJJJLIIL()) || videoItemParams.LJJJLZIJ()) {
            return 8;
        }
        if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getAwemeType() == 112) {
            return 8;
        }
        if (GrowthShoppingDowngradeImpl.LJIL() != null) {
            GrowthShoppingDowngradeImpl.LJIL().LIZ();
        }
        if (C21621719cq.LJIIZILJ(videoItemParams)) {
            return 8;
        }
        return 0;
    }

    @JvmStatic
    public static View LIZJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d08fa);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.MUSIC;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        return viewLIZ;
    }
}
