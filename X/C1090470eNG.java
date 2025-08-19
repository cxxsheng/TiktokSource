package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.report.IReportService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.share.ShareDependService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090470eNG extends OptionAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1090470eNG(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b != null) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() != null) {
                Activity currentActivity = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                Aweme aweme = this.b;
                Intrinsics.checkNotNull(aweme);
                if (aweme.isAd()) {
                    Aweme aweme2 = this.b;
                    Intrinsics.checkNotNull(aweme2);
                    if (AwemeRawAdExtensions.LIZIZ(aweme2) != null) {
                        Aweme aweme3 = this.b;
                        Intrinsics.checkNotNull(aweme3);
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
                        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                        if (awemeRawAdLIZIZ.isReportEnable()) {
                            IReportService iReportServiceReportService = ComplianceServiceProvider.reportService();
                            Activity activityLIZIZ = C1280360jJX.LIZIZ(currentActivity);
                            Aweme aweme4 = this.b;
                            Intrinsics.checkNotNull(aweme4);
                            iReportServiceReportService.LJIIIZ(activityLIZIZ, C20715515v4.LIZJ(aweme4, "long_press", "ad"), this.b);
                            return;
                        }
                    }
                }
                ShareDependService.LIZ.getClass();
                ShareDependService shareDependServiceLIZ = C1081320e8V.LIZ();
                Aweme aweme5 = this.b;
                Intrinsics.checkNotNull(aweme5);
                shareDependServiceLIZ.LJJL(currentActivity, aweme5, 0, this.c, "long_press");
            }
        }
    }
}
