package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("offline_mode_inc_v2")
/* renamed from: X.01eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428901eu {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "offline_mode_inc_v2", 31744, 0) == 1 && !StringsKt__StringsJVMKt.equals(AccountProxyService.userService().getCurUserId(), "", true) && !AccountProxyService.userService().getCurUserId().equals("0")) {
            return true;
        }
        return false;
    }
}
