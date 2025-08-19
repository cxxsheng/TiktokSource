package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;

@SettingsKey("douyin_mutual_all_t1")
/* renamed from: X.0bHC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971390bHC {
    public static final int LIZ;

    static {
        int friendCount;
        try {
            friendCount = AccountProxyService.userService().getCurUser().getFriendCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.DouYinMutualAllT1Setting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            friendCount = -1;
        }
        LIZ = friendCount;
    }
}
