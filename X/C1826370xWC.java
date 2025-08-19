package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826370xWC {
    public final int LIZ;
    public final int LIZIZ;
    public final C680010Qf6 LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final long LJIIIZ;
    public final boolean LJIIJ;
    public final C1826360xWB LJIIJJI;
    public final C1825290xUS LJIIL;
    public final C1818720xJr LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final float LJIJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1826370xWC() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        this(0, objArr, null, objArr2, objArr3, objArr4, objArr5, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr6, objArr7, 0.0f, 1048575);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1826370xWC)) {
            return false;
        }
        C1826370xWC c1826370xWC = (C1826370xWC) obj;
        return this.LIZ == c1826370xWC.LIZ && this.LIZIZ == c1826370xWC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1826370xWC.LIZJ) && this.LIZLLL == c1826370xWC.LIZLLL && this.LJ == c1826370xWC.LJ && this.LJFF == c1826370xWC.LJFF && this.LJI == c1826370xWC.LJI && this.LJII == c1826370xWC.LJII && this.LJIIIIZZ == c1826370xWC.LJIIIIZZ && this.LJIIIZ == c1826370xWC.LJIIIZ && this.LJIIJ == c1826370xWC.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1826370xWC.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1826370xWC.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1826370xWC.LJIILIIL) && this.LJIILJJIL == c1826370xWC.LJIILJJIL && this.LJIILL == c1826370xWC.LJIILL && this.LJIILLIIL == c1826370xWC.LJIILLIIL && this.LJIIZILJ == c1826370xWC.LJIIZILJ && this.LJIJ == c1826370xWC.LJIJ && Float.compare(this.LJIJI, c1826370xWC.LJIJI) == 0;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C680010Qf6 c680010Qf6 = this.LIZJ;
        int iHashCode = (((((((((((i + (c680010Qf6 == null ? 0 : c680010Qf6.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31;
        int i2 = this.LJIIIIZZ ? 1231 : 1237;
        long j = this.LJIIIZ;
        return ((((((((((((((((((((((iHashCode + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIJI);
    }

    public final String toString() {
        return "StickerViewConfigure(tabBackgroundDrawableRes=" + this.LIZ + ", panelBackgroundDrawableRes=" + this.LIZIZ + ", reverseCameraConfigure=" + this.LIZJ + ", tagLayoutTopMargin=" + this.LIZLLL + ", stickerViewHeight=" + this.LJ + ", favoriteTintColor=" + this.LJFF + ", favoriteIconUnite=" + this.LJI + ", searchEffectType=" + this.LJII + ", isLockStickerEnable=" + this.LJIIIIZZ + ", stickerTransitionStartDuration=" + this.LJIIIZ + ", isTabModeRelatedToTabCount=" + this.LJIIJ + ", stickerContentViewConfig=" + this.LJIIJJI + ", stickerListViewConfigure=" + this.LJIIL + ", xrStickerViewConfigueUseByXr=" + this.LJIILIIL + ", enableText=" + this.LJIILJJIL + ", isTextMarquee=" + this.LJIILL + ", propSearchOptimized=" + this.LJIILLIIL + ", useEnhancedTabFeature=" + this.LJIIZILJ + ", cameraSpecification=" + this.LJIJ + ", tabBottomIndicatorCornerRadius=" + this.LJIJI + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1826370xWC(int i, int i2, C680010Qf6 c680010Qf6, int i3, int i4, boolean z, int i5, long j, C1826360xWB c1826360xWB, C1825290xUS c1825290xUS, boolean z2, boolean z3, float f, int i6) {
        boolean z4;
        float f2 = f;
        boolean z5 = z3;
        C1825290xUS c1825290xUS2 = c1825290xUS;
        long j2 = j;
        int i7 = i5;
        boolean z6 = z;
        C1826360xWB c1826360xWB2 = c1826360xWB;
        int i8 = i4;
        int i9 = i3;
        C680010Qf6 c680010Qf62 = c680010Qf6;
        int i10 = i2;
        boolean z7 = z2;
        int i11 = (i6 & 1) != 0 ? 0 : i;
        i10 = (i6 & 2) != 0 ? 0 : i10;
        c680010Qf62 = (i6 & 4) != 0 ? null : c680010Qf62;
        i9 = (i6 & 16) != 0 ? 0 : i9;
        i8 = (i6 & 32) != 0 ? -1 : i8;
        z6 = (i6 & 64) != 0 ? false : z6;
        i7 = (i6 & 128) != 0 ? 0 : i7;
        j2 = (i6 & 512) != 0 ? 490L : j2;
        if ((i6 & 1024) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this(i11, i10, c680010Qf62, 0, i9, i8, z6, i7, false, j2, z4, (i6 & 2048) != 0 ? new C1826360xWB(null, null, 0, 0, 0, null, null, 0.0f, 0.0f, false, false, UserPublishActiveness.INVALID_VALUE) : c1826360xWB2, (i6 & 4096) != 0 ? new C1825290xUS(0, null, false, 16383) : c1825290xUS2, (i6 & 8192) != 0 ? new C1818720xJr(0) : null, false, false, (65536 & i6) != 0 ? false : z7, false, (262144 & i6) != 0 ? false : z5, (i6 & 524288) != 0 ? 0.0f : f2);
    }

    public C1826370xWC(int i, int i2, C680010Qf6 c680010Qf6, int i3, int i4, int i5, boolean z, int i6, boolean z2, long j, boolean z3, C1826360xWB stickerContentViewConfig, C1825290xUS stickerListViewConfigure, C1818720xJr xrStickerViewConfigueUseByXr, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, float f) {
        Intrinsics.checkNotNullParameter(stickerContentViewConfig, "stickerContentViewConfig");
        Intrinsics.checkNotNullParameter(stickerListViewConfigure, "stickerListViewConfigure");
        Intrinsics.checkNotNullParameter(xrStickerViewConfigueUseByXr, "xrStickerViewConfigueUseByXr");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c680010Qf6;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = z;
        this.LJII = i6;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = j;
        this.LJIIJ = z3;
        this.LJIIJJI = stickerContentViewConfig;
        this.LJIIL = stickerListViewConfigure;
        this.LJIILIIL = xrStickerViewConfigueUseByXr;
        this.LJIILJJIL = z4;
        this.LJIILL = z5;
        this.LJIILLIIL = z6;
        this.LJIIZILJ = z7;
        this.LJIJ = z8;
        this.LJIJI = f;
    }
}
