package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("preview_activities_gift_wall_config")
/* renamed from: X.0a3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924440a3T {

    @Group(isDefault = true, value = "本地配置")
    public static final C924380a3N LIZ = new C924380a3N();

    @JvmStatic
    public static final C924380a3N LIZ() {
        C924380a3N c924380a3N = (C924380a3N) SettingsManager.getInstance().getValueSafely("preview_activities_gift_wall_config", C924380a3N.class, LIZ);
        if (c924380a3N == null) {
            return new C924380a3N();
        }
        return c924380a3N;
    }
}
