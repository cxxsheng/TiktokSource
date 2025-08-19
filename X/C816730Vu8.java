package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816730Vu8 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(VideoItemParams model) {
        AwemeStatus status;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C035A.LIZIZ.LIZIZ(model.getEventType()) || model.LJJJLZIJ()) {
            return 8;
        }
        if (!AggregatedPlayerRefactorExperiment.LJ(model) && model.LJJJLIIL()) {
            return 8;
        }
        Aweme aweme = model.getAweme();
        if ((aweme != null && aweme.isMeteor()) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return 8;
        }
        Aweme aweme2 = model.getAweme();
        if (aweme2 != null && (status = aweme2.getStatus()) != null && status.isProhibited()) {
            return 8;
        }
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (iGoldLikeInteractionLIZ != null && iGoldLikeInteractionLIZ.shouldHideCollectFeedButton(model.getAweme())) {
            return 8;
        }
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        if (familiarFeedService.getFamiliar24StoryService().LJIILL(model.getAweme()) || familiarFeedService.getFamiliar24StoryService().LJJIII(model.getAweme(), model.getEventType()) || C21621719cq.LJIIZILJ(model)) {
            return 8;
        }
        return 0;
    }
}
