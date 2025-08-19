package androidx.compose.animation;

import X.C0F1O;
import X.C0F24;
import X.C0F5S;
import X.C0F7H;
import X.C1IOV;
import X.C385010EwS;
import X.C388960F6t;
import X.InterfaceC387190Ezy;
import X.InterfaceC389250F7w;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.runtime.ComposerImpl;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class AnimatedContentKt {
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ee, code lost:
    
        r5.add(r20.LIZLLL());
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0249  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S> void LIZ(final androidx.compose.animation.core.Transition<S> r20, X.InterfaceC387190Ezy r21, kotlin.jvm.functions.Function1<? super X.C0F7H<S>, X.C388960F6t> r22, X.C0F24 r23, kotlin.jvm.functions.Function1<? super S, ? extends java.lang.Object> r24, final kotlin.jvm.functions.Function4<? super X.InterfaceC389250F7w, ? super S, ? super X.C0F5S, ? super java.lang.Integer, kotlin.Unit> r25, X.C0F5S r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.AnimatedContentKt.LIZ(androidx.compose.animation.core.Transition, X.0Ezy, kotlin.jvm.functions.Function1, X.0F24, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, X.0F5S, int, int):void");
    }

    public static final <S> void LIZIZ(final S s, InterfaceC387190Ezy interfaceC387190Ezy, Function1<? super C0F7H<S>, C388960F6t> function1, C0F24 c0f24, String str, Function1<? super S, ? extends Object> function12, final Function4<? super InterfaceC389250F7w, ? super S, ? super C0F5S, ? super Integer, Unit> function4, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str2 = str;
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = function12;
        C0F24 c0f242 = c0f24;
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_82 = function1;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(2132720749);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(s)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LIZLLL(aFLambdaS360S0000000_82)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        int i13 = i2 & 8;
        if (i13 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0f242)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        int i14 = i2 & 16;
        if (i14 != 0) {
            i3 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(str2)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        int i15 = i2 & 32;
        if (i15 != 0) {
            i3 |= 196608;
        } else if ((458752 & i) == 0) {
            if (composerImplLJIJJLI.LIZLLL(aFLambdaS360S0000000_8)) {
                i9 = 131072;
            } else {
                i9 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            }
            i3 |= i9;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((3670016 & i) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function4)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i3 |= i10;
        }
        if ((i3 & 2995931) == 599186 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i11 != 0) {
                interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
            }
            if (i12 != 0) {
                aFLambdaS360S0000000_82 = AFLambdaS360S0000000_8.get$arr$(2);
            }
            if (i13 != 0) {
                C0F24.LIZ.getClass();
                c0f242 = C0F1O.LIZIZ;
            }
            if (i14 != 0) {
                str2 = "AnimatedContent";
            }
            if (i15 != 0) {
                aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(3);
            }
            int i16 = i3 >> 3;
            InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            Function1<? super C0F7H<S>, C388960F6t> function13 = aFLambdaS360S0000000_82;
            C0F24 c0f243 = c0f242;
            Function1<? super S, ? extends Object> function14 = aFLambdaS360S0000000_8;
            LIZ(TransitionKt.LIZLLL(s, str2, composerImplLJIJJLI, (i3 & 8) | (i3 & 14) | ((i3 >> 9) & 112), 0), interfaceC387190Ezy3, function13, c0f243, function14, function4, composerImplLJIJJLI, (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i16) | (i16 & 458752), 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final Function1<? super S, ? extends Object> function15 = aFLambdaS360S0000000_8;
            final String str3 = str2;
            final C0F24 c0f244 = c0f242;
            final Function1<? super C0F7H<S>, C388960F6t> function16 = aFLambdaS360S0000000_82;
            final InterfaceC387190Ezy interfaceC387190Ezy4 = interfaceC387190Ezy2;
            c1iovLJJJJJL.LIZLLL = new Function2<C0F5S, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C0F5S c0f5s2, Integer num) {
                    num.intValue();
                    AnimatedContentKt.LIZIZ(s, interfaceC387190Ezy4, function16, c0f244, str3, function15, function4, c0f5s2, C385010EwS.LIZ(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
