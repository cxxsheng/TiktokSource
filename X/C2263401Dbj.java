package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263401Dbj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C2263411Dbk params) {
        String uid;
        Intrinsics.checkNotNullParameter(params, "params");
        PandaLog.LIZLLL("ProfileBugMonitorUtil", "monitorAccountSyncError, params=" + params);
        if (!Intrinsics.areEqual(params.LIZ, params.LIZIZ) && StringExtKt.isNotNullOrEmpty(params.LIZ) && StringExtKt.isNotNullOrEmpty(params.LIZIZ)) {
            User curUser = AccountProxyService.get().userService().getCurUser();
            if (curUser != null) {
                uid = curUser.getUid();
            } else {
                uid = null;
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("is_self", params.LIZLLL ? 1 : 0);
            eventMapBuilder.appendParam("error_area", MiPushMessage.KEY_CONTENT);
            eventMapBuilder.appendParam("tab_id", params.LJ);
            eventMapBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "uid");
            eventMapBuilder.appendParam("from_uid", params.LIZ);
            eventMapBuilder.appendParam("result_uid", params.LIZIZ);
            eventMapBuilder.appendParam("account_uid", uid);
            eventMapBuilder.appendParam("from", params.LIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_user_sync_error_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileBugMonitorUtil", "com.ss.android.ugc.aweme.profile.util.ProfileBugMonitorUtil", "monitorAccountSyncError", "(Lcom/ss/android/ugc/aweme/profile/util/ProfileBugMonitorUtil$ProfileBugMonitorParams;)V", "0");
        }
    }
}
