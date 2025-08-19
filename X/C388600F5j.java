package X;

import androidx.compose.material.TextKt;
import androidx.compose.runtime.ComposerImpl;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388600F5j {
    public static final void LIZ(final String text, InterfaceC387190Ezy interfaceC387190Ezy, long j, C0FI8 c0fi8, C387540F1h c387540F1h, long j2, C0FIX c0fix, C0FJK c0fjk, long j3, int i, boolean z, int i2, int i3, Function1<? super C391700FHh, Unit> function1, C0F5S c0f5s, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Function1<? super C391700FHh, Unit> function12;
        int i20;
        int i21;
        int i22;
        int i23 = i2;
        int i24 = i;
        C0FJK c0fjk2 = c0fjk;
        C0FIX c0fix2 = c0fix;
        C387540F1h c387540F1h2 = c387540F1h;
        boolean z2 = z;
        C0FI8 c0fi82 = c0fi8;
        long j4 = j3;
        long jLJIIZILJ = j;
        long j5 = j2;
        InterfaceC387190Ezy interfaceC387190Ezy2 = interfaceC387190Ezy;
        Intrinsics.checkNotNullParameter(text, "text");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1953053581);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(text)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i7 = i8 | i4;
        } else {
            i7 = i4;
        }
        int i25 = i6 & 2;
        if (i25 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC387190Ezy2)) {
                i9 = 32;
            } else {
                i9 = 16;
            }
            i7 |= i9;
        }
        if ((i4 & 384) == 0) {
            if ((i6 & 4) == 0 && composerImplLJIJJLI.LJJIIJZLJL(jLJIIZILJ)) {
                i22 = 256;
            } else {
                i22 = 128;
            }
            i7 |= i22;
        }
        int i26 = 1024;
        if ((i4 & 3072) == 0) {
            if ((i6 & 8) == 0 && composerImplLJIJJLI.LJIIJJI(c0fi82)) {
                i21 = 2048;
            } else {
                i21 = 1024;
            }
            i7 |= i21;
        }
        int i27 = i6 & 16;
        if (i27 != 0) {
            i7 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c387540F1h2)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i7 |= i10;
        }
        int i28 = i6 & 32;
        if (i28 != 0) {
            i7 |= 196608;
        } else if ((196608 & i4) == 0) {
            if (composerImplLJIJJLI.LJJIIJZLJL(j5)) {
                i11 = 131072;
            } else {
                i11 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            }
            i7 |= i11;
        }
        int i29 = i6 & 64;
        if (i29 != 0) {
            i7 |= 1572864;
        } else if ((1572864 & i4) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0fix2)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i7 |= i12;
        }
        int i30 = i6 & 128;
        if (i30 != 0) {
            i7 |= 12582912;
        } else if ((12582912 & i4) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0fjk2)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i7 |= i13;
        }
        int i31 = i6 & 256;
        if (i31 != 0) {
            i7 |= 100663296;
        } else if ((100663296 & i4) == 0) {
            if (composerImplLJIJJLI.LJJIIJZLJL(j4)) {
                i14 = 67108864;
            } else {
                i14 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
            }
            i7 |= i14;
        }
        int i32 = i6 & 512;
        if (i32 != 0) {
            i7 |= 805306368;
        } else if ((805306368 & i4) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i24)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i7 |= i15;
        }
        int i33 = i6 & 1024;
        if (i33 != 0) {
            i16 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (composerImplLJIJJLI.LJJII(z2)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i5 | i17;
        } else {
            i16 = i5;
        }
        int i34 = i6 & 2048;
        if (i34 != 0) {
            i16 |= 48;
        } else if ((i5 & 48) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i23)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i16 |= i18;
        }
        int i35 = i6 & 4096;
        if (i35 != 0) {
            i16 |= 384;
        } else if ((i5 & 384) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i3)) {
                i19 = 256;
            } else {
                i19 = 128;
            }
            i16 |= i19;
        }
        int i36 = i6 & 8192;
        if (i36 != 0) {
            i16 |= 3072;
        } else if ((i5 & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function1)) {
                i26 = 2048;
            }
            i16 |= i26;
        }
        if ((i7 & 306783379) == 306783378 && (i16 & 1171) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
            i20 = i3;
            function12 = function1;
        } else {
            composerImplLJIJJLI.LJJLIL();
            if ((i4 & 1) != 0 && !composerImplLJIJJLI.LJJJLIIL()) {
                composerImplLJIJJLI.LJIJ();
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                }
                if ((i6 & 8) != 0) {
                    i7 &= -7169;
                }
                i20 = i3;
                function12 = function1;
            } else {
                if (i25 != 0) {
                    interfaceC387190Ezy2 = InterfaceC387190Ezy.LIZ;
                }
                if ((i6 & 4) != 0) {
                    jLJIIZILJ = C0F6K.LIZ(composerImplLJIJJLI).LJIIZILJ();
                    i7 &= -897;
                }
                if ((i6 & 8) != 0) {
                    c0fi82 = C0F6K.LIZIZ(composerImplLJIJJLI).LJFF;
                    i7 &= -7169;
                }
                function12 = null;
                if (i27 != 0) {
                    c387540F1h2 = null;
                }
                if (i28 != 0) {
                    j5 = C0FIR.LIZJ;
                }
                if (i29 != 0) {
                    c0fix2 = null;
                }
                if (i30 != 0) {
                    c0fjk2 = null;
                }
                if (i31 != 0) {
                    j4 = C0FIR.LIZJ;
                }
                i20 = 1;
                if (i32 != 0) {
                    i24 = 1;
                }
                if (i33 != 0) {
                    z2 = true;
                }
                if (i34 != 0) {
                    i23 = UserPublishActiveness.INVALID_VALUE;
                }
                if (i35 == 0) {
                    i20 = i3;
                }
                if (i36 == 0) {
                    function12 = function1;
                }
            }
            composerImplLJIJJLI.LJJJJI();
            int i37 = i7 << 6;
            int i38 = (i7 & 14) | (i7 & 112) | (i7 & 896) | ((i7 << 3) & 458752) | (29360128 & i37) | (234881024 & i37) | (i37 & 1879048192);
            int i39 = i7 >> 24;
            int i40 = i16 << 6;
            c387540F1h2 = c387540F1h2;
            c0fix2 = c0fix2;
            c0fjk2 = c0fjk2;
            TextKt.LIZ(text, interfaceC387190Ezy2, jLJIIZILJ, 0L, null, c387540F1h2, null, j5, c0fix2, c0fjk2, j4, i24, z2, i23, i20, function12, c0fi82, composerImplLJIJJLI, i38, (i39 & 112) | (i39 & 14) | (i40 & 896) | (i40 & 7168) | (57344 & i40) | (i40 & 458752) | ((i7 << 9) & 3670016), 88);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            final InterfaceC387190Ezy interfaceC387190Ezy3 = interfaceC387190Ezy2;
            final long j6 = jLJIIZILJ;
            final C0FI8 c0fi83 = c0fi82;
            final C387540F1h c387540F1h3 = c387540F1h2;
            final long j7 = j5;
            final C0FIX c0fix3 = c0fix2;
            final C0FJK c0fjk3 = c0fjk2;
            final long j8 = j4;
            final int i41 = i24;
            final boolean z3 = z2;
            final int i42 = i23;
            final int i43 = i20;
            final Function1<? super C391700FHh, Unit> function13 = function12;
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F5w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String str = text;
                    InterfaceC387190Ezy interfaceC387190Ezy4 = interfaceC387190Ezy3;
                    long j9 = j6;
                    C0FI8 c0fi84 = c0fi83;
                    C387540F1h c387540F1h4 = c387540F1h3;
                    long j10 = j7;
                    C0FIX c0fix4 = c0fix3;
                    C0FJK c0fjk4 = c0fjk3;
                    long j11 = j8;
                    int i44 = i41;
                    boolean z4 = z3;
                    int i45 = i42;
                    int i46 = i43;
                    Function1 function14 = function13;
                    int i47 = i4;
                    int i48 = i5;
                    int i49 = i6;
                    ((Integer) obj2).intValue();
                    C388600F5j.LIZ(str, interfaceC387190Ezy4, j9, c0fi84, c387540F1h4, j10, c0fix4, c0fjk4, j11, i44, z4, i45, i46, function14, (C0F5S) obj, C385010EwS.LIZ(i47 | 1), C385010EwS.LIZ(i48), i49);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
