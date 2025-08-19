package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryCoexistExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryPriorityIncreaseExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817100Vuj {
    public static View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0902);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.DISLIKE;
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, null);
        return view;
    }

    public static int LIZIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        String eventType;
        VideoItemParams videoItemParams2;
        String eventType2;
        boolean z = qModel instanceof VideoItemParams;
        Aweme aweme = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (C2RecommendEntryPriorityIncreaseExp.LIZ() && C2RecommendFeedNewEntryExp.LJFF()) {
            if (videoItemParams != null) {
                eventType2 = videoItemParams.getEventType();
            } else {
                eventType2 = null;
            }
            if (Intrinsics.areEqual(eventType2, "homepage_hot")) {
                if (((Boolean) C2EntryCoexistExp.LIZ.getValue()).booleanValue()) {
                    if (FeedC2RecommendServiceImpl.LIZ().showEntrance()) {
                        return 8;
                    }
                } else if (FeedC2RecommendServiceImpl.LIZ().showEntranceExceptBottom()) {
                    return 8;
                }
            }
        }
        Lazy lazy = FeedDislikeHelperKt.LIZ;
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams2.getEventType();
            aweme = videoItemParams2.getAweme();
        } else {
            eventType = null;
        }
        if (!FeedDislikeHelperKt.LIZJ(aweme, eventType)) {
            return 8;
        }
        return 0;
    }
}
