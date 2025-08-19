package X;

import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431020nEX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(PluginContext pluginContext, int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("game_id", String.valueOf(pluginContext.getPluginInfo().LIZ));
        pairArr[1] = TuplesKt.to("game_name", pluginContext.getPluginInfo().LIZIZ(pluginContext.isAnchor()));
        pairArr[2] = TuplesKt.to("game_category", ((BootInfoService) pluginContext.getService(BootInfoService.class)).LJ());
        pairArr[3] = TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        pairArr[4] = TuplesKt.to("error_code", String.valueOf(i));
        if (str == null) {
            str = "";
        }
        pairArr[5] = TuplesKt.to("error_msg", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[6] = TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[7] = TuplesKt.to("query", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_net_monitor", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }
}
