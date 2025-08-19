package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryCoexistExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryPriorityIncreaseExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.flow.api.IFlowBizService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817090Vui {
    public static View LIZ(Context context) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d0904);
        if (FeedCommonAvatarEntranceExp.LIZJ() && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_1_res_0x7f0a3fcd)) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0813c7);
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.FLOW;
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, null);
        return view;
    }

    public static int LIZIZ(QModel qModel, String str) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (str == null) {
            if (videoItemParams != null) {
                str = videoItemParams.getEventType();
            } else {
                str = null;
            }
        }
        if (C2RecommendEntryPriorityIncreaseExp.LIZ() && C2RecommendFeedNewEntryExp.LJFF() && Intrinsics.areEqual(str, "homepage_hot")) {
            if (((Boolean) C2EntryCoexistExp.LIZ.getValue()).booleanValue()) {
                if (FeedC2RecommendServiceImpl.LIZ().showEntrance()) {
                    return 8;
                }
            } else if (FeedC2RecommendServiceImpl.LIZ().showEntranceExceptBottom()) {
                return 8;
            }
        }
        IFlowBizService.Companion companion = IFlowBizService.Companion;
        if (!companion.get().LJIJJLI()) {
            return 8;
        }
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            IFlowBizService iFlowBizService = companion.get();
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            String eventType = videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (!iFlowBizService.LJIILIIL(aweme, eventType)) {
                return 8;
            }
            return 0;
        }
        return 4;
    }
}
