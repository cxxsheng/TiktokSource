package X;

import Y.AObjectS79S0400000_8;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388620F5l {
    public static final void LIZ(final C389600F9f panelParams, final Function0<Unit> onClick, final AnonymousClass0974<Boolean> shouldAvoidBottomHeight, final Function1<? super Integer, Unit> onHeightChange, C0F5S c0f5s, final int i) {
        int i2;
        boolean zLIZIZ;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(shouldAvoidBottomHeight, "shouldAvoidBottomHeight");
        Intrinsics.checkNotNullParameter(onHeightChange, "onHeightChange");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-934577932);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(panelParams)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i2 = i6 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onClick)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i2 |= i5;
        }
        if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(shouldAvoidBottomHeight)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i2 |= i4;
        }
        if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onHeightChange)) {
                i3 = 2048;
            } else {
                i3 = 1024;
            }
            i2 |= i3;
        }
        if ((i2 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (panelParams.LIZLLL) {
                zLIZIZ = C0F6L.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            C0F6L.LIZ(zLIZIZ, Boolean.valueOf(!panelParams.LIZLLL), C0FTM.LIZIZ(composerImplLJIJJLI, -1989142013, new AObjectS79S0400000_8(onHeightChange, panelParams, onClick, shouldAvoidBottomHeight, 2)), composerImplLJIJJLI, 384, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F66
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C389600F9f c389600F9f = panelParams;
                    Function0 function0 = onClick;
                    AnonymousClass0974 anonymousClass0974 = shouldAvoidBottomHeight;
                    Function1 function1 = onHeightChange;
                    int i7 = i;
                    ((Integer) obj2).intValue();
                    C388620F5l.LIZ(c389600F9f, function0, anonymousClass0974, function1, (C0F5S) obj, C385010EwS.LIZ(i7 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
