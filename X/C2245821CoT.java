package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushTimeOptSetting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.utils.ProcessUtil;

/* renamed from: X.1CoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245821CoT {
    public static final /* synthetic */ int LIZ = 0;

    public static CheckResult LIZ() {
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog.i("FriendActiveInnerPushChecker", StringBuilderCache.release(sb));
            return new CheckResult(false, "main_process");
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() != null && !NotificationManager.LIZ().LJI()) {
            return new CheckResult(false, "friend_online_btn");
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return new CheckResult(false, "im_reduction");
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return new CheckResult(false, "teen_mode");
        }
        return new CheckResult(true, "");
    }

    public static CheckResult LIZIZ(boolean z) {
        if (C2245831CoU.LIZLLL()) {
            return new CheckResult(false, "shake_a_shake");
        }
        if (PlatformAbility.LIZIZ.getSplashAd().LIZIZ() && !((Boolean) ImPushTimeOptSetting.LIZ.getValue()).booleanValue()) {
            return new CheckResult(false, "splash_ad");
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJII()) {
            return new CheckResult(false, "change_picture");
        }
        if (C2246801Cq3.LJIILLIIL()) {
            return new CheckResult(false, "red_pack");
        }
        if (C1865790yXm.LJIIL()) {
            return new CheckResult(false, "publish_page");
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && C2246801Cq3.LJIJ(activityLJ, z)) {
            return new CheckResult(false, "live_playing");
        }
        return new CheckResult(true, "");
    }
}
