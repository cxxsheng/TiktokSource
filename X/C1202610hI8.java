package X;

import com.ss.android.ugc.aweme.search.ai.data.DeepThinkNetworkMode;
import com.ss.android.ugc.aweme.search.ai.data.DeepThinkSelectedMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202610hI8 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1202610hI8)) {
            return false;
        }
        C1202610hI8 c1202610hI8 = (C1202610hI8) obj;
        return this.LIZ == c1202610hI8.LIZ && this.LIZIZ == c1202610hI8.LIZIZ && this.LIZJ == c1202610hI8.LIZJ && this.LIZLLL == c1202610hI8.LIZLLL && this.LJ == c1202610hI8.LJ && Intrinsics.areEqual(this.LJFF, c1202610hI8.LJFF) && this.LJI == c1202610hI8.LJI && this.LJII == c1202610hI8.LJII && this.LJIIIIZZ == c1202610hI8.LJIIIIZZ && this.LJIIIZ == c1202610hI8.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1202610hI8.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1202610hI8.LJIIJJI) && this.LJIIL == c1202610hI8.LJIIL && this.LJIILIIL == c1202610hI8.LJIILIIL && this.LJIILJJIL == c1202610hI8.LJIILJJIL && this.LJIILL == c1202610hI8.LJIILL && this.LJIILLIIL == c1202610hI8.LJIILLIIL;
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return ((((((((((((((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "EnterConfig(skipLogin=" + this.LIZ + ", transitionType=" + this.LIZIZ + ", style=" + this.LIZJ + ", strategyMode=" + this.LIZLLL + ", enableShareElementAnim=" + this.LJ + ", transitionName=" + this.LJFF + ", forceSmoothScroll=" + this.LJI + ", inputMode=" + this.LJII + ", autoOpenKeyboard=" + this.LJIIIIZZ + ", toastInputFailed=" + this.LJIIIZ + ", paralinguistic=" + this.LJIIJ + ", voiceGuide=" + this.LJIIJJI + ", voiceGuideFlashTime=" + this.LJIIL + ", deepThinkSelected=" + this.LJIILIIL + ", deepThinkMode=" + this.LJIILJJIL + ", sevenSplitVerticalSlideBack=" + this.LJIILL + ", sevenSplitQueryHideImage=" + this.LJIILLIIL + ')';
    }

    public C1202610hI8() {
        this(false, 0, 0, 0, false, null, false, -1, false, false, "", "", 0, DeepThinkSelectedMode.LOCAL.getValue(), DeepThinkNetworkMode.LOCAL.getValue(), 0, 0);
    }

    public C1202610hI8(boolean z, int i, int i2, int i3, boolean z2, String str, boolean z3, int i4, boolean z4, boolean z5, String paralinguistic, String voiceGuide, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(paralinguistic, "paralinguistic");
        Intrinsics.checkNotNullParameter(voiceGuide, "voiceGuide");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = z2;
        this.LJFF = str;
        this.LJI = z3;
        this.LJII = i4;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = z5;
        this.LJIIJ = paralinguistic;
        this.LJIIJJI = voiceGuide;
        this.LJIIL = i5;
        this.LJIILIIL = i6;
        this.LJIILJJIL = i7;
        this.LJIILL = i8;
        this.LJIILLIIL = i9;
    }
}
