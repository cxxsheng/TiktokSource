package com.bytedance.android.gamecp.base.gamedetail;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NewBottomDetailDownloadViewStyle {
    public final Drawable LIZ;
    public final IUniversalBtnConfig LIZIZ;
    public final IUniversalBtnConfig LIZJ;
    public final IUniversalBtnConfig LIZLLL;
    public final IUniversalBtnConfig LJ;
    public final IUniversalBtnConfig LJFF;
    public final IUniversalBtnConfig LJI;
    public final IUniversalBtnConfig LJII;
    public final IUniversalBtnConfig LJIIIIZZ;
    public final IUniversalBtnConfig LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewBottomDetailDownloadViewStyle)) {
            return false;
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = (NewBottomDetailDownloadViewStyle) obj;
        return Intrinsics.areEqual(this.LIZ, newBottomDetailDownloadViewStyle.LIZ) && Intrinsics.areEqual(this.LIZIZ, newBottomDetailDownloadViewStyle.LIZIZ) && Intrinsics.areEqual(this.LIZJ, newBottomDetailDownloadViewStyle.LIZJ) && Intrinsics.areEqual(this.LIZLLL, newBottomDetailDownloadViewStyle.LIZLLL) && Intrinsics.areEqual(this.LJ, newBottomDetailDownloadViewStyle.LJ) && Intrinsics.areEqual(this.LJFF, newBottomDetailDownloadViewStyle.LJFF) && Intrinsics.areEqual(this.LJI, newBottomDetailDownloadViewStyle.LJI) && Intrinsics.areEqual(this.LJII, newBottomDetailDownloadViewStyle.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, newBottomDetailDownloadViewStyle.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, newBottomDetailDownloadViewStyle.LJIIIZ) && this.LJIIJ == newBottomDetailDownloadViewStyle.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IUniversalBtnConfig iUniversalBtnConfig = this.LIZJ;
        int iHashCode2 = (iHashCode + (iUniversalBtnConfig == null ? 0 : iUniversalBtnConfig.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (iUniversalBtnConfig2 == null ? 0 : iUniversalBtnConfig2.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (iUniversalBtnConfig3 == null ? 0 : iUniversalBtnConfig3.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (iUniversalBtnConfig4 == null ? 0 : iUniversalBtnConfig4.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (iUniversalBtnConfig5 == null ? 0 : iUniversalBtnConfig5.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (iUniversalBtnConfig6 == null ? 0 : iUniversalBtnConfig6.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig7 = this.LJIIIIZZ;
        return ((((iHashCode7 + (iUniversalBtnConfig7 != null ? iUniversalBtnConfig7.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "NewBottomDetailDownloadViewStyle(progressDrawable=" + this.LIZ + ", supportStyle=" + this.LIZIZ + ", downloadingStyle=" + this.LIZJ + ", pauseStyle=" + this.LIZLLL + ", installStyle=" + this.LJ + ", openStyle=" + this.LJFF + ", updateStyle=" + this.LJI + ", retryStyle=" + this.LJII + ", waitWifiStyle=" + this.LJIIIIZZ + ", unSupportStyle=" + this.LJIIIZ + ", isBetaDownload=" + this.LJIIJ + ')';
    }

    public final Drawable getProgressDrawable() {
        return this.LIZ;
    }

    public NewBottomDetailDownloadViewStyle(Drawable progressDrawable, UniversalBtnConfig supportStyle, UniversalBtnConfig universalBtnConfig, UniversalBtnConfig universalBtnConfig2, UniversalBtnConfig universalBtnConfig3, UniversalBtnConfig universalBtnConfig4, UniversalBtnConfig universalBtnConfig5, UniversalBtnConfig universalBtnConfig6, UniversalBtnConfig universalBtnConfig7, UniversalBtnConfig unSupportStyle, boolean z, int i) {
        universalBtnConfig = (i & 4) != 0 ? null : universalBtnConfig;
        universalBtnConfig2 = (i & 8) != 0 ? null : universalBtnConfig2;
        universalBtnConfig3 = (i & 16) != 0 ? null : universalBtnConfig3;
        universalBtnConfig4 = (i & 32) != 0 ? null : universalBtnConfig4;
        universalBtnConfig5 = (i & 64) != 0 ? null : universalBtnConfig5;
        universalBtnConfig6 = (i & 128) != 0 ? null : universalBtnConfig6;
        universalBtnConfig7 = (i & 256) != 0 ? null : universalBtnConfig7;
        z = (i & 1024) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(progressDrawable, "progressDrawable");
        Intrinsics.checkNotNullParameter(supportStyle, "supportStyle");
        Intrinsics.checkNotNullParameter(unSupportStyle, "unSupportStyle");
        this.LIZ = progressDrawable;
        this.LIZIZ = supportStyle;
        this.LIZJ = universalBtnConfig;
        this.LIZLLL = universalBtnConfig2;
        this.LJ = universalBtnConfig3;
        this.LJFF = universalBtnConfig4;
        this.LJI = universalBtnConfig5;
        this.LJII = universalBtnConfig6;
        this.LJIIIIZZ = universalBtnConfig7;
        this.LJIIIZ = unSupportStyle;
        this.LJIIJ = z;
    }
}
