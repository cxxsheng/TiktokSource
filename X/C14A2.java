package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14A2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14A2 {
    public static final boolean LIZ() {
        String name;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            name = currentActivity.getClass().getName();
        } else {
            name = null;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return true;
        }
        C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
        if (c2399211IpI.LJJJJZI() || c2399211IpI.LJJJJL()) {
            return true;
        }
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            if (TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity") || TextUtils.equals(activity.getClass().getName(), "com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2")) {
                return true;
            }
        }
        if ((TextUtils.equals(name, "com.ss.android.ugc.aweme.detail.ui.DetailActivity") && DetailFeedServiceImpl.LIZ().isNeedInterceptShakePushInDetail()) || MomentService.INSTANCE.LJJJJZ(currentActivity)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Activity activity) {
        if (activity == null) {
            return false;
        }
        String name = activity.getClass().getName();
        if (!TextUtils.equals(name, "com.ss.android.ugc.aweme.live.LivePlayActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.live.LivePlayActivityV2") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity") && !TextUtils.equals(name, "com.ss.android.ugc.aweme.live.LiveSubBroadcastActivity") && !RelationService.INSTANCE.feedService().LIZJ() && !TextUtils.equals(name, "com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity") && (!TextUtils.equals(name, "com.ss.android.ugc.aweme.live.LiveShortVideoActivity") || C928740aAP.LIZIZ(-1L))) {
            return false;
        }
        return true;
    }
}
