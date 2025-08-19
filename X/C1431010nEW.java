package X;

import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431010nEW {
    public static final /* synthetic */ int LIZ = 0;

    public static C1408250mdo LIZ(PluginContext pluginContext, String actionType) {
        String str;
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1408250mdo c1408250mdo = new C1408250mdo(actionType);
        c1408250mdo.LIZ.put("game_name", pluginContext.getPluginInfo().LIZIZ(pluginContext.isAnchor()));
        c1408250mdo.LIZ.put(Constants.APP_ID, pluginContext.getPluginInfo().LIZIZ);
        c1408250mdo.LIZ.put("game_id", String.valueOf(pluginContext.getPluginInfo().LIZ));
        if (pluginContext.isAnchor()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1408250mdo.LIZ.put("is_from_audience", str);
        return c1408250mdo;
    }
}
