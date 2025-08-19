package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695100u6T {
    public static final void LIZ(EventMapBuilder eventMapBuilder, SeriesStructV2 seriesStructV2) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (seriesStructV2 != null && C1694880u67.LIZIZ(seriesStructV2)) {
            eventMapBuilder.appendParam("mix_id", seriesStructV2.seriesId);
            eventMapBuilder.appendParam("mix_name", seriesStructV2.seriesName);
            eventMapBuilder.appendParam("mix_category", "playlet");
        }
    }
}
