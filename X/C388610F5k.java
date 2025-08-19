package X;

import Y.AObjectS1S0302000_8;
import Y.AObjectS220S0300000_8;
import Y.AObjectS734S0100000_8;
import Y.AObjectS81S0101000_8;
import androidx.compose.runtime.ComposerImpl;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388610F5k {
    public static final void LIZ(C389600F9f panelParams, C0F5S c0f5s, int i) {
        int i2;
        boolean zLIZIZ;
        int i3;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-67661169);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(panelParams)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (panelParams.LIZLLL) {
                zLIZIZ = C0F6L.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            C0F6L.LIZ(zLIZIZ, Boolean.valueOf(!panelParams.LIZLLL), C0FTM.LIZIZ(composerImplLJIJJLI, 609561568, new AObjectS734S0100000_8(panelParams, 20)), composerImplLJIJJLI, 384, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS81S0101000_8(panelParams, i, 19);
        }
    }

    public static final void LIZIZ(C389600F9f panelParams, AnonymousClass0974<Boolean> shouldAvoidBottomHeight, Function1<? super C386750EzG, Unit> function1, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean zLIZIZ;
        Object obj = function1;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Intrinsics.checkNotNullParameter(shouldAvoidBottomHeight, "shouldAvoidBottomHeight");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-69740454);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(panelParams)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(shouldAvoidBottomHeight)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(obj)) {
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
                obj = null;
            }
            if (panelParams.LIZLLL) {
                zLIZIZ = C0F6L.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            C0F6L.LIZ(zLIZIZ, Boolean.valueOf(!panelParams.LIZLLL), C0FTM.LIZIZ(composerImplLJIJJLI, 1315065835, new AObjectS220S0300000_8(obj, panelParams, shouldAvoidBottomHeight, 3)), composerImplLJIJJLI, 384, 0);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS1S0302000_8(panelParams, shouldAvoidBottomHeight, obj, i, i2, 3);
        }
    }
}
