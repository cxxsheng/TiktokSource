package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16GB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16GB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder builder, String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam((Map<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = builder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }

    public static void LIZIZ(String eventName, C16G3 c16g3, EventMapBuilder builder) {
        Map<String, String> mapEmptyMap;
        C16G7 c16g7;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (c16g3 == null || (c16g7 = c16g3.LIZIZ) == null || (mapEmptyMap = c16g7.LJI) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        builder.appendParam(mapEmptyMap);
        Map<String, String> mapBuilder = builder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }
}
