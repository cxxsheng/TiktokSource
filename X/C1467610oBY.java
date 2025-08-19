package X;

import Y.ACListenerS257S0200000_30;
import Y.ACListenerS554S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467610oBY {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1768820280) {
                if (iHashCode != -1659249440) {
                    if (iHashCode == -906336856 && str.equals("search")) {
                        return "function_panel_search";
                    }
                    return "";
                }
                if (str.equals("use_recently")) {
                    return "function_panel_recently";
                }
                return "";
            }
            if (str.equals("game_tab")) {
                return "function_panel_microgame";
            }
            return "";
        }
        return "";
    }

    public static boolean LIZIZ(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                return true;
            }
            return false;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity2 = (Activity) baseContext;
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(Context context, OpenPlatformContext openPlatformContext, Function0 onConfirm) {
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LJFF(R.string.__res_0x7f11a8c7);
        builder.LIZIZ(0, R.string.__res_0x7f11a8c5, new ACListenerS257S0200000_30(onConfirm, openPlatformContext, 18));
        builder.LIZIZ(1, R.string.__res_0x7f11a8c3, new ACListenerS554S0100000_30(openPlatformContext, 65));
        builder.LIZLLL(0, true);
        builder.LJII();
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_show", map);
        }
    }
}
