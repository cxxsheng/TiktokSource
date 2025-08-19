package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1IIO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IIO {
    @JvmStatic
    public static final void LIZ() {
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("report_new_user_first_launch_opt_1", -1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_1_4", ClientExpManager.new_user_first_launch_opt_1_4());
                        return;
                    }
                    return;
                }
                ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_1_3", ClientExpManager.new_user_first_launch_opt_1_3());
                return;
            }
            ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_1_2", ClientExpManager.new_user_first_launch_opt_1_2());
            return;
        }
        ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_1_1", ClientExpManager.new_user_first_launch_opt_1_1());
    }
}
