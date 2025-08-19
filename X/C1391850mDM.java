package X;

import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391850mDM {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final float LJFF;
    public final BeautyCategoryGender LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final boolean LJJIIJ;
    public final Function0<Boolean> LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final boolean LJJIIZI;

    public C1391850mDM(int i, boolean z, boolean z2, int i2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, Function0 function0, boolean z21, int i3, int i4) {
        boolean z22;
        boolean z23;
        float f;
        BeautyCategoryGender defaultGender;
        int i5;
        boolean z24;
        boolean z25 = z6;
        boolean z26 = z5;
        boolean z27 = z4;
        boolean z28 = z3;
        int i6 = i2;
        boolean z29 = z2;
        boolean z30 = z;
        AFLambdaS327S0000000_29 beautySwitchState = function0;
        boolean z31 = z20;
        boolean z32 = z19;
        boolean z33 = z18;
        boolean z34 = z17;
        boolean z35 = z16;
        boolean z36 = z15;
        boolean z37 = z14;
        boolean z38 = z13;
        boolean z39 = z12;
        boolean z40 = z11;
        boolean z41 = z10;
        boolean z42 = z21;
        boolean z43 = z9;
        boolean z44 = z8;
        boolean z45 = z7;
        int i7 = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        z30 = (i3 & 16) != 0 ? false : z30;
        if ((i3 & 32) != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        if ((i3 & 64) != 0) {
            f = 0.8f;
        } else {
            f = 0.0f;
        }
        if ((i3 & 128) != 0) {
            defaultGender = BeautyCategoryGender.FEMALE;
        } else {
            defaultGender = null;
        }
        if ((i3 & 256) != 0) {
            i5 = 3;
        } else {
            i5 = 0;
        }
        z29 = (i3 & 512) != 0 ? true : z29;
        i6 = (i3 & 1024) != 0 ? 2 : i6;
        z28 = (i3 & 2048) != 0 ? true : z28;
        z27 = (i3 & 4096) != 0 ? true : z27;
        z26 = (i3 & 8192) != 0 ? false : z26;
        z25 = (i3 & 16384) != 0 ? false : z25;
        z45 = (32768 & i3) != 0 ? false : z45;
        z44 = (65536 & i3) != 0 ? false : z44;
        z43 = (131072 & i3) != 0 ? false : z43;
        z41 = (262144 & i3) != 0 ? false : z41;
        z40 = (524288 & i3) != 0 ? false : z40;
        z39 = (1048576 & i3) != 0 ? true : z39;
        z38 = (2097152 & i3) != 0 ? false : z38;
        z37 = (4194304 & i3) != 0 ? false : z37;
        z36 = (8388608 & i3) != 0 ? false : z36;
        z35 = (16777216 & i3) != 0 ? false : z35;
        z34 = (33554432 & i3) != 0 ? false : z34;
        z33 = (134217728 & i3) != 0 ? false : z33;
        z32 = (268435456 & i3) != 0 ? true : z32;
        z31 = (536870912 & i3) != 0 ? false : z31;
        beautySwitchState = (1073741824 & i3) != 0 ? AFLambdaS327S0000000_29.get$arr$(237) : beautySwitchState;
        z42 = (i3 & Integer.MIN_VALUE) != 0 ? false : z42;
        if ((i4 & 1) != 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        Intrinsics.checkNotNullParameter(defaultGender, "defaultGender");
        Intrinsics.checkNotNullParameter(beautySwitchState, "beautySwitchState");
        this.LIZ = i7;
        this.LIZIZ = 0;
        this.LIZJ = z22;
        this.LIZLLL = z30;
        this.LJ = z23;
        this.LJFF = f;
        this.LJI = defaultGender;
        this.LJII = i5;
        this.LJIIIIZZ = z29;
        this.LJIIIZ = i6;
        this.LJIIJ = z28;
        this.LJIIJJI = z27;
        this.LJIIL = z26;
        this.LJIILIIL = z25;
        this.LJIILJJIL = z45;
        this.LJIILL = z44;
        this.LJIILLIIL = z43;
        this.LJIIZILJ = z41;
        this.LJIJ = z40;
        this.LJIJI = z39;
        this.LJIJJ = z38;
        this.LJIJJLI = z37;
        this.LJIL = z36;
        this.LJJ = z35;
        this.LJJI = z34;
        this.LJJIFFI = false;
        this.LJJII = z33;
        this.LJJIII = z32;
        this.LJJIIJ = z31;
        this.LJJIIJZLJL = beautySwitchState;
        this.LJJIIZ = z42;
        this.LJJIIZI = z24;
    }
}
