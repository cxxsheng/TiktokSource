package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("preview_activities_cooment_config")
/* renamed from: X.0a3F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924300a3F {

    @Group(isDefault = true, value = "本地配置")
    public static final C924280a3D LIZ = new C924280a3D();

    @JvmStatic
    public static final C924280a3D LIZ() {
        C924280a3D c924280a3D = (C924280a3D) SettingsManager.getInstance().getValueSafely("preview_activities_cooment_config", C924280a3D.class, LIZ);
        if (c924280a3D == null) {
            return new C924280a3D();
        }
        return c924280a3D;
    }
}
