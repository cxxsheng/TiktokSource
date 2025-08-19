package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5663022o {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final String str, final String str2, final boolean z) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                eventMapBuilderNewBuilder.appendParam("guide_type", i);
                String str3 = str;
                String str4 = str2;
                if (str3 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str3);
                }
                if (str4 != null) {
                    eventMapBuilderNewBuilder.appendParam("component_id", str4);
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("groupon_tab_top_guide_monitor", mapBuilder);
            }
        });
    }
}
