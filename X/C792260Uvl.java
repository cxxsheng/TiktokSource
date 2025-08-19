package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0Uvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792260Uvl {
    public static C792250Uvk LIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0) {
            return new C792250Uvk(curUserId);
        }
        return new C792250Uvk("#unlogin#");
    }
}
