package androidx.compose.foundation.lazy;

import X.C0F0Y;
import X.C0F1O;
import X.C0F24;
import X.C0F3B;
import X.C0F5S;
import X.C1IOV;
import X.C387030Ezi;
import X.C388680F5r;
import X.InterfaceC371540Eaj;
import X.InterfaceC384950EwM;
import X.InterfaceC387050Ezk;
import X.InterfaceC387190Ezy;
import X.InterfaceC387320F0l;
import X.InterfaceC387330F0m;
import X.InterfaceC387450F0y;
import X.InterfaceC387460F0z;
import androidx.compose.runtime.ComposerImpl;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0722000_8;

/* loaded from: classes54.dex */
public final class LazyDslKt {
    public static final void LIZ(InterfaceC387190Ezy interfaceC387190Ezy, LazyListState lazyListState, InterfaceC387050Ezk interfaceC387050Ezk, boolean z, InterfaceC387460F0z interfaceC387460F0z, InterfaceC387320F0l interfaceC387320F0l, InterfaceC371540Eaj interfaceC371540Eaj, boolean z2, Function1<? super InterfaceC384950EwM, Unit> function1, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        boolean z4 = z2;
        InterfaceC371540Eaj interfaceC371540EajLIZ = interfaceC371540Eaj;
        InterfaceC387320F0l interfaceC387320F0l2 = interfaceC387320F0l;
        InterfaceC387460F0z interfaceC387460F0z2 = interfaceC387460F0z;
        InterfaceC387050Ezk c388680F5r = interfaceC387050Ezk;
        LazyListState lazyListStateLIZ = lazyListState;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-740714857);
        int i13 = i2 & 1;
        if (i13 != 0) {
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
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0 && composerImplLJIJJLI.LJIIJJI(lazyListStateLIZ)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i3 |= i12;
        }
        int i14 = i2 & 4;
        if (i14 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c388680F5r)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        int i15 = i2 & 8;
        if (i15 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0 && composerImplLJIJJLI.LJIIJJI(interfaceC387460F0z2)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i3 |= i11;
        }
        int i16 = i2 & 32;
        if (i16 != 0) {
            i3 |= 196608;
        } else if ((458752 & i) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387320F0l2)) {
                i7 = 131072;
            } else {
                i7 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            }
            i3 |= i7;
        }
        if ((3670016 & i) == 0) {
            if ((i2 & 64) == 0 && composerImplLJIJJLI.LJIIJJI(interfaceC371540EajLIZ)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i3 |= i10;
        }
        int i17 = i2 & 128;
        if (i17 != 0) {
            i3 |= 12582912;
        } else if ((29360128 & i) == 0) {
            if (composerImplLJIJJLI.LJJII(z4)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i3 |= i8;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 234881024) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function1)) {
                i9 = 67108864;
            } else {
                i9 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
            }
            i3 |= i9;
        }
        if ((i3 & 191739611) == 38347922 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
            z3 = z;
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
                z3 = z;
            } else {
                if (i13 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                z3 = false;
                if ((i2 & 2) != 0) {
                    lazyListStateLIZ = C0F0Y.LIZ(0, 0, composerImplLJIJJLI, 3);
                    i3 &= -113;
                }
                if (i14 != 0) {
                    float f = 0;
                    c388680F5r = new C388680F5r(f, f, f, f);
                }
                if (i15 == 0) {
                    z3 = z;
                }
                if ((i2 & 16) != 0) {
                    if (!z3) {
                        interfaceC387460F0z2 = C0F3B.LIZJ;
                    } else {
                        interfaceC387460F0z2 = C0F3B.LIZLLL;
                    }
                    i3 &= -57345;
                }
                if (i16 != 0) {
                    C0F24.LIZ.getClass();
                    interfaceC387320F0l2 = C0F1O.LJIIL;
                }
                if ((i2 & 64) != 0) {
                    interfaceC371540EajLIZ = C387030Ezi.LIZ(composerImplLJIJJLI);
                    i3 &= -3670017;
                }
                if (i17 != 0) {
                    z4 = true;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            int i18 = i3 >> 3;
            LazyListKt.LIZ(interfaceC387190Ezy2, lazyListStateLIZ, c388680F5r, z3, true, interfaceC371540EajLIZ, z4, 0, interfaceC387320F0l2, interfaceC387460F0z2, null, null, function1, composerImplLJIJJLI, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (458752 & i18) | (i18 & 3670016) | ((i3 << 9) & 234881024) | ((i3 << 15) & 1879048192), (i3 >> 18) & 896, 3200);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS0S0722000_8(interfaceC387190Ezy2, (InterfaceC387190Ezy) lazyListStateLIZ, (LazyListState) c388680F5r, (InterfaceC387050Ezk) z3, (boolean) interfaceC387460F0z2, (InterfaceC387460F0z) interfaceC387320F0l2, (InterfaceC387320F0l) interfaceC371540EajLIZ, (InterfaceC371540Eaj) z4, (boolean) function1, (Function1<? super InterfaceC384950EwM, Unit>) i, i2, 0);
        }
    }

    public static final void LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy, LazyListState lazyListState, InterfaceC387050Ezk interfaceC387050Ezk, boolean z, InterfaceC387450F0y interfaceC387450F0y, InterfaceC387330F0m interfaceC387330F0m, InterfaceC371540Eaj interfaceC371540Eaj, boolean z2, Function1<? super InterfaceC384950EwM, Unit> function1, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        boolean z4 = z2;
        InterfaceC371540Eaj interfaceC371540EajLIZ = interfaceC371540Eaj;
        InterfaceC387330F0m interfaceC387330F0m2 = interfaceC387330F0m;
        InterfaceC387450F0y interfaceC387450F0y2 = interfaceC387450F0y;
        InterfaceC387050Ezk c388680F5r = interfaceC387050Ezk;
        LazyListState lazyListStateLIZ = lazyListState;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1724297413);
        int i13 = i2 & 1;
        if (i13 != 0) {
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
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0 && composerImplLJIJJLI.LJIIJJI(lazyListStateLIZ)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i3 |= i12;
        }
        int i14 = i2 & 4;
        if (i14 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c388680F5r)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        int i15 = i2 & 8;
        if (i15 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0 && composerImplLJIJJLI.LJIIJJI(interfaceC387450F0y2)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i3 |= i11;
        }
        int i16 = i2 & 32;
        if (i16 != 0) {
            i3 |= 196608;
        } else if ((458752 & i) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387330F0m2)) {
                i7 = 131072;
            } else {
                i7 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            }
            i3 |= i7;
        }
        if ((3670016 & i) == 0) {
            if ((i2 & 64) == 0 && composerImplLJIJJLI.LJIIJJI(interfaceC371540EajLIZ)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i3 |= i10;
        }
        int i17 = i2 & 128;
        if (i17 != 0) {
            i3 |= 12582912;
        } else if ((29360128 & i) == 0) {
            if (composerImplLJIJJLI.LJJII(z4)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i3 |= i8;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((234881024 & i) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function1)) {
                i9 = 67108864;
            } else {
                i9 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
            }
            i3 |= i9;
        }
        if ((i3 & 191739611) == 38347922 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
            z3 = z;
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
                z3 = z;
            } else {
                if (i13 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                z3 = false;
                if ((i2 & 2) != 0) {
                    lazyListStateLIZ = C0F0Y.LIZ(0, 0, composerImplLJIJJLI, 3);
                    i3 &= -113;
                }
                if (i14 != 0) {
                    float f = 0;
                    c388680F5r = new C388680F5r(f, f, f, f);
                }
                if (i15 == 0) {
                    z3 = z;
                }
                if ((i2 & 16) != 0) {
                    if (!z3) {
                        interfaceC387450F0y2 = C0F3B.LIZ;
                    } else {
                        interfaceC387450F0y2 = C0F3B.LIZIZ;
                    }
                    i3 &= -57345;
                }
                if (i16 != 0) {
                    C0F24.LIZ.getClass();
                    interfaceC387330F0m2 = C0F1O.LJIIIZ;
                }
                if ((i2 & 64) != 0) {
                    interfaceC371540EajLIZ = C387030Ezi.LIZ(composerImplLJIJJLI);
                    i3 &= -3670017;
                }
                if (i17 != 0) {
                    z4 = true;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            int i18 = i3 >> 3;
            LazyListKt.LIZ(interfaceC387190Ezy2, lazyListStateLIZ, c388680F5r, z3, false, interfaceC371540EajLIZ, z4, 0, null, null, interfaceC387330F0m2, interfaceC387450F0y2, function1, composerImplLJIJJLI, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (458752 & i18) | (i18 & 3670016), ((i3 >> 15) & 14) | ((i3 >> 9) & 112) | ((i3 >> 18) & 896), 896);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS0S0722000_8(interfaceC387190Ezy2, (InterfaceC387190Ezy) lazyListStateLIZ, (LazyListState) c388680F5r, (InterfaceC387050Ezk) z3, (boolean) interfaceC387450F0y2, (InterfaceC387450F0y) interfaceC387330F0m2, (InterfaceC387330F0m) interfaceC371540EajLIZ, (InterfaceC371540Eaj) z4, (boolean) function1, (Function1<? super InterfaceC384950EwM, Unit>) i, i2, 1);
        }
    }
}
