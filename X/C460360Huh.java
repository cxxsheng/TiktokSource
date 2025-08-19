package X;

import android.app.Application;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Huh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460360Huh {
    public static boolean LIZ() {
        if (ComplianceServiceProvider.businessService().isGuestMode() || !AccountProxyService.userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        if (C460350Hug.LIZ(application) || PadCommonServiceImpl.LIZJ().isPad()) {
            return false;
        }
        return true;
    }
}
