package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.dress.config.ISurpriseGift;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17S4 extends C0PWU {
    public final String LIZ;
    public final IImageModel LIZIZ;
    public final IImageModel LIZJ;
    public final IImageModel LIZLLL;
    public final IImageModel LJ;
    public final IImageModel LJFF;
    public final IImageModel LJI;
    public final IImageModel LJII;
    public final IImageModel LJIIIIZZ;
    public final IImageModel LJIIIZ;
    public final IImageModel LJIIJ;
    public final IImageModel LJIIJJI;
    public final String LJIIL;
    public final Map<Long, ISurpriseGift> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17S4)) {
            return false;
        }
        C17S4 c17s4 = (C17S4) obj;
        return Intrinsics.areEqual(this.LIZ, c17s4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17s4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c17s4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c17s4.LIZLLL) && Intrinsics.areEqual(this.LJ, c17s4.LJ) && Intrinsics.areEqual(this.LJFF, c17s4.LJFF) && Intrinsics.areEqual(this.LJI, c17s4.LJI) && Intrinsics.areEqual(this.LJII, c17s4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c17s4.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c17s4.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c17s4.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c17s4.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c17s4.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c17s4.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        IImageModel iImageModel3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iImageModel3 == null ? 0 : iImageModel3.hashCode())) * 31;
        IImageModel iImageModel4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (iImageModel4 == null ? 0 : iImageModel4.hashCode())) * 31;
        IImageModel iImageModel5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (iImageModel5 == null ? 0 : iImageModel5.hashCode())) * 31;
        IImageModel iImageModel6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (iImageModel6 == null ? 0 : iImageModel6.hashCode())) * 31;
        IImageModel iImageModel7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (iImageModel7 == null ? 0 : iImageModel7.hashCode())) * 31;
        IImageModel iImageModel8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (iImageModel8 == null ? 0 : iImageModel8.hashCode())) * 31;
        IImageModel iImageModel9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (iImageModel9 == null ? 0 : iImageModel9.hashCode())) * 31;
        IImageModel iImageModel10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (iImageModel10 == null ? 0 : iImageModel10.hashCode())) * 31;
        IImageModel iImageModel11 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (iImageModel11 == null ? 0 : iImageModel11.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<Long, ISurpriseGift> map = this.LJIILIIL;
        return iHashCode13 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "RedPacketSkinDress(name=" + this.LIZ + ", shortTouchWaitingPng=" + this.LIZIZ + ", shortTouchEmptyHideWebp=" + this.LIZJ + ", shortTouchEmptyMoreWebp=" + this.LIZLLL + ", shortTouchEntryPng=" + this.LJ + ", topCover=" + this.LJFF + ", bottomCover=" + this.LJI + ", background=" + this.LJII + ", border=" + this.LJIIIIZZ + ", resultCard=" + this.LJIIIZ + ", countDownBackground=" + this.LJIIJ + ", blessIcon=" + this.LJIIJJI + ", blessWord=" + this.LJIIL + ", surpriseGift=" + this.LJIILIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17S4(String str, IImageModel iImageModel, IImageModel iImageModel2, IImageModel iImageModel3, IImageModel iImageModel4, IImageModel iImageModel5, IImageModel iImageModel6, IImageModel iImageModel7, IImageModel iImageModel8, IImageModel iImageModel9, IImageModel iImageModel10, IImageModel iImageModel11, String str2, Map<Long, ? extends ISurpriseGift> map) {
        this.LIZ = str;
        this.LIZIZ = iImageModel;
        this.LIZJ = iImageModel2;
        this.LIZLLL = iImageModel3;
        this.LJ = iImageModel4;
        this.LJFF = iImageModel5;
        this.LJI = iImageModel6;
        this.LJII = iImageModel7;
        this.LJIIIIZZ = iImageModel8;
        this.LJIIIZ = iImageModel9;
        this.LJIIJ = iImageModel10;
        this.LJIIJJI = iImageModel11;
        this.LJIIL = str2;
        this.LJIILIIL = map;
    }
}
