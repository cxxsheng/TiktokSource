package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("route_out_monitor_coloring_event_config")
/* renamed from: X.01QV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QV {

    @Group(isDefault = true, value = "默认配置")
    public static final C01QX LIZ = new C01QX(MapsKt__MapsKt.hashMapOf(TuplesKt.to("wallet_pay_by_sdk", new JsonObject())));

    @JvmStatic
    public static final C01QX LIZ() {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        C01QX c01qx = LIZ;
        C01QX c01qx2 = (C01QX) c385001UvLJ.LJII("route_out_monitor_coloring_event_config", "com/ss/android/ugc/aweme/routemonitor/coloring/RouteOutMonitorColoringEventSettings", C01QX.class, c01qx, "ExpGroup1");
        if (c01qx2 != null) {
            return c01qx2;
        }
        return c01qx;
    }
}
