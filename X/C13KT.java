package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13KT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13KT {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, String> LIZ = new LinkedHashMap();
    public long LIZIZ;

    public final void LIZ(Boolean bool, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_tech_type", type);
        if (bool != null) {
            linkedHashMap.put("has_bind", String.valueOf(bool.booleanValue()));
        }
        LIZIZ("card_bind", linkedHashMap);
    }

    public final void LIZIZ(String state, Map<String, String> logParams) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(this.LIZ);
        eventMapBuilderNewBuilder.appendParam(logParams);
        eventMapBuilderNewBuilder.appendParam("current_state", state);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_comment_card_monitor", mapBuilder);
    }
}
