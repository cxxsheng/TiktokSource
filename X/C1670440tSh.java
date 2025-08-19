package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.DateUtils;

/* renamed from: X.0tSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670440tSh {
    public static void LIZIZ() {
        C2201991Azy.LIZIZ().LJII(String.format("last_request_common_toast_time_%s", AccountProxyService.userService().getCurUser().getUid()), System.currentTimeMillis());
    }

    public static boolean LIZ(String str) {
        return DateUtils.LJFF(C2201991Azy.LIZIZ().LIZIZ(String.format(str, AccountProxyService.userService().getCurUser().getUid()), 0L));
    }

    public static void LIZJ(String str) {
        C2201991Azy.LIZIZ().LJII(String.format(str, AccountProxyService.userService().getCurUser().getUid()), System.currentTimeMillis());
    }
}
