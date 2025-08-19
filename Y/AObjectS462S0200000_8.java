package Y;

import X.C0F1O;
import X.C0F1W;
import X.C0F24;
import X.C0F3B;
import X.C0F3L;
import X.C0F3W;
import X.C0F40;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F6K;
import X.C0FH2;
import X.C0FRQ;
import X.C1IP8;
import X.C387180Ezx;
import X.C388350F4k;
import X.C388530F5c;
import X.C388550F5e;
import X.C388560F5f;
import X.C388650F5o;
import X.C388720F5v;
import X.C388740F5x;
import X.C389380F8j;
import X.C389600F9f;
import X.C808090VgC;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public class AObjectS462S0200000_8 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS462S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final Object invoke$0(AObjectS462S0200000_8 aObjectS462S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            CommonSubscribeManagePageComposeKt.LIZJ((ServiceAccount) aObjectS462S0200000_8.l0, !((C388740F5x) aObjectS462S0200000_8.l1).LIZLLL, c0f5s, 0, 0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS462S0200000_8 aObjectS462S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(c387180Ezx);
            Subcategory subcategory = (Subcategory) aObjectS462S0200000_8.l0;
            Function1 function1 = (Function1) aObjectS462S0200000_8.l1;
            c0f5s.LJIILJJIL(-483455358);
            C0F3L c0f3l = C0F3B.LIZJ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, C0F1O.LJIIL, c0f5s);
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZLLL);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function0);
                } else {
                    c0f5s.LJFF();
                }
                C388350F4k.LIZ(c0f5s, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(c0f5s, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
                    c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
                    c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s), c0f5s, 0);
                c0f5s.LJIILJJIL(2058660585);
                boolean zLJFF = C389380F8j.LJFF(subcategory);
                C388560F5f.LIZJ(subcategory, SubscribeStatus.SUB.getValue(), "接收", zLJFF, function1, c0f5s, 432);
                C388550F5e.LIZIZ(6, 0, c0f5s, PaddingKt.LJII(c387180Ezx, 16, 0.0f, 0.0f, 0.0f, 14));
                C388560F5f.LIZJ(subcategory, SubscribeStatus.UN_SUB.getValue(), "不接收", !zLJFF, function1, c0f5s, 432);
                c0f5s.LJJIJIIJI();
                c0f5s.LJIJJ();
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS462S0200000_8 aObjectS462S0200000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C0F1W.LIZIZ(C0F3W.LIZJ(c387180Ezx), C0F6K.LIZ(c0f5s).LJIJI(), C0F40.LIZ);
            C389600F9f c389600F9f = (C389600F9f) aObjectS462S0200000_8.l1;
            c0f5s.LJIILJJIL(-483455358);
            C0F3L c0f3l = C0F3B.LIZJ;
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(c0f3l, C0F1O.LJIIL, c0f5s);
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZIZ);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function0);
                } else {
                    c0f5s.LJFF();
                }
                C388350F4k.LIZ(c0f5s, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(c0f5s, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
                    c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
                    c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s), c0f5s, 0);
                c0f5s.LJIILJJIL(2058660585);
                C388530F5c.LIZ(c389600F9f, C388720F5v.LIZ.LIZ(c387180Ezx, true), c0f5s, 0);
                c0f5s.LJJIJIIJI();
                c0f5s.LJIJJ();
                c0f5s.LJJIJIIJI();
                c0f5s.LJJIJIIJI();
                ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                if (iCommonSubscribePlatformService != null) {
                    iCommonSubscribePlatformService.isLocalTest();
                }
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }
}
