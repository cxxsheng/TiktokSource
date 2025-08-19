package androidx.compose.material;

import X.C0F1O;
import X.C0F1W;
import X.C0F24;
import X.C0F3T;
import X.C0F40;
import X.C0F4V;
import X.C0F4W;
import X.C0F54;
import X.C0F5A;
import X.C0F5M;
import X.C0F5R;
import X.C0F5S;
import X.C0F5V;
import X.C0FBA;
import X.C0FH2;
import X.C0FRQ;
import X.C0FTM;
import X.C1IOV;
import X.C1IP8;
import X.C373230EdS;
import X.C373510Edu;
import X.C385010EwS;
import X.C385950Exy;
import X.C386750EzG;
import X.C388350F4k;
import X.C388980F6v;
import X.C393570FOm;
import X.InterfaceC371230EaE;
import X.InterfaceC387190Ezy;
import X.InterfaceC388400F4p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SurfaceKt {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC388400F4p interfaceC388400F4p, long j, long j2, C0F5A c0f5a, float f, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f2 = f;
        long jLIZ = j2;
        long jLIZIZ = j;
        C0F5A c0f5a2 = c0f5a;
        InterfaceC388400F4p interfaceC388400F4p2 = interfaceC388400F4p;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1412203386);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC388400F4p2)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0 && composerImplLJIJJLI.LJJIIJZLJL(jLIZIZ)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i3 |= i10;
        }
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0 && composerImplLJIJJLI.LJJIIJZLJL(jLIZ)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        int i13 = i2 & 16;
        if (i13 != 0) {
            i3 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f5a2)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        int i14 = i2 & 32;
        if (i14 != 0) {
            i3 |= 196608;
        } else if ((458752 & i) == 0) {
            if (composerImplLJIJJLI.LJJIII(f2)) {
                i7 = 131072;
            } else {
                i7 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            }
            i3 |= i7;
        }
        final Function2<? super C0F5S, ? super Integer, Unit> function22 = function2;
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((3670016 & i) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function22)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((i3 & 2995931) == 599186 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
            } else {
                if (i11 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if (i12 != 0) {
                    interfaceC388400F4p2 = C0F40.LIZ;
                }
                if ((i2 & 4) != 0) {
                    jLIZIZ = C0F5M.LIZ(composerImplLJIJJLI).LIZIZ();
                }
                if ((i2 & 8) != 0) {
                    jLIZ = ColorsKt.LIZ(jLIZIZ, composerImplLJIJJLI);
                }
                if (i13 != 0) {
                    c0f5a2 = null;
                }
                if (i14 != 0) {
                    f2 = 0;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            C385950Exy c385950Exy = ElevationOverlayKt.LIZIZ;
            final float f3 = ((C386750EzG) composerImplLJIJJLI.LJIILLIIL(c385950Exy)).a + f2;
            final InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            final InterfaceC388400F4p interfaceC388400F4p3 = interfaceC388400F4p2;
            final long j3 = jLIZIZ;
            final C0F5A c0f5a3 = c0f5a2;
            final float f4 = f2;
            function22 = function22;
            CompositionLocalKt.LIZIZ(new C393570FOm[]{ContentColorKt.LIZ.LIZIZ(new C0FBA(jLIZ)), c385950Exy.LIZIZ(new C386750EzG(f3))}, C0FTM.LIZIZ(composerImplLJIJJLI, -1822160838, new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @DebugMetadata(c = "androidx.compose.material.SurfaceKt$Surface$1$2", f = "Surface.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: androidx.compose.material.SurfaceKt$Surface$1$2, reason: invalid class name */
                /* loaded from: classes45.dex */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC371230EaE, Continuation<? super Unit>, Object> {
                    public int label;

                    public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC371230EaE interfaceC371230EaE, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(interfaceC371230EaE, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    InterfaceC387190Ezy interfaceC387190EzyLIZ;
                    C0F5S c0f5s3 = c0f5s2;
                    if ((num.intValue() & 11) == 2 && c0f5s3.LJIIZILJ()) {
                        c0f5s3.LJIJ();
                    } else {
                        InterfaceC387190Ezy interfaceC387190Ezy4 = interfaceC387190Ezy3;
                        InterfaceC388400F4p interfaceC388400F4p4 = interfaceC388400F4p3;
                        long jLIZ2 = j3;
                        C0F5R c0f5r = (C0F5R) c0f5s3.LJIILLIIL(ElevationOverlayKt.LIZ);
                        float f5 = f3;
                        c0f5s3.LJIILJJIL(1561611256);
                        if (ULong.m2047equalsimpl0(jLIZ2, C0F5M.LIZ(c0f5s3).LIZIZ()) && c0f5r != null) {
                            jLIZ2 = c0f5r.LIZ(jLIZ2, f5, c0f5s3, 0);
                        }
                        c0f5s3.LJJIJIIJI();
                        C0F5A c0f5a4 = c0f5a3;
                        InterfaceC387190Ezy interfaceC387190EzyLIZ2 = C0F54.LIZ(interfaceC387190Ezy4, f4, interfaceC388400F4p4);
                        if (c0f5a4 != null) {
                            interfaceC387190EzyLIZ = C388980F6v.LIZ(c0f5a4.LIZ, InterfaceC387190Ezy.LIZ, c0f5a4.LIZIZ, interfaceC388400F4p4);
                        } else {
                            interfaceC387190EzyLIZ = InterfaceC387190Ezy.LIZ;
                        }
                        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = C0F3T.LIZ(C0F1W.LIZIZ(interfaceC387190EzyLIZ2.LJIIIZ(interfaceC387190EzyLIZ), jLIZ2, interfaceC388400F4p4), interfaceC388400F4p4).LJIIIZ(new AppendedSemanticsElement(false, AFLambdaS360S0000000_8.get$arr$(52)));
                        Unit unit = Unit.INSTANCE;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                        C373510Edu c373510Edu = C373230EdS.LIZ;
                        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ2 = interfaceC387190EzyLJIIIZ.LJIIIZ(new SuspendPointerInputElement(unit, null, anonymousClass2, 6));
                        Function2<C0F5S, Integer, Unit> function23 = function22;
                        c0f5s3.LJIILJJIL(733328855);
                        C0F24.LIZ.getClass();
                        C0FH2 c0fh2LIZJ = BoxKt.LIZJ(C0F1O.LIZIZ, true, c0f5s3);
                        c0f5s3.LJIILJJIL(-1323940314);
                        int iLIZ = C0F5V.LIZ(c0f5s3);
                        C0FRQ c0frqLJIIIZ = c0f5s3.LJIIIZ();
                        ComposeUiNode.LJFF.getClass();
                        Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
                        ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJIIIZ2);
                        if (c0f5s3.LJIL() instanceof C1IP8) {
                            c0f5s3.LJIIJ();
                            if (c0f5s3.LJIIL()) {
                                c0f5s3.LJIIIIZZ(function0);
                            } else {
                                c0f5s3.LJFF();
                            }
                            C388350F4k.LIZ(c0f5s3, c0fh2LIZJ, ComposeUiNode.Companion.LJ);
                            C388350F4k.LIZ(c0f5s3, c0frqLJIIIZ, ComposeUiNode.Companion.LIZLLL);
                            Function2<ComposeUiNode, Integer, Unit> function24 = ComposeUiNode.Companion.LJFF;
                            if (c0f5s3.LJIIL() || !Intrinsics.areEqual(c0f5s3.LJII(), Integer.valueOf(iLIZ))) {
                                c0f5s3.LJIILIIL(Integer.valueOf(iLIZ));
                                c0f5s3.LJJI(Integer.valueOf(iLIZ), function24);
                            }
                            composableLambdaImplLIZ.invoke(new C0F4V(c0f5s3), c0f5s3, 0);
                            c0f5s3.LJIILJJIL(2058660585);
                            function23.invoke(c0f5s3, 0);
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJIJJ();
                            c0f5s3.LJJIJIIJI();
                            c0f5s3.LJJIJIIJI();
                        } else {
                            C0F5V.LIZIZ();
                            throw null;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }), composerImplLJIJJLI, 56);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final Function2<? super C0F5S, ? super Integer, Unit> function23 = function22;
            final C0F5A c0f5a4 = c0f5a2;
            final float f5 = f2;
            final long j4 = jLIZ;
            final long j5 = jLIZIZ;
            final InterfaceC387190Ezy interfaceC387190Ezy4 = interfaceC387190Ezy2;
            final InterfaceC388400F4p interfaceC388400F4p4 = interfaceC388400F4p2;
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    SurfaceKt.LIZ(interfaceC387190Ezy4, interfaceC388400F4p4, j5, j4, c0f5a4, f5, function23, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
