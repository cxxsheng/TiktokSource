package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529430pnG extends AbstractC1529470pnK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1529430pnG(String bid) {
        super(bid);
        Intrinsics.checkNotNullParameter(bid, "bid");
    }

    public final void LIZ(C1529450pnI event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1501000p3P.LIZIZ("interactive_monitor", "event must be not null", null);
            return;
        }
        event.LIZIZ.LIZ(this.LIZ, "bid");
        C1501000p3P.LJ("interactive_monitor", "interactive report", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", event.LIZ), TuplesKt.to("param", event.LIZIZ.LIZ)));
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event.LIZ, event.LIZIZ.LIZ, "com.bytedance.interaction.game.base.monitor.InteractiveDefaultReport", "com.bytedance.interaction.game.base.monitor.InteractiveDefaultReport", "report", "(Lcom/bytedance/interaction/game/base/monitor/AbsInteractiveEvent;)V", "0");
    }
}
