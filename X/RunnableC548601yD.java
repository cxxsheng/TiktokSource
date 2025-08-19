package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC548601yD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC548601yD(String str, Map<String, String> map) {
        this.a = str;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("err_msg", this.a);
        eventMapBuilderNewBuilder.appendParam(this.b);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_half_screen_crash_monitor", mapBuilder);
    }
}
