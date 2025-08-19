package androidx.compose.foundation;

import X.C0F5S;
import X.C0F5X;
import X.C0F8F;
import X.C0FLQ;
import X.C0FLS;
import X.C385280Ewt;
import X.C385290Ewu;
import X.C385330Ewy;
import X.C387030Ezi;
import X.C387090Ezo;
import X.C387180Ezx;
import X.C388200F3v;
import X.C388890F6m;
import X.C392750FLi;
import X.C392760FLj;
import X.InterfaceC371310EaM;
import X.InterfaceC371540Eaj;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS100S0210000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class ScrollKt {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.ScrollState LIZ(X.C0F5S r5) {
        /*
            r0 = -1464256199(0xffffffffa8b93939, float:-2.0563942E-14)
            r5.LJIILJJIL(r0)
            r4 = 0
            java.lang.Object[] r3 = new java.lang.Object[r4]
            X.0FAH r2 = androidx.compose.foundation.ScrollState.LJIIIIZZ
            r0 = -699453458(0xffffffffd64f2fee, float:-5.6951191E13)
            r5.LJIILJJIL(r0)
            boolean r0 = r5.LJJIIJ(r4)
            java.lang.Object r1 = r5.LJII()
            if (r0 != 0) goto L24
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L2c
        L24:
            androidx.compose.foundation.ScrollKt$rememberScrollState$1$1 r1 = new androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
            r1.<init>()
            r5.LJIILIIL(r1)
        L2c:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r5.LJJIJIIJI()
            r0 = 4
            java.lang.Object r0 = X.C0FAB.LIZ(r3, r2, r1, r5, r0)
            androidx.compose.foundation.ScrollState r0 = (androidx.compose.foundation.ScrollState) r0
            r5.LJJIJIIJI()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ScrollKt.LIZ(X.0F5S):androidx.compose.foundation.ScrollState");
    }

    public static InterfaceC387190Ezy LIZJ(InterfaceC387190Ezy interfaceC387190Ezy, ScrollState scrollState) {
        return LIZIZ(interfaceC387190Ezy, scrollState, false, null, true, true);
    }

    public static final InterfaceC387190Ezy LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy, final ScrollState scrollState, final boolean z, final InterfaceC371540Eaj interfaceC371540Eaj, final boolean z2, final boolean z3) {
        return interfaceC387190Ezy.LJIIIZ(new C387090Ezo(InspectableValueKt.LIZ, new Function3<InterfaceC387190Ezy, C0F5S, Integer, InterfaceC387190Ezy>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC387190Ezy invoke(InterfaceC387190Ezy interfaceC387190Ezy2, C0F5S c0f5s, Integer num) {
                Orientation orientation;
                C0F5S c0f5s2 = c0f5s;
                num.intValue();
                c0f5s2.LJIILJJIL(1478351300);
                InterfaceC371310EaM interfaceC371310EaMLIZIZ = C387030Ezi.LIZIZ(c0f5s2);
                c0f5s2.LJIILJJIL(773894976);
                c0f5s2.LJIILJJIL(-492369756);
                Object objLJII = c0f5s2.LJII();
                C0F5S.LIZ.getClass();
                if (objLJII == C0F5X.LIZIZ) {
                    objLJII = new C385280Ewt(C385290Ewu.LJFF(EmptyCoroutineContext.INSTANCE, c0f5s2));
                    c0f5s2.LJIILIIL(objLJII);
                }
                c0f5s2.LJJIJIIJI();
                final CoroutineScope coroutineScope = ((C385280Ewt) objLJII).a;
                c0f5s2.LJJIJIIJI();
                C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
                final boolean z4 = z;
                final boolean z5 = z3;
                final boolean z6 = z2;
                final ScrollState scrollState2 = scrollState;
                InterfaceC387190Ezy interfaceC387190EzyLIZ = C388890F6m.LIZ(c387180Ezx, new Function1<C0F8F, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C0F8F c0f8f) {
                        C0F8F c0f8f2 = c0f8f;
                        KProperty<Object>[] kPropertyArr = C0FLS.LIZ;
                        C0FLQ<Boolean> c0flq = SemanticsProperties.LJIIL;
                        KProperty<Object>[] kPropertyArr2 = C0FLS.LIZ;
                        Boolean bool = Boolean.TRUE;
                        c0flq.getClass();
                        c0f8f2.LIZ(c0flq, bool);
                        C385330Ewy c385330Ewy = new C385330Ewy(new ALambdaS839S0100000_8(scrollState2, 10), new ALambdaS839S0100000_8(scrollState2, 11), z4);
                        if (z5) {
                            C0FLQ<C385330Ewy> c0flq2 = SemanticsProperties.LJIILLIIL;
                            c0flq2.getClass();
                            c0f8f2.LIZ(c0flq2, c385330Ewy);
                        } else {
                            C0FLQ<C385330Ewy> c0flq3 = SemanticsProperties.LJIILL;
                            c0flq3.getClass();
                            c0f8f2.LIZ(c0flq3, c385330Ewy);
                        }
                        if (z6) {
                            c0f8f2.LIZ(C392760FLj.LIZLLL, new C392750FLi(null, new ALambdaS100S0210000_8(coroutineScope, z5, scrollState2, 0)));
                        }
                        return Unit.INSTANCE;
                    }
                });
                if (z3) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                boolean zLIZJ = C387030Ezi.LIZJ((LayoutDirection) c0f5s2.LJIILLIIL(CompositionLocalsKt.LJIIJ), orientation, z);
                ScrollState scrollState3 = scrollState;
                InterfaceC387190Ezy interfaceC387190EzyLIZIZ = ScrollableKt.LIZIZ(c387180Ezx, scrollState3, orientation, interfaceC371310EaMLIZIZ, z2, zLIZJ, interfaceC371540Eaj, scrollState3.LIZJ);
                InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = C388200F3v.LIZ(interfaceC387190EzyLIZ, orientation).LJIIIZ(interfaceC371310EaMLIZIZ.LIZLLL()).LJIIIZ(interfaceC387190EzyLIZIZ).LJIIIZ(new ScrollingLayoutElement(scrollState, z, z3));
                c0f5s2.LJJIJIIJI();
                return interfaceC387190EzyLJIIIZ;
            }
        }));
    }
}
