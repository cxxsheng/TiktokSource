package X;

import android.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultPerformanceOptFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C985403mT {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LIZIZ(eventType, false);
    }

    @JvmStatic
    public static final int LIZIZ(String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        IPerformanceOptFlavorService iPerformanceOptFlavorServiceLJII = DefaultPerformanceOptFlavorService.LJII();
        if (iPerformanceOptFlavorServiceLJII != null) {
            iPerformanceOptFlavorServiceLJII.LJFF(eventType);
        }
        switch (eventType.hashCode()) {
            case -1842036323:
                if (!eventType.equals("homepage_fresh") || z) {
                    return 269549585;
                }
                return 1118481;
            case -1825315135:
                if (!eventType.equals("friend_moment")) {
                    return 269549585;
                }
                return 1118481;
            case -1289597002:
                if (!eventType.equals("homepage_familiar")) {
                    return 269549585;
                }
                return 1118481;
            case -1271119582:
                if (!eventType.equals("homepage_follow")) {
                    return 269549585;
                }
                return 1118481;
            case -562830579:
                if (!eventType.equals("personal_homepage")) {
                    return 269549585;
                }
                return 1114129;
            case -28006855:
                if (!eventType.equals("friend_inspire")) {
                    return 269549585;
                }
                return R.bool.auto_data_switch_allow_roaming;
            case 625896011:
                if (!eventType.equals("homepage_hangout")) {
                    return 269549585;
                }
                return R.bool.auto_data_switch_allow_roaming;
            case 795385470:
                if (!eventType.equals("comment_list")) {
                    return 269549585;
                }
                return 1114129;
            case 1388007839:
                if (!eventType.equals("friend_list")) {
                    return 269549585;
                }
                return 1114129;
            default:
                return 269549585;
        }
    }
}
