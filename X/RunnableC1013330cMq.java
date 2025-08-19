package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1013330cMq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Aweme a;

    public RunnableC1013330cMq(Aweme aweme) {
        this.a = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = !C0XWY.LIZ(this.a.getDistance()) ? 1 : 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        eventMapBuilderNewBuilder.appendParam("dual", 1);
        eventMapBuilderNewBuilder.appendParam("aweme_type", this.a.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("is_district", i2);
        if (this.a.isLive()) {
            i = 5;
        } else {
            i = 4;
        }
        eventMapBuilderNewBuilder.appendParam("label_type", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        C1002310c54.LIZJ("nearby_feed_distance_show", mapBuilder);
    }
}
