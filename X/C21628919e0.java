package X;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19e0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21628919e0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CommonMetricsEvent event, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof VideoPlayEvent) {
            C1IUN.LIZJ.LLLII().mobGeneralEvent("general_play", event, map);
        } else if (event instanceof VideoPlayTimeEvent) {
            C1IUN.LIZJ.LLLII().mobGeneralEvent("general_duration", event, map);
        } else {
            if (!(event instanceof VideoPlayFinishEvent)) {
                return;
            }
            C1IUN.LIZJ.LLLII().mobGeneralEvent("general_finish", event, map);
        }
    }
}
