package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;

/* renamed from: X.0ca8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021570ca8 {
    public static Keva LIZIZ() {
        return MsgReachCacheUtil.LIZJ.getValue();
    }

    public static MsgReachCacheUtil LIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0) {
            return new MsgReachCacheUtil(curUserId);
        }
        return new MsgReachCacheUtil("#unlogin#");
    }
}
