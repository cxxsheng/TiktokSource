package X;

import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.har.LiveHarService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.ai.LiveHARConfig;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911630Zio implements InterfaceC911620Zin, InterfaceC595702Dw {
    public static final C911630Zio a = new C911630Zio();
    public static final LiveHARConfig b = C917970Zt2.LJI.getValue();

    @Override // X.InterfaceC911620Zin
    public void onEvent(String eventName) {
        IAiService iAiService;
        LiveHarService harService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ArrayList<String> arrayListLIZIZ = b.LIZIZ();
        if (arrayListLIZIZ != null && arrayListLIZIZ.contains(eventName) && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null && (harService = iAiService.getHarService()) != null) {
            harService.triggerSmartHarPredict();
        }
    }

    @Override // X.InterfaceC595702Dw
    public void onEvent(String eventName, Map<String, String> params) {
        IAiService iAiService;
        LiveHarService harService;
        LiveHarService harService2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "livesdk_live_leave")) {
            IAiService iAiService2 = (IAiService) ServiceManager.getService(IAiService.class);
            if (iAiService2 != null && (harService2 = iAiService2.getHarService()) != null) {
                harService2.timerTriggerSmartHarPredict(false);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "livesdk_enter_room_duration") || (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) == null || (harService = iAiService.getHarService()) == null) {
            return;
        }
        harService.timerTriggerSmartHarPredict(true);
    }
}
