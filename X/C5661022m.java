package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5661022m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String action, final String channel, final String bundle, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                eventMapBuilderNewBuilder.appendParam("action", action);
                eventMapBuilderNewBuilder.appendParam("channel", channel);
                eventMapBuilderNewBuilder.appendParam("bundle", bundle);
                eventMapBuilderNewBuilder.appendParam("err_msg", str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("life_groupon_cache_ability_action_result_tech", mapBuilder);
            }
        });
    }
}
