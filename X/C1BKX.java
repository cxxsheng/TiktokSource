package X;

import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BKX {
    @Deprecated(message = "已废弃，参见onEnter")
    public static void LIZIZ(Map params, String enterType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
    }

    @Deprecated(message = "已废弃，参见onLeave")
    public static void LIZJ(Map params, String exitType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
    }

    public static void LIZLLL(Map params, String refreshType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
    }

    public static Map LIZ(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return MapsKt__MapsKt.emptyMap();
    }
}
