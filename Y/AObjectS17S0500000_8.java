package Y;

import O.O;
import X.AnonymousClass0974;
import X.C0F1O;
import X.C0F1W;
import X.C0F3B;
import X.C0F3W;
import X.C0F40;
import X.C0F4V;
import X.C0F4W;
import X.C0F4Y;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0F6K;
import X.C0FH2;
import X.C0FRQ;
import X.C0FTM;
import X.C1IP8;
import X.C386970Ezc;
import X.C387180Ezx;
import X.C388350F4k;
import X.C388560F5f;
import X.C388650F5o;
import X.C388840F6h;
import X.C808090VgC;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.dux.compose.api_service.IDuxComposeApi;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public class AObjectS17S0500000_8 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final Object invoke$2(AObjectS17S0500000_8 aObjectS17S0500000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            float f = 12;
            float f2 = 0;
            SurfaceKt.LIZ(null, C388840F6h.LIZIZ(f, f, f2, f2), 0L, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s, 118341161, new AObjectS17S0500000_8((Function1) aObjectS17S0500000_8.l0, (Subcategory) aObjectS17S0500000_8.l1, (Function0) aObjectS17S0500000_8.l2, (AnonymousClass0974) aObjectS17S0500000_8.l3, (Function1) aObjectS17S0500000_8.l4, 1)), c0f5s, 1572864, 61);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$0(Y.AObjectS17S0500000_8 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            X.0F5S r10 = (X.C0F5S) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r0 = r11.intValue()
            r1 = r0 & 3
            r0 = 2
            if (r1 != r0) goto L19
            boolean r0 = r10.LJIIZILJ()
            if (r0 == 0) goto L19
            r10.LJIJ()
        L16:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L19:
            java.lang.Object r0 = r9.l0
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory r0 = (com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory) r0
            boolean r0 = X.C389380F8j.LJFF(r0)
            if (r0 == 0) goto Lb7
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus r0 = com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus.SUB
        L25:
            int r3 = r0.getValue()
            java.lang.Object r1 = r9.l4
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            Y.AObjectS490S0100000_8 r7 = new Y.AObjectS490S0100000_8
            r0 = 44
            r7.<init>(r1, r0)
            java.lang.Object r5 = r9.l0
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory r5 = (com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory) r5
            java.lang.Object r6 = r9.l1
            X.0974 r6 = (X.AnonymousClass0974) r6
            r0 = 830337558(0x317df216, float:3.6953955E-9)
            r10.LJIILJJIL(r0)
            boolean r4 = r10.LJJIIJ(r3)
            java.lang.Object r0 = r9.l0
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory r0 = (com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory) r0
            boolean r0 = r10.LIZLLL(r0)
            r4 = r4 | r0
            java.lang.Object r0 = r9.l2
            X.0F98 r0 = (X.C0F98) r0
            boolean r0 = r10.LIZLLL(r0)
            r4 = r4 | r0
            boolean r0 = r10.LJIIJJI(r7)
            r4 = r4 | r0
            java.lang.Object r2 = r9.l0
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory r2 = (com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory) r2
            java.lang.Object r1 = r9.l2
            X.0F98 r1 = (X.C0F98) r1
            java.lang.Object r8 = r10.LJII()
            if (r4 != 0) goto L74
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r8 != r0) goto L7c
        L74:
            X.0F9K r8 = new X.0F9K
            r8.<init>()
            r10.LJIILIIL(r8)
        L7c:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r10.LJJIJIIJI()
            r0 = 830363151(0x317e560f, float:3.7010783E-9)
            r10.LJIILJJIL(r0)
            java.lang.Object r0 = r9.l3
            X.0FTL r0 = (X.C0FTL) r0
            boolean r0 = r10.LIZLLL(r0)
            java.lang.Object r1 = r9.l3
            X.0FTL r1 = (X.C0FTL) r1
            java.lang.Object r9 = r10.LJII()
            if (r0 != 0) goto La2
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r9 != r0) goto Lac
        La2:
            Y.AObjectS299S0100000_8 r9 = new Y.AObjectS299S0100000_8
            r0 = 28
            r9.<init>(r1, r0)
            r10.LJIILIIL(r9)
        Lac:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r10.LJJIJIIJI()
            r11 = 0
            X.C388560F5f.LIZ(r5, r6, r7, r8, r9, r10, r11)
            goto L16
        Lb7:
            com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus r0 = com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus.UN_SUB
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS17S0500000_8.invoke$0(Y.AObjectS17S0500000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$1(AObjectS17S0500000_8 aObjectS17S0500000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZIZ = C0F1W.LIZIZ(C0F3W.LIZ(C0F3W.LIZLLL(c387180Ezx), Float.NaN, 302), C0F6K.LIZ(c0f5s).LJIIIZ(), C0F40.LIZ);
            c0f5s.LJIILJJIL(467587469);
            boolean zLJIIJJI = c0f5s.LJIIJJI((Function1) aObjectS17S0500000_8.l0);
            Function1 function1 = (Function1) aObjectS17S0500000_8.l0;
            Object objLJII = c0f5s.LJII();
            if (zLJIIJJI || objLJII == C0F5X.LIZIZ) {
                objLJII = new AObjectS299S0100000_8(function1, 33);
                c0f5s.LJIILIIL(objLJII);
            }
            c0f5s.LJJIJIIJI();
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C386970Ezc.LIZ(interfaceC387190EzyLIZIZ, (Function1) objLJII);
            Subcategory subcategory = (Subcategory) aObjectS17S0500000_8.l1;
            Function0 function0 = (Function0) aObjectS17S0500000_8.l2;
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS17S0500000_8.l3;
            Function1 function12 = (Function1) aObjectS17S0500000_8.l4;
            c0f5s.LJIILJJIL(-483455358);
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(C0F3B.LIZJ, C0F1O.LJIIL, c0f5s);
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            Function0<ComposeUiNode> function02 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function02);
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
                C388560F5f.LIZIZ(O.C("接收“", subcategory.LIZIZ, "”消息"), function0, c0f5s, 0);
                SurfaceKt.LIZ(PaddingKt.LJII(PaddingKt.LJFF(c387180Ezx, 16, 0.0f, 2), 0.0f, 0.0f, 0.0f, 12, 7), C388840F6h.LIZ(8), C0F6K.LIZ(c0f5s).LJIIJ(), 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s, -1297640265, new AObjectS462S0200000_8(subcategory, function12, 1)), c0f5s, 1572870, 56);
                c0f5s.LJIILJJIL(1488621640);
                if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                    IDuxComposeApi iDuxComposeApi = (IDuxComposeApi) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IDuxComposeApi.class));
                    if (iDuxComposeApi != null) {
                        iDuxComposeApi.LJJLIIIJL();
                    }
                    C0F4Y.LIZ(C0F3W.LJ(c387180Ezx, 0), c0f5s);
                }
                c0f5s.LJJIJIIJI();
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

    public AObjectS17S0500000_8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
