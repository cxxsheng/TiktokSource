package X;

import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448610ngu {
    public static void LIZIZ(ToolbarButton toolbarButton) {
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        C1673506aA.LJFF().LJ(toolbarButton.extended());
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("open_platform_toolbar_entrance");
    }

    public static void LIZ(PluginType type, Map params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = C1431160nEl.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LIZIZ(ToolbarButton.OPEN_PLATFORM_MINI_GAME);
                return;
            }
            return;
        }
        LIZIZ(ToolbarButton.OPEN_PLATFORM_MINI_GAME);
    }
}
