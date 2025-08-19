package X;

import androidx.compose.runtime.ComposerImpl;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4F, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4F {
    public static final void LIZ(boolean z, boolean z2, float f, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        float f2 = f;
        boolean z3 = z2;
        boolean z4 = z;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1245642976);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJJII(z4)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJJII(z3)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJJIII(f2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i3 & MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i7 != 0) {
                z4 = false;
            }
            if (i8 != 0) {
                z3 = true;
            }
            if (i9 != 0) {
                f2 = 20;
            }
            composerImplLJIJJLI.LJIILJJIL(-1407524426);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                Boolean boolValueOf = Boolean.valueOf(z4);
                C388910F6o.LJIILIIL();
                objLJII = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            composerImplLJIJJLI.LJIILJJIL(-1407522570);
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (objLJII2 == c0f5y) {
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                C388910F6o.LJIILIIL();
                objLJII2 = C388910F6o.LJ(boolValueOf2, C385960Exz.LIZ);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            AnonymousClass0974 anonymousClass09742 = (AnonymousClass0974) objLJII2;
            composerImplLJIJJLI.LJJJJ(false);
            if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
                if (((Boolean) anonymousClass09742.getValue()).booleanValue()) {
                    composerImplLJIJJLI.LJIILJJIL(-683443349);
                    Intrinsics.checkNotNullParameter(C385250Ewq.LIZ, "<this>");
                    C0F49.LIZ((C389280F7z) C2405561IzX.LIZ.getValue(), null, null, 0L, f2, composerImplLJIJJLI, (i3 << 6) & 57344, 14);
                    composerImplLJIJJLI.LJJJJ(false);
                } else {
                    composerImplLJIJJLI.LJIILJJIL(-683305306);
                    Intrinsics.checkNotNullParameter(C385250Ewq.LIZ, "<this>");
                    C0F49.LIZ((C389280F7z) C2405561IzX.LIZIZ.getValue(), null, null, 0L, f2, composerImplLJIJJLI, (i3 << 6) & 57344, 14);
                    composerImplLJIJJLI.LJJJJ(false);
                }
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final float f3 = f2;
            final boolean z5 = z4;
            final boolean z6 = z3;
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F4G
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z7 = z5;
                    boolean z8 = z6;
                    float f4 = f3;
                    int i10 = i;
                    int i11 = i2;
                    ((Integer) obj2).intValue();
                    C0F4F.LIZ(z7, z8, f4, (C0F5S) obj, C385010EwS.LIZ(i10 | 1), i11);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
