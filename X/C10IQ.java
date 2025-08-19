package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import kotlin.jvm.JvmStatic;

/* renamed from: X.10IQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IQ {
    @JvmStatic
    public static final boolean LIZ(User user) {
        if (user == null) {
            return false;
        }
        if (!C192374107t.LIZLLL(user) && ((!SettingsManager.getInstance().getBooleanValue("blocked_by_biz_account_opt", true) || !user.isBusinessAccount()) && (!ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "Employee") || !SettingsManager.getInstance().getBooleanValue("is_enable_employee_chat_button", false)))) {
            return false;
        }
        return true;
    }
}
