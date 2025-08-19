package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898970zPI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String resId, float f, String resUrl) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("res_id", resId), TuplesKt.to("res_url", resUrl), TuplesKt.to("progress", Float.valueOf(f)));
        Event event = new Event("hamlet.onLoadResProgressUpdate", System.currentTimeMillis(), null);
        event.setMapParams(mapMapOf);
        EventCenter.enqueueEvent(event);
    }
}
