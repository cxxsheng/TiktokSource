package X;

import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476540oPx {
    public final PluginContext LIZ;
    public volatile int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public volatile boolean LJ;

    public C1476540oPx(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.LIZ = pluginContext;
        this.LIZJ = 2;
        this.LIZLLL = C1476530oPw.LIZ.getValue().LIZIZ();
    }

    public final void LIZ(String str, int i, boolean z, boolean z2, String str2, long j) {
        int i2;
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.getService(OpenPlatformMonitorService.class);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        openPlatformMonitorService.LIZJ(i2, j, z2, i, str, str2);
    }
}
