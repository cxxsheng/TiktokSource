package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551840Ldr {
    public static void LIZ(final List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bQF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (C977010bQG c977010bQG : data) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(c977010bQG.LIZ)));
                    eventMapBuilderNewBuilder.appendParam("msg_type", c977010bQG.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("is_cold_start", C547560LSt.LIZ(Boolean.valueOf(c977010bQG.LIZLLL)));
                    eventMapBuilderNewBuilder.appendParam("upload_times", c977010bQG.LJ);
                    String str = c977010bQG.LIZJ;
                    if (str != null && str.length() != 0) {
                        eventMapBuilderNewBuilder.appendParam("error_msg", c977010bQG.LIZJ);
                    }
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("nearby_msg_reach_impression_monitor", mapBuilder);
                }
            }
        });
    }
}
