package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("route_monitor_default_settings")
/* renamed from: X.01QY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QY {

    @Group(isDefault = true, value = "默认配置")
    public static final C1254690ie8 LIZ = C1254690ie8.LJ;

    @JvmStatic
    public static final C1254690ie8 LIZ() {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C1254690ie8 c1254690ie8 = LIZ;
        C1254690ie8 c1254690ie82 = (C1254690ie8) c385001UvLJ.LJII("route_monitor_default_settings", "com/ss/android/ugc/aweme/routemonitorapi/RouteMonitorDefaultSettings", C1254690ie8.class, c1254690ie8, "ExpGroup1");
        if (c1254690ie82 != null) {
            return c1254690ie82;
        }
        return c1254690ie8;
    }
}
