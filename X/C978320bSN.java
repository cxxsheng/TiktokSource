package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978320bSN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyPageType pageType, long j, String action, String str, String reason) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_type", String.valueOf(pageType.getServerCode())), TuplesKt.to("action", action), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason));
        if (str != null) {
            mapMutableMapOf.put("module_type", str);
        }
        if (j > 0) {
            mapMutableMapOf.put("duration_init", String.valueOf(SystemClock.uptimeMillis() - j));
        }
        C1002310c54.LIZJ("groupon_inner_push_failed_monitor", mapMutableMapOf);
    }

    public static void LIZIZ(NearbyPageType pageType, long j, String action, String str, Map map) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_type", String.valueOf(pageType.getServerCode())), TuplesKt.to("action", action));
        if (str != null) {
            mapMutableMapOf.put("module_type", str);
        }
        if (j > 0) {
            mapMutableMapOf.put("duration_init", String.valueOf(SystemClock.uptimeMillis() - j));
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1002310c54.LIZJ("groupon_inner_push_monitor", mapMutableMapOf);
    }
}
