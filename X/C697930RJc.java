package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697930RJc extends C0RJY {
    public final Bitmap.CompressFormat LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final Ratio LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C697930RJc)) {
            return false;
        }
        C697930RJc c697930RJc = (C697930RJc) obj;
        return this.LIZIZ == c697930RJc.LIZIZ && this.LIZJ == c697930RJc.LIZJ && this.LIZLLL == c697930RJc.LIZLLL && this.LJ == c697930RJc.LJ && Intrinsics.areEqual(this.LJFF, c697930RJc.LJFF) && Intrinsics.areEqual(this.LJI, c697930RJc.LJI) && Intrinsics.areEqual(this.LJII, c697930RJc.LJII) && this.LJIIIIZZ == c697930RJc.LJIIIIZZ && this.LJIIIZ == c697930RJc.LJIIIZ && this.LJIIJ == c697930RJc.LJIIJ && this.LJIIJJI == c697930RJc.LJIIJJI && this.LJIIL == c697930RJc.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((this.LIZIZ.hashCode() * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        Ratio ratio = this.LJIIL;
        return iHashCode + (ratio == null ? 0 : ratio.hashCode());
    }

    public final String toString() {
        return "ShootPhotoParams(bitmapFormat=" + this.LIZIZ + ", shootWidth=" + this.LIZJ + ", shootHeight=" + this.LIZLLL + ", shouldDelay=" + this.LJ + ", scene=" + this.LJFF + ", effectFramePath=" + this.LJI + ", originFramePath=" + this.LJII + ", isNeedTakeExtraNoEffectPhoto=" + this.LJIIIIZZ + ", isTakePhotoHD=" + this.LJIIIZ + ", dontResize=" + this.LJIIJ + ", useSyncCapture=" + this.LJIIJJI + ", ratio=" + this.LJIIL + ')';
    }

    @Override // X.C0RJY
    public final Ratio LIZ() {
        return this.LJIIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C697930RJc(Bitmap.CompressFormat bitmapFormat, int i, int i2, boolean z, String scene, String effectFramePath, String originFramePath, boolean z2, Ratio ratio) {
        super(null);
        Intrinsics.checkNotNullParameter(bitmapFormat, "bitmapFormat");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(effectFramePath, "effectFramePath");
        Intrinsics.checkNotNullParameter(originFramePath, "originFramePath");
        this.LIZIZ = bitmapFormat;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = scene;
        this.LJI = effectFramePath;
        this.LJII = originFramePath;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = ratio;
    }
}
