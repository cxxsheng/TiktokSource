package X;

import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.order.Order;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17lE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21164117lE {
    public static final void LIZ(InterfaceC21157517kA interfaceC21157517kA) {
        Intrinsics.checkNotNullParameter(interfaceC21157517kA, "<this>");
        if (((Number) C21105217bj.LJIIIZ.getValue(null, C21105217bj.LIZ[8])).intValue() == 1) {
            Order value = interfaceC21157517kA.LJFF().getValue();
            if (value != null) {
                C21167817lp c21167817lpLIZ = value.LIZ();
                C21167817lp c21167817lpLIZ2 = C21167817lp.LIZ(c21167817lpLIZ, new C21166217lZ(MapsKt__MapsKt.toMutableMap(c21167817lpLIZ.LIZ)), null, c21167817lpLIZ.LJIIIIZZ, null, 3838);
                C21166217lZ c21166217lZ = c21167817lpLIZ2.LIZ;
                String strLIZJ = interfaceC21157517kA.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c21166217lZ.put("two_factory_auth_verify_info", strLIZJ);
                interfaceC21157517kA.LJFF().setValue(C21160317kc.LJII(C21163017l3.LIZIZ()).LJIJ(value.getDeal(), c21167817lpLIZ2, BusinessType.Generic));
                return;
            }
            interfaceC21157517kA.LIZIZ().onNext(Unit.INSTANCE);
            return;
        }
        interfaceC21157517kA.LIZIZ().onNext(Unit.INSTANCE);
    }
}
