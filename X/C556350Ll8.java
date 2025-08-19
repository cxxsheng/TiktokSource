package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ll8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556350Ll8 {
    public static final C556350Ll8 LIZ = new C556350Ll8();

    public static void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            eventMapBuilderNewBuilder.appendParam("profile_user_id", str2);
        }
        eventMapBuilderNewBuilder.appendParam("is_self_profile", Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), str2) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_screen_shot_share_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackBarLauncher", "com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackBarLauncher", "mobProfileScreenShotShareNotice", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
