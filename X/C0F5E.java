package X;

import Y.AObjectS734S0100000_8;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5E, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F5E {
    public static final void LIZ(float f, float f2, float f3, float f4, final Function2<? super C0F5S, ? super Integer, Unit> content, C0F5S c0f5s, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f5 = f3;
        float f6 = f2;
        float f7 = f4;
        float f8 = f;
        Intrinsics.checkNotNullParameter(content, "content");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-940527101);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJJIII(f8)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJJIII(f6)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LJJIII(f5)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        int i12 = i2 & 8;
        if (i12 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LJJIII(f7)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerImplLJIJJLI.LIZLLL(content)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i9 != 0) {
                f8 = 0;
            }
            if (i10 != 0) {
                f6 = 0;
            }
            if (i11 != 0) {
                f5 = 0;
            }
            if (i12 != 0) {
                f7 = 0;
            }
            SurfaceKt.LIZ(null, C388840F6h.LIZIZ(f8, f6, f5, f7), 0L, 0L, null, 0.0f, C0FTM.LIZIZ(composerImplLJIJJLI, 658673735, new AObjectS734S0100000_8(content, 18)), composerImplLJIJJLI, 1572864, 61);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final float f9 = f5;
            final float f10 = f7;
            final float f11 = f8;
            final float f12 = f6;
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F5J
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    float f13 = f11;
                    float f14 = f12;
                    float f15 = f9;
                    float f16 = f10;
                    Function2 function2 = content;
                    int i13 = i;
                    int i14 = i2;
                    ((Integer) obj2).intValue();
                    C0F5E.LIZ(f13, f14, f15, f16, function2, (C0F5S) obj, C385010EwS.LIZ(i13 | 1), i14);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
