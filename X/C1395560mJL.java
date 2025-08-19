package X;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar.ActionBarStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395560mJL {
    public final ActionBarStyle LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1395560mJL)) {
            return false;
        }
        C1395560mJL c1395560mJL = (C1395560mJL) obj;
        return this.LIZ == c1395560mJL.LIZ && this.LIZIZ == c1395560mJL.LIZIZ && this.LIZJ == c1395560mJL.LIZJ && this.LIZLLL == c1395560mJL.LIZLLL && Intrinsics.areEqual(this.LJ, c1395560mJL.LJ) && this.LJFF == c1395560mJL.LJFF && this.LJI == c1395560mJL.LJI && this.LJII == c1395560mJL.LJII && this.LJIIIIZZ == c1395560mJL.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1395560mJL.LJIIIZ) && this.LJIIJ == c1395560mJL.LJIIJ && this.LJIIJJI == c1395560mJL.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIIZ;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ActionBarStates(actionBarStyle=" + this.LIZ + ", showCancelPublishBtn=" + this.LIZIZ + ", showPublishPreviewBtn=" + this.LIZJ + ", showPublishPreviewV2Btn=" + this.LIZLLL + ", backBtnDesc=" + this.LJ + ", removeBackground=" + this.LJFF + ", isKeyboardShow=" + this.LJI + ", isEditorExpand=" + this.LJII + ", hidePublishBtn=" + this.LJIIIIZZ + ", customEditingStyle=" + this.LJIIIZ + ", isFriendsPermissionBtn=" + this.LJIIJ + ", isCloseFriendsPermissionBtn=" + this.LJIIJJI + ')';
    }

    public static C1395560mJL LIZ(C1395560mJL c1395560mJL, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        ActionBarStyle actionBarStyle;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        boolean z8;
        boolean z9;
        boolean z10 = z4;
        boolean z11 = z2;
        boolean z12 = z3;
        boolean z13 = z;
        String str2 = null;
        if ((i & 1) != 0) {
            actionBarStyle = c1395560mJL.LIZ;
        } else {
            actionBarStyle = null;
        }
        if ((i & 2) != 0) {
            z5 = c1395560mJL.LIZIZ;
        } else {
            z5 = false;
        }
        if ((i & 4) != 0) {
            z6 = c1395560mJL.LIZJ;
        } else {
            z6 = false;
        }
        if ((i & 8) != 0) {
            z7 = c1395560mJL.LIZLLL;
        } else {
            z7 = false;
        }
        if ((i & 16) != 0) {
            str = c1395560mJL.LJ;
        } else {
            str = null;
        }
        if ((i & 32) != 0) {
            z8 = c1395560mJL.LJFF;
        } else {
            z8 = false;
        }
        if ((i & 64) != 0) {
            z13 = c1395560mJL.LJI;
        }
        if ((i & 128) != 0) {
            z11 = c1395560mJL.LJII;
        }
        if ((i & 256) != 0) {
            z9 = c1395560mJL.LJIIIIZZ;
        } else {
            z9 = false;
        }
        if ((i & 512) != 0) {
            str2 = c1395560mJL.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z12 = c1395560mJL.LJIIJ;
        }
        if ((i & 2048) != 0) {
            z10 = c1395560mJL.LJIIJJI;
        }
        c1395560mJL.getClass();
        Intrinsics.checkNotNullParameter(actionBarStyle, "actionBarStyle");
        return new C1395560mJL(actionBarStyle, z5, z6, z7, str, z8, z13, z11, z9, str2, z12, z10);
    }

    public C1395560mJL(ActionBarStyle actionBarStyle, boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, boolean z6, boolean z7, String str2, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(actionBarStyle, "actionBarStyle");
        this.LIZ = actionBarStyle;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = str;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = str2;
        this.LJIIJ = z8;
        this.LJIIJJI = z9;
    }
}
