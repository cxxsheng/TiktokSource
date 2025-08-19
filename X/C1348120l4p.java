package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.longvideoplus.abtest.AwemeControlExperiment;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348120l4p {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity, DiggAction action, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(activity);
            return false;
        }
        if (aweme.isPaidLiveVideo()) {
            DmtToast.makeNegativeToast(activity.getApplicationContext(), R.string.__res_0x7f11509d).show();
            return false;
        }
        if (AwemeControlExperiment.LIZ() && aweme.getAwemeControl().disableDigg) {
            DmtToast.makeNegativeToast(activity.getApplicationContext(), R.string.__res_0x7f11509d).show();
            return false;
        }
        boolean zIsCanPlay = aweme.isCanPlay();
        int i = R.string.__res_0x7f11b77c;
        if (!zIsCanPlay && action == DiggAction.DIGG) {
            if (aweme.isImage()) {
                i = R.string.__res_0x7f114dd9;
            }
            DmtToast.makeNegativeToast(activity.getApplicationContext(), i).show();
            return false;
        }
        if (aweme.isDelete() && action == DiggAction.DIGG) {
            DmtToast.makeNegativeToast(activity.getApplicationContext(), R.string.__res_0x7f11b77c).show();
            return false;
        }
        VideoControl videoControl = aweme.getVideoControl();
        if (videoControl != null && videoControl.timerStatus == 0) {
            DmtToast.makeNeutralToast(activity.getApplicationContext(), R.string.__res_0x7f11b734).show();
            return false;
        }
        if (action == DiggAction.DIGG && PrivacyPermissionService.LIZIZ.LJIIJJI(aweme)) {
            C1975607hn.LIZ.getClass();
            if (C1975607hn.LIZIZ(aweme)) {
                String strLIZ = C1347510l3q.LIZ(aweme);
                if (strLIZ != null) {
                    DmtToast.makeNeutralToast(activity.getApplicationContext(), strLIZ).show();
                    return false;
                }
                DmtToast.makeNeutralToast(activity.getApplicationContext(), R.string.__res_0x7f11b8d6).show();
                return false;
            }
        }
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (NetworkUtils.isNetworkAvailable(applicationContext)) {
            return true;
        }
        DmtToast.makeNegativeToast(activity.getApplicationContext(), R.string.network_unavailable).show();
        return false;
    }
}
