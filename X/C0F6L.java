package X;

import Y.AObjectS0S0212000_8;
import Y.AObjectS734S0100000_8;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import com.bytedance.dux.compose.basic.DuxThemeColorMode;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6L, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6L {
    public static final C0F7K LIZ;
    public static final C0F7J LIZIZ;

    static {
        C385940Exx c385940Exx = C0F7Y.LIZ;
        LIZ = C0F7K.LIZ;
        LIZIZ = C0F7J.LIZ;
    }

    public static final boolean LIZIZ() {
        if (C921403c9.LIZ().LJJJLL() == DuxThemeColorMode.DARK.getThemeColorMode()) {
            return true;
        }
        return false;
    }

    public static final void LIZ(boolean z, Boolean bool, Function2<? super C0F5S, ? super Integer, Unit> content, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        Object obj;
        int i6;
        Boolean bool2 = bool;
        boolean zLIZIZ = z;
        Intrinsics.checkNotNullParameter(content, "content");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-2046536890);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0 && composerImplLJIJJLI.LJJII(zLIZIZ)) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            i3 = i6 | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(bool2)) {
                i4 = 32;
            } else {
                i4 = 16;
            }
            i3 |= i4;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(content)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i3 & MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO) == 146 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
            } else {
                if ((i2 & 1) != 0) {
                    zLIZIZ = LIZIZ();
                }
                if (i7 != 0) {
                    bool2 = Boolean.FALSE;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                composerImplLJIJJLI.LJIILJJIL(-1255186831);
                composerImplLJIJJLI.LJIILJJIL(-1287415114);
                Object objLJII = composerImplLJIJJLI.LJII();
                C0F5S.LIZ.getClass();
                if (objLJII == C0F5X.LIZIZ) {
                    if (zLIZIZ) {
                        obj = LIZIZ;
                    } else {
                        obj = LIZ;
                    }
                    C388910F6o.LJIILIIL();
                    objLJII = C388910F6o.LJ(obj, C385960Exz.LIZ);
                    composerImplLJIJJLI.LJIILIIL(objLJII);
                }
                composerImplLJIJJLI.LJJJJ(false);
                CompositionLocalKt.LIZ(C0F7Y.LIZ.LIZIZ(((AnonymousClass0974) objLJII).getValue()), C0FTM.LIZIZ(composerImplLJIJJLI, 805400843, new AObjectS734S0100000_8(content, 16)), composerImplLJIJJLI, 48);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                composerImplLJIJJLI.LJIILJJIL(-1254807825);
                CompositionLocalKt.LIZ(C0F7Y.LIZ.LIZIZ(C388250F4a.LIZ(C0F6M.LIZIZ, composerImplLJIJJLI).getValue()), C0FTM.LIZIZ(composerImplLJIJJLI, 595050594, new AObjectS734S0100000_8(content, 17)), composerImplLJIJJLI, 48);
                composerImplLJIJJLI.LJJJJ(false);
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS0S0212000_8(bool2, zLIZIZ, content, i, i2, 1);
        }
    }
}
