package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020S {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static void LIZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Long lRemove = LIZ.remove(uniqueKey);
        if (lRemove != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            if (jCurrentTimeMillis <= 0) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fans_notice_first_frame_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notification.interactive.ui.RecordFansNoticeDurationHelper", "com.ss.android.ugc.aweme.notification.interactive.ui.RecordFansNoticeDurationHelper", "endRecord", "(Ljava/lang/String;)V", "0");
        }
    }
}
