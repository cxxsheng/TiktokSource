package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462430o3C {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.isTalkRoomLoaded() && i == 4) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Map map) {
        String currentFunctionType;
        String currentFunctionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
        if (currentFunctionType2 != null && currentFunctionType2.length() != 0) {
            currentFunctionType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
        } else {
            currentFunctionType = "live";
        }
        map.put("function_type", currentFunctionType);
    }

    public static void LIZLLL(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", tabName)), Room.class);
    }

    public static void LJ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_function_panel_tab_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", tabName)), Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x03f8 A[PHI: r4
      0x03f8: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:151:0x03f6, B:149:0x03f3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r25, java.lang.String r26, com.bytedance.android.live.broadcastgame.api.model.InteractID r27, java.lang.String r28, long r29, boolean r31, com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell r32) {
        /*
            Method dump skipped, instructions count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1462430o3C.LIZJ(java.lang.String, java.lang.String, com.bytedance.android.live.broadcastgame.api.model.InteractID, java.lang.String, long, boolean, com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell):void");
    }
}
