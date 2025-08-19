package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("preview_lucky_bag_config")
/* renamed from: X.0a3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924430a3S {

    @Group(isDefault = true, value = "本地配置")
    public static final C924410a3Q LIZ = new C924410a3Q();

    @JvmStatic
    public static final C924410a3Q LIZ() {
        C924410a3Q c924410a3Q = (C924410a3Q) SettingsManager.getInstance().getValueSafely("preview_lucky_bag_config", C924410a3Q.class, LIZ);
        if (c924410a3Q == null) {
            return new C924410a3Q();
        }
        return c924410a3Q;
    }
}
