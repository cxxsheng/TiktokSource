package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC976960bQB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C976970bQC b;

    public RunnableC976960bQB(String str, C976970bQC c976970bQC) {
        this.a = str;
        this.b = c976970bQC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", this.a);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LJI(this.b.a));
        eventMapBuilderNewBuilder.appendParam("has_groupon_tab", C547560LSt.LIZ(Boolean.valueOf(C2401111IsM.LIZIZ.z7())));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_account_change_monitor", mapBuilder);
    }
}
