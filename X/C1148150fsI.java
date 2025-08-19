package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148150fsI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final C1148130fsG loadResult) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0fsH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", loadResult.LIZ);
                eventMapBuilderNewBuilder.appendParam("load_type", loadResult.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("channel", loadResult.LIZJ);
                eventMapBuilderNewBuilder.appendParam("file_path", loadResult.LIZLLL);
                C1148130fsG c1148130fsG = loadResult;
                String str = c1148130fsG.LJ;
                if (str != null && str.length() != 0) {
                    eventMapBuilderNewBuilder.appendParam("error_msg", c1148130fsG.LJ);
                }
                Long l = c1148130fsG.LJFF;
                if (l != null) {
                    eventMapBuilderNewBuilder.appendParam("cdn_load_time", l);
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_gecko_resource_monitor", mapBuilder);
            }
        });
    }
}
