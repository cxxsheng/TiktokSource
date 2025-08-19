package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.experiment.EnableShowSwitchAccountEntranceMinCount;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VVM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VVM {
    @JvmStatic
    public static final boolean LIZ() {
        if (AccountProxyService.userService().allUidList().size() >= EnableShowSwitchAccountEntranceMinCount.LIZ()) {
            return true;
        }
        return false;
    }
}
