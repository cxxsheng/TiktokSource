package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

@ABKey("flow_check_plugin_installed_interval")
/* renamed from: X.011I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011I {
    public static final long LIZ = ABManager.getInstance().getLongValue(true, "flow_check_plugin_installed_interval", 31744, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final /* synthetic */ int LIZIZ = 0;
}
