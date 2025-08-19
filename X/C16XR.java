package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16XR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XR {
    public static final /* synthetic */ int LJ = 0;
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;

    public final void LIZ(int i, String str, String str2, Map map) {
        long jElapsedRealtime;
        long j;
        if (Intrinsics.areEqual(str, "poi_creation_permission_request")) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = this.LIZJ;
        } else if (Intrinsics.areEqual(str, "poi_ugc_recommend_request_result")) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = this.LIZIZ;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
            j = this.LIZIZ;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime - j);
        eventMapBuilderNewBuilder.appendParam("result", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
