package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307140k0j {
    public static void LIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refresh_method", method);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("teen_explore_refresh", mapBuilder);
    }
}
