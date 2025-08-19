package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("trace_method_config2")
/* renamed from: X.0jBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275370jBU {
    public static final C1275370jBU LIZ = new C1275370jBU();

    public static boolean LIZ() {
        C1275400jBX c1275400jBX = (C1275400jBX) SettingsManager.getInstance().getValueSafely("trace_method_config2", C1275400jBX.class, null);
        if (c1275400jBX != null) {
            return c1275400jBX.LIZ();
        }
        return false;
    }

    public static int LIZIZ() {
        C1275400jBX c1275400jBX = (C1275400jBX) SettingsManager.getInstance().getValueSafely("trace_method_config2", C1275400jBX.class, null);
        if (c1275400jBX != null) {
            return c1275400jBX.LIZIZ();
        }
        return 10;
    }
}
