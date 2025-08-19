package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825290xUS {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final Function1<? super ViewGroup, ? extends View> LIZLLL;
    public final Function1<? super ViewGroup, ? extends View> LJ;
    public final Function1<? super ViewGroup, ? extends View> LJFF;
    public final Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> LJI;
    public final C1827240xXb LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function1<? super ViewGroup, ? extends View> LJIIJ;
    public final Function1<? super ViewGroup, ? extends View> LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;

    public C1825290xUS() {
        this(0, null, false, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825290xUS)) {
            return false;
        }
        C1825290xUS c1825290xUS = (C1825290xUS) obj;
        return this.LIZ == c1825290xUS.LIZ && this.LIZIZ == c1825290xUS.LIZIZ && Float.compare(this.LIZJ, c1825290xUS.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c1825290xUS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1825290xUS.LJ) && Intrinsics.areEqual(this.LJFF, c1825290xUS.LJFF) && Intrinsics.areEqual(this.LJI, c1825290xUS.LJI) && Intrinsics.areEqual(this.LJII, c1825290xUS.LJII) && this.LJIIIIZZ == c1825290xUS.LJIIIIZZ && this.LJIIIZ == c1825290xUS.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1825290xUS.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1825290xUS.LJIIJJI) && this.LJIIL == c1825290xUS.LJIIL && this.LJIILIIL == c1825290xUS.LJIILIIL;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        Function1<? super ViewGroup, ? extends View> function1 = this.LIZLLL;
        int iHashCode = (iFloatToIntBits + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<? super ViewGroup, ? extends View> function12 = this.LJ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<? super ViewGroup, ? extends View> function13 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> function14 = this.LJI;
        int iHashCode4 = (((((((iHashCode3 + (function14 == null ? 0 : function14.hashCode())) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Function1<? super ViewGroup, ? extends View> function15 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (function15 == null ? 0 : function15.hashCode())) * 31;
        Function1<? super ViewGroup, ? extends View> function16 = this.LJIIJJI;
        return ((((iHashCode5 + (function16 != null ? function16.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "StickerListViewConfigure(spanCount=" + this.LIZ + ", viewCacheSize=" + this.LIZIZ + ", flingSpeedRatio=" + this.LIZJ + ", loadingView=" + this.LIZLLL + ", emptyView=" + this.LJ + ", favoriteEmptyView=" + this.LJFF + ", errorRetryView=" + this.LJI + ", stickerViewHolderConfigure=" + this.LJII + ", lazyRenderStickerData=" + this.LJIIIIZZ + ", stopImageLoadWhenScroll=" + this.LJIIIZ + ", headerViewProvider=" + this.LJIIJ + ", footerViewProvider=" + this.LJIIJJI + ", disableSpanConfig=" + this.LJIIL + ", filterBusiness=" + this.LJIILIIL + ')';
    }

    public C1825290xUS(int i, C1827240xXb c1827240xXb, boolean z, int i2) {
        float f;
        boolean z2;
        boolean z3 = z;
        C1827240xXb stickerViewHolderConfigure = c1827240xXb;
        int i3 = (i2 & 1) != 0 ? 5 : i;
        int i4 = (i2 & 2) == 0 ? 0 : 5;
        if ((i2 & 4) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        stickerViewHolderConfigure = (i2 & 128) != 0 ? new C1827240xXb(0, 0.0f, 0.0f, 0, 0.0f, 0.0f, false, false, 0.0f, 0, 0, 0, 0, 0, 0, false, 0.0f, false, 0, 0, false, false, false, 0, null, false, null, false, false, false, null, -1, 4194303) : stickerViewHolderConfigure;
        if ((i2 & 512) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z3 = (i2 & 8192) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(stickerViewHolderConfigure, "stickerViewHolderConfigure");
        this.LIZ = i3;
        this.LIZIZ = i4;
        this.LIZJ = f;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = stickerViewHolderConfigure;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z2;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LJIILIIL = z3;
    }
}
