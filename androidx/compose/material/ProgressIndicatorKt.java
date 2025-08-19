package androidx.compose.material;

import X.C0EX3;
import X.C0F3P;
import X.C0F3W;
import X.C0F5M;
import X.C0F5S;
import X.C0FBA;
import X.C1IOV;
import X.C369770EUy;
import X.C370850EZc;
import X.C370860EZd;
import X.C385010EwS;
import X.C385980Ey1;
import X.C385990Ey2;
import X.C386030Ey6;
import X.C386410Eyi;
import X.C386560Eyx;
import X.C386820EzN;
import X.C386840EzP;
import X.C386870EzS;
import X.C387000Ezf;
import X.C390400FCh;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import X.InterfaceC388360F4l;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class ProgressIndicatorKt {
    public static final float LIZ = 40;
    public static final C369770EUy LIZIZ;

    static {
        new C369770EUy(0.2f, 0.0f, 0.8f, 1.0f);
        new C369770EUy(0.4f, 0.0f, 1.0f, 1.0f);
        new C369770EUy(0.0f, 0.0f, 0.65f, 1.0f);
        new C369770EUy(0.1f, 0.0f, 0.45f, 1.0f);
        LIZIZ = new C369770EUy(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public static final void LIZIZ(InterfaceC388360F4l interfaceC388360F4l, float f, float f2, long j, C390400FCh c390400FCh) {
        float f3 = 2;
        float f4 = c390400FCh.LIZ / f3;
        float fLIZLLL = C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ()) - (f3 * f4);
        long jLIZ = C0EX3.LIZ(f4, f4);
        long jLIZ2 = C386410Eyi.LIZ(fLIZLLL, fLIZLLL);
        InterfaceC388360F4l.g4.getClass();
        interfaceC388360F4l.LJJLIIIJLJLI(j, f, f2, jLIZ, jLIZ2, 1.0f, c390400FCh, null, C0F3P.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, long j, float f, long j2, int i, C0F5S c0f5s, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        final long j3;
        int i8;
        int i9;
        final long j4 = j2;
        int i10 = i;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        float f2 = f;
        long j5 = j;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1119119072);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i5 = 4;
            } else {
                i5 = 2;
            }
            i4 = i5 | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            if ((i3 & 2) == 0 && composerImplLJIJJLI.LJJIIJZLJL(j5)) {
                i9 = 32;
            } else {
                i9 = 16;
            }
            i4 |= i9;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else if ((i2 & 896) == 0) {
            if (composerImplLJIJJLI.LJJIII(f2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i4 |= i6;
        }
        int i13 = i3 & 8;
        if (i13 != 0) {
            i4 |= 3072;
        } else if ((i2 & 7168) == 0) {
            if (composerImplLJIJJLI.LJJIIJZLJL(j4)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i4 |= i7;
        }
        if ((57344 & i2) == 0) {
            if ((i3 & 16) == 0 && composerImplLJIJJLI.LJJIIJ(i10)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i4 |= i8;
        }
        if ((i4 & 46811) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
            j3 = j4;
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i2 & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
            } else {
                if (i11 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if ((i3 & 2) != 0) {
                    j5 = ((C0FBA) C0F5M.LIZ(composerImplLJIJJLI).LIZ.getValue()).LIZ;
                }
                if (i12 != 0) {
                    f2 = C386870EzS.LIZ;
                }
                if (i13 != 0) {
                    j4 = C0FBA.LJI;
                }
                if ((i3 & 16) != 0) {
                    i10 = 2;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            final C390400FCh c390400FCh = new C390400FCh(((InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ)).LJJLIIIJJIZ(f2), 0.0f, i10, 0, 26);
            InfiniteTransition infiniteTransitionLIZJ = C385990Ey2.LIZJ(1, composerImplLJIJJLI, null);
            C386560Eyx c386560Eyx = VectorConvertersKt.LIZIZ;
            C370860EZd c370860EZd = C370850EZc.LIZIZ;
            final C385980Ey1 c385980Ey1LIZIZ = C385990Ey2.LIZIZ(infiniteTransitionLIZJ, 0, 5, c386560Eyx, C386030Ey6.LIZ(C386030Ey6.LIZJ(6660, 0, c370860EZd, 2), null, 6), null, composerImplLJIJJLI, 16);
            final C385980Ey1 c385980Ey1LIZ = C385990Ey2.LIZ(infiniteTransitionLIZJ, 286.0f, C386030Ey6.LIZ(C386030Ey6.LIZJ(1332, 0, c370860EZd, 2), null, 6), null, composerImplLJIJJLI, 4536, 8);
            AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(50);
            C386840EzP c386840EzP = new C386840EzP();
            aFLambdaS360S0000000_8.invoke(c386840EzP);
            final C385980Ey1 c385980Ey1LIZ2 = C385990Ey2.LIZ(infiniteTransitionLIZJ, 290.0f, C386030Ey6.LIZ(new C386820EzN(c386840EzP), null, 6), null, composerImplLJIJJLI, 4536, 8);
            AFLambdaS360S0000000_8 aFLambdaS360S0000000_82 = AFLambdaS360S0000000_8.get$arr$(51);
            C386840EzP c386840EzP2 = new C386840EzP();
            aFLambdaS360S0000000_82.invoke(c386840EzP2);
            final C385980Ey1 c385980Ey1LIZ3 = C385990Ey2.LIZ(infiniteTransitionLIZJ, 290.0f, C386030Ey6.LIZ(new C386820EzN(c386840EzP2), null, 6), null, composerImplLJIJJLI, 4536, 8);
            j3 = j4;
            final long j6 = j5;
            final float f3 = f2;
            CanvasKt.LIZ(C0F3W.LJII(ProgressSemanticsKt.LIZ(interfaceC387190Ezy2), LIZ), new Function1<InterfaceC388360F4l, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC388360F4l interfaceC388360F4l) {
                    float f4;
                    InterfaceC388360F4l interfaceC388360F4l2 = interfaceC388360F4l;
                    ProgressIndicatorKt.LIZIZ(interfaceC388360F4l2, 0.0f, 360.0f, j4, c390400FCh);
                    float fAbs = Math.abs(c385980Ey1LIZ2.getValue().floatValue() - c385980Ey1LIZ3.getValue().floatValue());
                    float fFloatValue = c385980Ey1LIZ3.getValue().floatValue() + (((c385980Ey1LIZIZ.getValue().intValue() * 216.0f) % 360.0f) - 90.0f) + c385980Ey1LIZ.getValue().floatValue();
                    float f5 = f3;
                    long j7 = j6;
                    C390400FCh c390400FCh2 = c390400FCh;
                    if (c390400FCh2.LIZJ == 0) {
                        f4 = 0.0f;
                    } else {
                        f4 = ((f5 / (ProgressIndicatorKt.LIZ / 2)) * 57.29578f) / 2.0f;
                    }
                    ProgressIndicatorKt.LIZIZ(interfaceC388360F4l2, fFloatValue + f4, Math.max(fAbs, 0.1f), j7, c390400FCh2);
                    return Unit.INSTANCE;
                }
            }, composerImplLJIJJLI, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            final long j7 = j5;
            final float f4 = f2;
            final int i14 = i10;
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.material.ProgressIndicatorKt$CircularProgressIndicator$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    ProgressIndicatorKt.LIZ(interfaceC387190Ezy3, j7, f4, j3, i14, c0f5s2, C385010EwS.LIZ(i2 | 1), i3);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
