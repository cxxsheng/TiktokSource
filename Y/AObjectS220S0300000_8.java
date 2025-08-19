package Y;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F1O;
import X.C0F1U;
import X.C0F24;
import X.C0F26;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0FH2;
import X.C0FRQ;
import X.C0FTM;
import X.C1IP8;
import X.C388350F4k;
import X.C388950F6s;
import X.C389600F9f;
import X.InterfaceC387190Ezy;
import X.InterfaceC387730F2a;
import Y.AObjectS79S0400000_8;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS220S0300000_8 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS220S0300000_8 aObjectS220S0300000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            final Function1 function1 = (Function1) aObjectS220S0300000_8.l0;
            final C389600F9f c389600F9f = (C389600F9f) aObjectS220S0300000_8.l1;
            final AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS220S0300000_8.l2;
            KlayModuleKt.LIZ(null, null, null, null, C0FTM.LIZIZ(c0f5s, 673997996, new Function3<InterfaceC387730F2a, C0F5S, Integer, Unit>() { // from class: X.0F5T
                @Override // kotlin.jvm.functions.Function3
                public final Unit invoke(InterfaceC387730F2a interfaceC387730F2a, C0F5S c0f5s2, Integer num) {
                    int i;
                    InterfaceC387730F2a Klay = interfaceC387730F2a;
                    C0F5S c0f5s3 = c0f5s2;
                    int iIntValue = num.intValue();
                    Intrinsics.checkNotNullParameter(Klay, "$this$Klay");
                    if ((iIntValue & 6) == 0) {
                        if (c0f5s3.LJIIJJI(Klay)) {
                            i = 4;
                        } else {
                            i = 2;
                        }
                        iIntValue |= i;
                    }
                    if ((iIntValue & 19) == 18 && c0f5s3.LJIIZILJ()) {
                        c0f5s3.LJIJ();
                    } else {
                        float f = 12;
                        float f2 = 0;
                        SurfaceKt.LIZ(null, C388840F6h.LIZIZ(f, f, f2, f2), 0L, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s3, -482145552, new AObjectS79S0400000_8(function1, Klay, c389600F9f, anonymousClass0974, 3)), c0f5s3, 1572864, 61);
                    }
                    return Unit.INSTANCE;
                }
            }), c0f5s, 24576, 15);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS220S0300000_8 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            r6 = r8
            X.0F5S r6 = (X.C0F5S) r6
            java.lang.Number r9 = (java.lang.Number) r9
            int r0 = r9.intValue()
            r1 = r0 & 3
            r0 = 2
            if (r1 != r0) goto L1a
            boolean r0 = r6.LJIIZILJ()
            if (r0 == 0) goto L1a
            r6.LJIJ()
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            r3 = 0
            r0 = 922826819(0x37013843, float:7.702099E-6)
            r6.LJIILJJIL(r0)
            java.lang.Object r0 = r7.l0
            X.1GNZ r0 = (X.C1GNZ) r0
            boolean r0 = r6.LIZLLL(r0)
            java.lang.Object r2 = r7.l0
            X.1GNZ r2 = (X.C1GNZ) r2
            java.lang.Object r1 = r7.l1
            X.0974 r1 = (X.AnonymousClass0974) r1
            java.lang.Object r4 = r6.LJII()
            if (r0 != 0) goto L40
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r4 != r0) goto L49
        L40:
            Y.AObjectS207S0200000_51 r4 = new Y.AObjectS207S0200000_51
            r0 = 0
            r4.<init>(r2, r1, r0)
            r6.LJIILIIL(r4)
        L49:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r6.LJJIJIIJI()
            Y.AObjectS734S0100000_8 r2 = new Y.AObjectS734S0100000_8
            java.lang.Object r1 = r7.l2
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = 9
            r2.<init>(r1, r0)
            r0 = -782384704(0xffffffffd15dc1c0, float:-5.9527397E10)
            androidx.compose.runtime.internal.ComposableLambdaImpl r5 = X.C0FTM.LIZIZ(r6, r0, r2)
            r7 = 384(0x180, float:5.38E-43)
            r8 = 1
            defpackage.ScrollWrapperKt.LIZ(r3, r4, r5, r6, r7, r8)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS220S0300000_8.invoke$1(Y.AObjectS220S0300000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$2(Y.AObjectS220S0300000_8 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r5 = r7
            X.0F5S r5 = (X.C0F5S) r5
            java.lang.Number r8 = (java.lang.Number) r8
            int r0 = r8.intValue()
            r1 = r0 & 3
            r0 = 2
            if (r1 != r0) goto L1a
            boolean r0 = r5.LJIIZILJ()
            if (r0 == 0) goto L1a
            r5.LJIJ()
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            java.lang.Object r0 = r6.l0
            X.0F9o r0 = (X.C389690F9o) r0
            X.0F9f r2 = r0.LIZ
            if (r2 != 0) goto L28
            java.lang.String r0 = "panelParams"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L28:
            java.lang.Object r3 = r6.l1
            X.0974 r3 = (X.AnonymousClass0974) r3
            r0 = 414534127(0x18b549ef, float:4.6862057E-24)
            r5.LJIILJJIL(r0)
            java.lang.Object r0 = r6.l2
            X.0FTL r0 = (X.C0FTL) r0
            boolean r0 = r5.LIZLLL(r0)
            java.lang.Object r1 = r6.l2
            X.0FTL r1 = (X.C0FTL) r1
            java.lang.Object r4 = r5.LJII()
            if (r0 != 0) goto L4d
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r4 != r0) goto L57
        L4d:
            Y.AObjectS299S0100000_8 r4 = new Y.AObjectS299S0100000_8
            r0 = 37
            r4.<init>(r1, r0)
            r5.LJIILIIL(r4)
        L57:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5.LJJIJIIJI()
            r6 = 0
            r7 = r6
            X.C388610F5k.LIZIZ(r2, r3, r4, r5, r6, r7)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS220S0300000_8.invoke$2(Y.AObjectS220S0300000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$0(AObjectS220S0300000_8 aObjectS220S0300000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C0F26.LIZ(InterfaceC387190Ezy.LIZ, ((Number) ((C0EV9) aObjectS220S0300000_8.l0).getValue()).floatValue());
            float fFloatValue = ((Number) ((C0EV9) aObjectS220S0300000_8.l1).getValue()).floatValue();
            if (fFloatValue != 1.0f) {
                interfaceC387190EzyLIZ = C388950F6s.LIZIZ(interfaceC387190EzyLIZ, fFloatValue, fFloatValue, 0.0f, 0.0f, null, false, 0, 131068);
            }
            Function3 function3 = (Function3) aObjectS220S0300000_8.l2;
            c0f5s.LJIILJJIL(733328855);
            C0F24.LIZ.getClass();
            C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, false, c0f5s);
            c0f5s.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(c0f5s);
            C0FRQ c0frqLJIIIZ = c0f5s.LJIIIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ);
            if (c0f5s.LJIL() instanceof C1IP8) {
                c0f5s.LJIIJ();
                if (c0f5s.LJIIL()) {
                    c0f5s.LJIIIIZZ(function0);
                } else {
                    c0f5s.LJFF();
                }
                C388350F4k.LIZ(c0f5s, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(c0f5s, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), Integer.valueOf(iLIZ))) {
                    c0f5s.LJIILIIL(Integer.valueOf(iLIZ));
                    c0f5s.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(c0f5s), c0f5s, 0);
                c0f5s.LJIILJJIL(2058660585);
                C0F1U c0f1u = C0F1U.LIZ;
                c0f5s.LJIILJJIL(-788387777);
                if (function3 != null) {
                    function3.invoke(c0f1u, c0f5s, 6);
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

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS220S0300000_8(Object obj, C0EV9<Float> c0ev9, C0EV9<Float> c0ev92, Function3<? super InterfaceC387730F2a, ? super C0F5S, ? super Integer, Unit> function3) {
        this.$t = function3;
        this.l0 = obj;
        this.l1 = c0ev9;
        this.l2 = c0ev92;
    }
}
