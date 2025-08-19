package Y;

import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C0FTM;
import X.C371090Ea0;
import X.C387080Ezn;
import X.C387090Ezo;
import X.C387180Ezx;
import X.C389600F9f;
import X.InterfaceC370670EYk;
import X.InterfaceC387190Ezy;
import X.InterfaceC387730F2a;
import androidx.compose.material.SurfaceKt;
import androidx.compose.ui.platform.InspectableValueKt;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS823S0100000_8 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS823S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS823S0100000_8 aObjectS823S0100000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387190Ezy composed = (InterfaceC387190Ezy) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        c0f5s.LJIILJJIL(-208978015);
        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = composed.LJIIIZ(new C387090Ezo(InspectableValueKt.LIZ, new AObjectS823S0100000_8((Function0) aObjectS823S0100000_8.l0, 0)));
        c0f5s.LJJIJIIJI();
        return interfaceC387190EzyLJIIIZ;
    }

    public static final Object invoke$2(AObjectS823S0100000_8 aObjectS823S0100000_8, Object Klay, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            CommonSubscribeManagePageComposeKt.LIZ((SubScribeManagerPageEnterParam) aObjectS823S0100000_8.l0, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS823S0100000_8 aObjectS823S0100000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC387190Ezy composed = (InterfaceC387190Ezy) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        c0f5s.LJIILJJIL(1767924441);
        C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
        c0f5s.LJIILJJIL(-2025170835);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        C0F5Y c0f5y = C0F5X.LIZIZ;
        if (objLJII == c0f5y) {
            objLJII = new C371090Ea0();
            c0f5s.LJIILIIL(objLJII);
        }
        InterfaceC370670EYk interfaceC370670EYk = (InterfaceC370670EYk) objLJII;
        c0f5s.LJJIJIIJI();
        c0f5s.LJIILJJIL(-2025168922);
        boolean zLJIIJJI = c0f5s.LJIIJJI((Function0) aObjectS823S0100000_8.l0);
        Function0 function0 = (Function0) aObjectS823S0100000_8.l0;
        Object objLJII2 = c0f5s.LJII();
        if (zLJIIJJI || objLJII2 == c0f5y) {
            objLJII2 = new AObjectS490S0100000_8(function0, 13);
            c0f5s.LJIILIIL(objLJII2);
        }
        c0f5s.LJJIJIIJI();
        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = composed.LJIIIZ(C387080Ezn.LIZ(c387180Ezx, interfaceC370670EYk, null, true, null, null, (Function0) objLJII2));
        c0f5s.LJJIJIIJI();
        return interfaceC387190EzyLJIIIZ;
    }

    public static final Object invoke$3(AObjectS823S0100000_8 aObjectS823S0100000_8, Object obj, Object obj2, Object obj3) {
        int i;
        InterfaceC387730F2a Klay = (InterfaceC387730F2a) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
        if ((iIntValue & 6) == 0) {
            if (c0f5s.LJIIJJI(Klay)) {
                i = 4;
            } else {
                i = 2;
            }
            iIntValue |= i;
        }
        if ((iIntValue & 19) == 18 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            SurfaceKt.LIZ(null, null, 0L, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s, 1518953381, new AObjectS462S0200000_8(Klay, (C389600F9f) aObjectS823S0100000_8.l0, 2)), c0f5s, 1572864, 63);
        }
        return Unit.INSTANCE;
    }
}
