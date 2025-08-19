package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.JvmStatic;

@ABKey("f2f_group_type")
/* renamed from: X.01Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358901Ku {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "f2f_group_type", 31744, 2) > 0 && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        return false;
    }
}
