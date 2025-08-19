package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604570rkS extends C0PWU {
    public final long LIZ;
    public final IImageModel LIZIZ;
    public final long LIZJ;
    public final IText LIZLLL;
    public final IImageModel LJ;
    public final long LJFF;
    public final IImageModel LJI;
    public final long LJII;
    public final IImageModel LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final IText LJIIL;
    public final IDressProfilePreviewConfig LJIILIIL;
    public final String LJIILJJIL;
    public final TextAlignType LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604570rkS)) {
            return false;
        }
        C1604570rkS c1604570rkS = (C1604570rkS) obj;
        return this.LIZ == c1604570rkS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1604570rkS.LIZIZ) && this.LIZJ == c1604570rkS.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1604570rkS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1604570rkS.LJ) && this.LJFF == c1604570rkS.LJFF && Intrinsics.areEqual(this.LJI, c1604570rkS.LJI) && this.LJII == c1604570rkS.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1604570rkS.LJIIIIZZ) && this.LJIIIZ == c1604570rkS.LJIIIZ && this.LJIIJ == c1604570rkS.LJIIJ && this.LJIIJJI == c1604570rkS.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1604570rkS.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1604570rkS.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1604570rkS.LJIILJJIL) && this.LJIILL == c1604570rkS.LJIILL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode = iImageModel == null ? 0 : iImageModel.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        IText iText = this.LIZLLL;
        int iHashCode2 = (i2 + (iText == null ? 0 : iText.hashCode())) * 31;
        IImageModel iImageModel2 = this.LJ;
        int iHashCode3 = iImageModel2 == null ? 0 : iImageModel2.hashCode();
        long j3 = this.LJFF;
        int i3 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        IImageModel iImageModel3 = this.LJI;
        int iHashCode4 = iImageModel3 == null ? 0 : iImageModel3.hashCode();
        long j4 = this.LJII;
        int i4 = (((i3 + iHashCode4) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        IImageModel iImageModel4 = this.LJIIIIZZ;
        int iHashCode5 = iImageModel4 == null ? 0 : iImageModel4.hashCode();
        long j5 = this.LJIIIZ;
        int i5 = (((i4 + iHashCode5) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIIJ;
        long j7 = this.LJIIJJI;
        int i6 = (((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) ((j7 >>> 32) ^ j7))) * 31;
        IText iText2 = this.LJIIL;
        int iHashCode6 = (i6 + (iText2 == null ? 0 : iText2.hashCode())) * 31;
        IDressProfilePreviewConfig iDressProfilePreviewConfig = this.LJIILIIL;
        int iHashCode7 = (iHashCode6 + (iDressProfilePreviewConfig == null ? 0 : iDressProfilePreviewConfig.hashCode())) * 31;
        String str = this.LJIILJJIL;
        return ((iHashCode7 + (str != null ? str.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "EnterEffectDress(type=" + this.LIZ + ", icon=" + this.LIZIZ + ", avatarPos=" + this.LIZJ + ", text=" + this.LIZLLL + ", textIcon=" + this.LJ + ", animAssetId=" + this.LJFF + ", textIconOverlay=" + this.LJI + ", centerAnimAssetId=" + this.LJII + ", dynamicImage=" + this.LJIIIIZZ + ", mp4AnimAssetId=" + this.LJIIIZ + ", alignment=" + this.LJIIJ + ", alignmentOffset=" + this.LJIIJJI + ", template=" + this.LJIIL + ", profilePreviewConfig=" + this.LJIILIIL + ", avatarBorderDressId=" + this.LJIILJJIL + ", textAlignType=" + this.LJIILL + ')';
    }

    public C1604570rkS(long j, IImageModel iImageModel, long j2, IText iText, IImageModel iImageModel2, long j3, IImageModel iImageModel3, long j4, IImageModel iImageModel4, long j5, long j6, long j7, IText iText2, IDressProfilePreviewConfig iDressProfilePreviewConfig, String str, TextAlignType textAlignType) {
        Intrinsics.checkNotNullParameter(textAlignType, "textAlignType");
        this.LIZ = j;
        this.LIZIZ = iImageModel;
        this.LIZJ = j2;
        this.LIZLLL = iText;
        this.LJ = iImageModel2;
        this.LJFF = j3;
        this.LJI = iImageModel3;
        this.LJII = j4;
        this.LJIIIIZZ = iImageModel4;
        this.LJIIIZ = j5;
        this.LJIIJ = j6;
        this.LJIIJJI = j7;
        this.LJIIL = iText2;
        this.LJIILIIL = iDressProfilePreviewConfig;
        this.LJIILJJIL = str;
        this.LJIILL = textAlignType;
    }
}
