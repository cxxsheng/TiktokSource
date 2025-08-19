package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;

/* renamed from: X.086B, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086B {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_microphone_use_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.util.SearchMobHelper", "com.ss.android.ugc.aweme.teen.search.util.SearchMobHelper", "mobMicrophoneUseDuration", "(JLjava/util/HashMap;)V", "0");
    }
}
