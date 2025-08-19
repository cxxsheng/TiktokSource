package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0O, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0O {
    public static long LIZ;
    public static String LIZIZ = "";

    public static void LIZ() {
        if (!Intrinsics.areEqual(LIZIZ, "") && LIZ != 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_click_build", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", LIZIZ), TuplesKt.to("total_time", String.valueOf(System.currentTimeMillis() - LIZ))), "com.ss.android.ugc.aweme.content.settings.PoiClickMobHelper", "com.ss.android.ugc.aweme.content.settings.PoiClickMobHelper", "mobPoiClick", "()V", "0");
            LIZ = 0L;
            LIZIZ = "";
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_click_build", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "error")), "com.ss.android.ugc.aweme.content.settings.PoiClickMobHelper", "com.ss.android.ugc.aweme.content.settings.PoiClickMobHelper", "mobPoiClick", "()V", "0");
    }

    public static void LIZIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        LIZIZ = method;
        LIZ = System.currentTimeMillis();
    }
}
