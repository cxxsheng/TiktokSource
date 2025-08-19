package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("smart_protect_net_interceptor_config")
/* renamed from: X.0jBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275360jBT {
    public static final C1275360jBT LIZ = new C1275360jBT();

    public static boolean LIZ() {
        C1275390jBW c1275390jBW = (C1275390jBW) SettingsManager.getInstance().getValueSafely("smart_protect_net_interceptor_config", C1275390jBW.class, null);
        if (c1275390jBW != null) {
            return c1275390jBW.LIZ();
        }
        return true;
    }

    public static int LIZIZ() {
        C1275390jBW c1275390jBW = (C1275390jBW) SettingsManager.getInstance().getValueSafely("smart_protect_net_interceptor_config", C1275390jBW.class, null);
        if (c1275390jBW != null) {
            return c1275390jBW.LIZIZ();
        }
        return 1;
    }
}
