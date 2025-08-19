package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;

/* renamed from: X.1Co4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245571Co4 {
    public static CheckResult LIZ() {
        CheckResult checkResultLIZIZ = C2245821CoT.LIZIZ(ImPushInLiveExperiment.LIZ());
        if (!checkResultLIZIZ.getPass()) {
            IMLog.i("!checkShowNotification");
            return checkResultLIZIZ;
        }
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return new CheckResult(false, "not_login");
        }
        return new CheckResult(true, "");
    }
}
