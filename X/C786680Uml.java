package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786680Uml {
    public static final Map<AbstractC786750Ums, Long> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(new C785960Ulb(true), 5000L), TuplesKt.to(new C785930UlY(true), 5000L), TuplesKt.to(new C786700Umn(true), Long.valueOf(PageSessionHandleDelay.DEFAULT)));
    public final Map<AbstractC786750Ums, Long> LIZ = new HashMap();

    public final boolean LIZ(AbstractC786750Ums event, List<? extends AbstractC786750Ums> eventList) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        if (((LinkedList) eventList).contains(event)) {
            return false;
        }
        Long l = LIZIZ.get(event);
        if (l != null) {
            long jLongValue2 = l.longValue();
            Long l2 = (Long) ((HashMap) this.LIZ).get(event);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            if (System.currentTimeMillis() - jLongValue <= jLongValue2) {
                return false;
            }
            ((HashMap) this.LIZ).put(event, Long.valueOf(System.currentTimeMillis()));
            return true;
        }
        return true;
    }
}
