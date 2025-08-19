package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.experiment.FeedCommentHotAreaExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791410UuO {
    public static int LIZIZ(QModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        VideoItemParams videoItemParamsLIZIZ = C791350UuI.LIZIZ(model);
        if (videoItemParamsLIZIZ == null || C21621719cq.LJIIZILJ(videoItemParamsLIZIZ) || !MomentService.INSTANCE.LJ(videoItemParamsLIZIZ.getAweme())) {
            return 8;
        }
        return 0;
    }

    public static View LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d09b1);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v2w) == null) {
            view = C462270Hxm.LIZ(C791410UuO.class.getName(), view, context, R.layout.__res_0x7f0d09b1);
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.REPLY;
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL(fragmentActivity);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, c807250VeqLIZLLL);
        Intrinsics.checkNotNull(view);
        if (FeedCommentHotAreaExperiment.LIZ()) {
            int i = FeedReplyModule.c;
            view.setPadding(i, FeedReplyModule.b, i, FeedReplyModule.d);
        }
        Intrinsics.checkNotNull(view);
        return view;
    }
}
