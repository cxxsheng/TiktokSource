package X;

import android.os.Build;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.agilelogger.ALog;

@ABKey("flow_plugin_downgrade_ab")
/* renamed from: X.01Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363701Mq {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flow_plugin_downgrade_ab", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }

    public static boolean LIZ() {
        if (LIZ && Build.VERSION.SDK_INT < 28) {
            return true;
        }
        ALog.d("FlowInitTask", "needDowngrade: false");
        return false;
    }
}
