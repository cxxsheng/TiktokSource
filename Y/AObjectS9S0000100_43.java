package Y;

import X.C20901916k2;
import X.InterfaceC20945216r1;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS9S0000100_43 implements Function3 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS9S0000100_43(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$0(AObjectS9S0000100_43 aObjectS9S0000100_43, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS9S0000100_43.j0;
        InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
        if (interfaceC20945216r1LJJJLZIJ != null) {
            LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.PK;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
            if (obj2 == null) {
                obj2 = "";
            }
            pairArr[1] = TuplesKt.to("url", obj2);
            interfaceC20945216r1LJJJLZIJ.LJ("load_link_control", eventModule, -1, str, MapsKt__MapsKt.mutableMapOf(pairArr), new JSONObject());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS9S0000100_43 aObjectS9S0000100_43, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS9S0000100_43.j0;
        InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
        if (interfaceC20945216r1LJJJLZIJ != null) {
            LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.PK;
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
            if (obj2 == null) {
                obj2 = "";
            }
            pairArr[1] = TuplesKt.to("url", obj2);
            interfaceC20945216r1LJJJLZIJ.LJ("load_link_control", eventModule, -1, str, MapsKt__MapsKt.mutableMapOf(pairArr), new JSONObject());
        }
        return Unit.INSTANCE;
    }
}
