package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910530Zh2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        Integer numLIZ;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_CHOOSE_BETTER_CDN_DOT_SHOW;
        Integer numLIZ2 = pluginProperty.LIZ();
        if ((numLIZ2 != null && numLIZ2.intValue() == 0) || ((numLIZ = pluginProperty.LIZ()) != null && numLIZ.intValue() == 1)) {
            return true;
        }
        return false;
    }

    public static Map LIZIZ() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Pair[] pairArr = new Pair[2];
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        pairArr[0] = TuplesKt.to("anchor_id", currentUserIdStr);
        String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        pairArr[1] = TuplesKt.to("device_id", serverDeviceId);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @JvmStatic
    public static final boolean LIZJ(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.SCREEN_RECORD && liveMode != LiveMode.MEDIA) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        Map<String, String> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("click_type", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLog("live_take_nettest_result_click", mapLIZIZ, new Object[0]);
    }
}
