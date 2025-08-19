package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletCenterFeedColumnExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletTabSwitchCardTypeExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807140Vef {
    public static View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d0909);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.AI_SEARCH;
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, null);
        return view;
    }

    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        boolean z = qModel instanceof VideoItemParams;
        QModel qModel2 = null;
        if (z) {
            qModel2 = qModel;
        }
        if (qModel2 == null || !z || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null || !aweme.isSeriesAweme()) {
            return 8;
        }
        if (TextUtils.equals(videoItemParams.getEventType(), "playlet_center_page_stream")) {
            if (!PlayletCenterFeedColumnExp.LIZ()) {
                return 8;
            }
            return 0;
        }
        if (!TextUtils.equals(videoItemParams.getEventType(), "homepage_playlet_stream") || !((Boolean) PlayletTabSwitchCardTypeExp.LIZIZ.getValue()).booleanValue()) {
            return 8;
        }
        return 0;
    }
}
