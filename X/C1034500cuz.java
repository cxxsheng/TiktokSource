package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_impl.service.commentlynx.utils.GamePromoteKeva;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034500cuz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "aweme_gmcp_feed_publish_evaluation_star_window_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, String eventType) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (str == null) {
            return true;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        C471120ISt c471120ISt = C471130ISu.LIZ;
        C471120ISt c471120ISt2 = (C471120ISt) settingsManager.getValueSafely("gmcp_evalutaion_star_window_show_times", C471120ISt.class, c471120ISt);
        if (c471120ISt2 != null) {
            iLIZIZ = c471120ISt2.LIZIZ();
        } else {
            iLIZIZ = c471120ISt.LIZIZ();
        }
        Lazy lazy = GamePromoteKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZIZ = GamePromoteKeva.LIZIZ();
        Intrinsics.checkNotNull(curUserId);
        int i = kevaLIZIZ.getInt(GamePromoteKeva.LIZ(str, curUserId, Intrinsics.areEqual(eventType, "personal_homepage")), 0);
        if (!Intrinsics.areEqual(eventType, "personal_homepage")) {
            C471120ISt c471120ISt3 = (C471120ISt) SettingsManager.getInstance().getValueSafely("gmcp_evalutaion_star_window_show_times", C471120ISt.class, c471120ISt);
            if (c471120ISt3 != null) {
                iLIZIZ = c471120ISt3.LIZJ();
            } else {
                iLIZIZ = c471120ISt.LIZJ();
            }
        }
        if (i < iLIZIZ) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" times limit");
        GameCPLogger.LIZJ("FeedGamePromote", StringBuilderCache.release(sb));
        return true;
    }
}
