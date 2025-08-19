package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2K {
    public static final EventMapBuilder LIZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("launch_to_snap_boost_ms", (int) ((System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000));
        return eventMapBuilder;
    }
}
