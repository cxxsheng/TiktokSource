package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831950Wda {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String status, String message, Map map) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("trigger_source", String.valueOf(i)), TuplesKt.to("status", status), TuplesKt.to("message", message));
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("aweme_async_get_ad_trace", mapHashMapOf);
        }
    }
}
