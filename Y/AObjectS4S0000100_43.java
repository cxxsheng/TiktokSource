package Y;

import X.C1148680ft9;
import X.C17C8;
import X.C17NQ;
import X.C20885116hK;
import X.C20885316hM;
import X.C20901916k2;
import X.C21156817k3;
import X.C21181717o4;
import X.InterfaceC1641620siD;
import X.InterfaceC1702406ep;
import X.InterfaceC20885016hJ;
import X.InterfaceC20945216r1;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.incentive.exchange.ui.IncomeExchangePopupDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkReserveSettleBeInviteDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkReserverSettleDialog;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS4S0000100_43 implements Function1 {
    public final int $t;
    public long j0;

    public static final Object invoke$0(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        return PkReserveSettleBeInviteDialog.onCreate$lambda$7(aObjectS4S0000100_43.j0, ((Long) obj).longValue());
    }

    public static final Object invoke$1(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        return PkReserverSettleDialog.onCreate$lambda$9(aObjectS4S0000100_43.j0, ((Long) obj).longValue());
    }

    public static final Object invoke$9(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        return IncomeExchangePopupDialog.logExchangeSuccess$lambda$11(aObjectS4S0000100_43.j0, (C1148680ft9) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public AObjectS4S0000100_43(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$10(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C17C8 it = (C17C8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ = Long.valueOf(j);
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C17NQ createAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        createAnnieXCardOrNull.LJ(new AObjectS4S0000100_43(j, 13));
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(new AObjectS4S0000100_43(j, 14));
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS4S0000100_43(j, 15));
        componentLifecycle.LIZJ(new AObjectS9S0000100_43(j, 0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS4S0000100_43(j, 16));
        componentLifecycle.LIZJ(new AObjectS9S0000100_43(j, 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C21156817k3 it = (C21156817k3) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(Intrinsics.compare(it.LIZJ, j));
    }

    public static final Object invoke$4(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS1S0000100_25(j, 0));
        componentLifecycle.LIZJ(new AObjectS291S0000000_43(0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C17NQ createAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        createAnnieXCardOrNull.LJ(new AObjectS4S0000100_43(j, 7));
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(new AObjectS4S0000100_43(j, 4));
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS1S0000100_25(j, 1));
        componentLifecycle.LIZJ(new AObjectS291S0000000_43(1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long j = aObjectS4S0000100_43.j0;
        C21181717o4 reportTrace = (C21181717o4) obj;
        Intrinsics.checkNotNullParameter(reportTrace, "$this$reportTrace");
        reportTrace.LIZ.put("gift_id", String.valueOf(j));
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS4S0000100_43.j0;
        InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
        if (interfaceC20945216r1LJJJLZIJ != null) {
            interfaceC20945216r1LJJJLZIJ.LJ("load_link_control", LiveTracingMonitorKt.EventModule.PK, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))), new JSONObject());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS4S0000100_43.j0;
        InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
        if (interfaceC20945216r1LJJJLZIJ != null) {
            interfaceC20945216r1LJJJLZIJ.LJ("load_link_control", LiveTracingMonitorKt.EventModule.PK, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis))), new JSONObject());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS4S0000100_43 aObjectS4S0000100_43, Object obj) {
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1;
        InterfaceC20885016hJ value;
        long j = aObjectS4S0000100_43.j0;
        ((Long) obj).longValue();
        C20885316hM c20885316hM = C20885116hK.d;
        Long lValueOf = Long.valueOf(j);
        c20885316hM.getClass();
        C20885116hK c20885116hKLIZ = C20885316hM.LIZ(lValueOf);
        if (c20885116hKLIZ != null && (interfaceC1702406epZk1 = c20885116hKLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.LIZ("timer");
        }
        return Unit.INSTANCE;
    }
}
