package X;

import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634600sWt {
    public static final Map<Integer, String> LIZ;

    static {
        int i = C1634620sWv.LIZ;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(C1634620sWv.LIZ), "福袋"), TuplesKt.to(Integer.valueOf(C1634620sWv.LIZIZ), "红包"));
    }

    public static final void LIZ(RevenueInstanceScope scope, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(scope, InterfaceC1634610sWu.class);
        if (interfaceC1634610sWu == null || !interfaceC1634610sWu.LIZIZ()) {
            return;
        }
        Iterator<T> it = interfaceC1634610sWu.GD().getIcons().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2072507xQ) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2072507xQ c2072507xQ = (C2072507xQ) next;
        if (c2072507xQ != null) {
            String str = LIZ.get(Integer.valueOf(c2072507xQ.LIZ));
            if (str == null) {
                str = "";
            }
            interfaceC1634610sWu.lb0(String.valueOf(i), str);
        }
    }

    public static final void LIZIZ(RevenueInstanceScope scope, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(scope, InterfaceC1634610sWu.class);
        if (interfaceC1634610sWu == null || !interfaceC1634610sWu.LIZIZ()) {
            return;
        }
        Iterator<T> it = interfaceC1634610sWu.GD().getIcons().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2072507xQ) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2072507xQ c2072507xQ = (C2072507xQ) next;
        if (c2072507xQ != null) {
            String str = LIZ.get(Integer.valueOf(c2072507xQ.LIZ));
            if (str == null) {
                str = "";
            }
            interfaceC1634610sWu.t01(String.valueOf(i), str);
        }
    }

    public static final void LIZJ(RevenueInstanceScope scope, int i, String strategyId, long j, String benefit, String extraMessage) {
        Object next;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(benefit, "benefit");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        ScopeManager.LIZ.getClass();
        InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(scope, InterfaceC1634610sWu.class);
        if (interfaceC1634610sWu == null || !interfaceC1634610sWu.LIZIZ()) {
            return;
        }
        Iterator<T> it = interfaceC1634610sWu.GD().getIcons().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2072507xQ) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2072507xQ c2072507xQ = (C2072507xQ) next;
        if (c2072507xQ != null) {
            String str = LIZ.get(Integer.valueOf(c2072507xQ.LIZ));
            if (str == null) {
                str = "";
            }
            interfaceC1634610sWu.zr0(String.valueOf(i), j / 1000, str, strategyId, MapsKt__MapsKt.mutableMapOf(new Pair("temp_benefit", benefit), new Pair("temp_extra_message", extraMessage)));
        }
    }

    public static final void LIZLLL(RevenueInstanceScope scope, int i, String strategyId, long j, String benefit, String extraMessage) {
        Object next;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(benefit, "benefit");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        ScopeManager.LIZ.getClass();
        InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(scope, InterfaceC1634610sWu.class);
        if (interfaceC1634610sWu == null || !interfaceC1634610sWu.LIZIZ()) {
            return;
        }
        Iterator<T> it = interfaceC1634610sWu.GD().getIcons().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2072507xQ) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2072507xQ c2072507xQ = (C2072507xQ) next;
        if (c2072507xQ != null) {
            String str = LIZ.get(Integer.valueOf(c2072507xQ.LIZ));
            if (str == null) {
                str = "";
            }
            interfaceC1634610sWu.e70(String.valueOf(i), j / 1000, str, strategyId, MapsKt__MapsKt.mutableMapOf(new Pair("temp_benefit", benefit), new Pair("temp_extra_message", extraMessage)));
        }
    }
}
