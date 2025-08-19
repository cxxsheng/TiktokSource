package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("cj_sdk_config")
/* renamed from: X.0pd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523100pd3 {

    @Group(isDefault = true, value = "本地配置")
    public static final C1523110pd4 LIZ = new C1523110pd4();

    @JvmStatic
    public static final C1523110pd4 LIZ() {
        C1523110pd4 c1523110pd4 = (C1523110pd4) SettingsManager.getInstance().getValueSafely("cj_sdk_config", C1523110pd4.class, LIZ);
        if (c1523110pd4 == null) {
            return new C1523110pd4();
        }
        return c1523110pd4;
    }
}
