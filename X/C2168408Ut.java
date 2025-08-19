package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2168408Ut {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("status", str);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(event, mapBuilder);
    }
}
