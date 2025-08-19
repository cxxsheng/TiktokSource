package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.IFlexImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956860atl extends C0PWU {
    public final long LIZ;
    public final long LIZIZ;
    public final IImageModel LIZJ;
    public final IImageModel LIZLLL;
    public final IImageModel LJ;
    public final IImageModel LJFF;
    public final IFlexImageModel LJI;
    public final IImageModel LJII;
    public final IFlexImageModel LJIIIIZZ;
    public final IImageModel LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C956860atl)) {
            return false;
        }
        C956860atl c956860atl = (C956860atl) obj;
        return this.LIZ == c956860atl.LIZ && this.LIZIZ == c956860atl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c956860atl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c956860atl.LIZLLL) && Intrinsics.areEqual(this.LJ, c956860atl.LJ) && Intrinsics.areEqual(this.LJFF, c956860atl.LJFF) && Intrinsics.areEqual(this.LJI, c956860atl.LJI) && Intrinsics.areEqual(this.LJII, c956860atl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c956860atl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c956860atl.LJIIIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode = (i2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        IImageModel iImageModel3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (iImageModel3 == null ? 0 : iImageModel3.hashCode())) * 31;
        IImageModel iImageModel4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (iImageModel4 == null ? 0 : iImageModel4.hashCode())) * 31;
        IFlexImageModel iFlexImageModel = this.LJI;
        int iHashCode5 = (iHashCode4 + (iFlexImageModel == null ? 0 : iFlexImageModel.hashCode())) * 31;
        IImageModel iImageModel5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (iImageModel5 == null ? 0 : iImageModel5.hashCode())) * 31;
        IFlexImageModel iFlexImageModel2 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (iFlexImageModel2 == null ? 0 : iFlexImageModel2.hashCode())) * 31;
        IImageModel iImageModel6 = this.LJIIIZ;
        return iHashCode7 + (iImageModel6 != null ? iImageModel6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileSkinDress(parallaxAssetId=");
        sb.append(this.LIZ);
        sb.append(", otherAssetId=");
        sb.append(this.LIZIZ);
        sb.append(", panelBgPng=");
        sb.append(this.LIZJ);
        sb.append(", panelEnterWebp=");
        sb.append(this.LIZLLL);
        sb.append(", panelLoopWebp=");
        sb.append(this.LJ);
        sb.append(", panelRightPng=");
        sb.append(this.LJFF);
        sb.append(", border9Png=");
        sb.append(this.LJI);
        sb.append(", borderPng=");
        sb.append(this.LJII);
        sb.append(", mainButton9Png=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mainButtonWebp=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C956860atl(long j, long j2, IImageModel iImageModel, IImageModel iImageModel2, IImageModel iImageModel3, IImageModel iImageModel4, IFlexImageModel iFlexImageModel, IImageModel iImageModel5, IFlexImageModel iFlexImageModel2, IImageModel iImageModel6) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = iImageModel;
        this.LIZLLL = iImageModel2;
        this.LJ = iImageModel3;
        this.LJFF = iImageModel4;
        this.LJI = iFlexImageModel;
        this.LJII = iImageModel5;
        this.LJIIIIZZ = iFlexImageModel2;
        this.LJIIIZ = iImageModel6;
    }
}
