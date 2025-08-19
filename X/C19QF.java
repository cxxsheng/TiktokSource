package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.ml_video_creation_api.service.IScheduledPublishBottomBarService;
import com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.TimerInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19QF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QF extends AbstractC547890LUa {
    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lc7
            @Override // X.C0LUY
            public final String getTag() {
                return "ScheduledPublishBottomOperation";
            }

            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
            public final AbstractC550300LbN LIZLLL() {
                ScheduledPublishBottomView scheduledPublishBottomViewLIZIZ;
                IScheduledPublishBottomBarService iScheduledPublishBottomBarService = (IScheduledPublishBottomBarService) ServiceManagerExt.getOrNull(IScheduledPublishBottomBarService.class);
                View view = this.LIZIZ;
                if (view != null) {
                    if (iScheduledPublishBottomBarService != null) {
                        scheduledPublishBottomViewLIZIZ = iScheduledPublishBottomBarService.LIZIZ(view, this.LIZ);
                    } else {
                        scheduledPublishBottomViewLIZIZ = null;
                    }
                    if (scheduledPublishBottomViewLIZIZ instanceof AbstractC550300LbN) {
                        return scheduledPublishBottomViewLIZIZ;
                    }
                }
                return null;
            }

            @Override // X.C0LUY
            public final int getLayoutId() {
                IScheduledPublishBottomBarService iScheduledPublishBottomBarService = (IScheduledPublishBottomBarService) ServiceManagerExt.getOrNull(IScheduledPublishBottomBarService.class);
                if (iScheduledPublishBottomBarService != null) {
                    iScheduledPublishBottomBarService.LIZ();
                    return R.layout.__res_0x7f0d1f86;
                }
                return 0;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(managerContext);
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
            }
        };
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        BottomToolBar bottomToolbarInfo;
        Long id;
        VideoControl videoControl;
        TimerInfoStruct timerInfoStruct;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean zEnableShow = ScheduledPublishShowLocationExperiment.INSTANCE.enableShow();
        if (!C19512111Fk.LIZIZ.getProfileWeakPostAbility().LIZLLL() ? !((bottomToolbarInfo = aweme.getBottomToolbarInfo()) == null || (id = bottomToolbarInfo.getId()) == null || id.longValue() != 5) : C399870FfK.LIZ(5L, aweme)) {
            if (C114G.LIZIZ.LJI(aweme, 2, param.getEventType())) {
                return false;
            }
        }
        VideoControl videoControl2 = aweme.getVideoControl();
        if (videoControl2 != null && videoControl2.timerStatus == 0 && zEnableShow && (videoControl = aweme.getVideoControl()) != null && (timerInfoStruct = videoControl.timerInfo) != null && timerInfoStruct.getPublishTime() != null && C21629519e6.LJJJJLL(aweme)) {
            return true;
        }
        return false;
    }
}
