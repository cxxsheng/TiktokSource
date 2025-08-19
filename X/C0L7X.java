package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7X {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L7X)) {
            return false;
        }
        C0L7X c0l7x = (C0L7X) obj;
        return Intrinsics.areEqual(this.LIZ, c0l7x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l7x.LIZIZ) && this.LIZJ == c0l7x.LIZJ && this.LIZLLL == c0l7x.LIZLLL && Intrinsics.areEqual(this.LJ, c0l7x.LJ) && Intrinsics.areEqual(this.LJFF, c0l7x.LJFF) && Intrinsics.areEqual(this.LJI, c0l7x.LJI) && Intrinsics.areEqual(this.LJII, c0l7x.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0l7x.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0l7x.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0l7x.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Integer num = this.LJII;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return ((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "AvatarVideoComposerData(originAvatarUri=" + this.LIZ + ", originAvatarPath=" + this.LIZIZ + ", avatarFromShoot=" + this.LIZJ + ", useCover=" + this.LIZLLL + ", imageWithBorderPath=" + this.LJ + ", transparentImagePath=" + this.LJFF + ", backgroundPath=" + this.LJI + ", baseColor=" + this.LJII + ", complementaryColor=" + this.LJIIIIZZ + ", leftEffectId=" + this.LJIIIZ + ", rightEffectId=" + this.LJIIJ + ')';
    }

    public C0L7X(String str, String originAvatarPath, boolean z, boolean z2, String imageWithBorderPath, String transparentImagePath, String backgroundPath, Integer num, Integer num2, String leftEffectId, String rightEffectId) {
        Intrinsics.checkNotNullParameter(originAvatarPath, "originAvatarPath");
        Intrinsics.checkNotNullParameter(imageWithBorderPath, "imageWithBorderPath");
        Intrinsics.checkNotNullParameter(transparentImagePath, "transparentImagePath");
        Intrinsics.checkNotNullParameter(backgroundPath, "backgroundPath");
        Intrinsics.checkNotNullParameter(leftEffectId, "leftEffectId");
        Intrinsics.checkNotNullParameter(rightEffectId, "rightEffectId");
        this.LIZ = str;
        this.LIZIZ = originAvatarPath;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = imageWithBorderPath;
        this.LJFF = transparentImagePath;
        this.LJI = backgroundPath;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = leftEffectId;
        this.LJIIJ = rightEffectId;
    }
}
