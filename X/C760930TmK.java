package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760930TmK {
    public final Uri LIZ;
    public final String LIZIZ;
    public Uri LIZJ;
    public final Uri LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Uri LJI;
    public final Uri LJII;
    public final Uri LJIIIIZZ;
    public final Uri LJIIIZ;
    public final Uri LJIIJ;
    public Uri LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C760930TmK)) {
            return false;
        }
        C760930TmK c760930TmK = (C760930TmK) obj;
        return Intrinsics.areEqual(this.LIZ, c760930TmK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c760930TmK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c760930TmK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c760930TmK.LIZLLL) && this.LJ == c760930TmK.LJ && this.LJFF == c760930TmK.LJFF && Intrinsics.areEqual(this.LJI, c760930TmK.LJI) && Intrinsics.areEqual(this.LJII, c760930TmK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c760930TmK.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c760930TmK.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c760930TmK.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c760930TmK.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (uri2 == null ? 0 : uri2.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        Uri uri3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (uri3 == null ? 0 : uri3.hashCode())) * 31;
        Uri uri4 = this.LJII;
        int iHashCode6 = (iHashCode5 + (uri4 == null ? 0 : uri4.hashCode())) * 31;
        Uri uri5 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (uri5 == null ? 0 : uri5.hashCode())) * 31;
        Uri uri6 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (uri6 == null ? 0 : uri6.hashCode())) * 31;
        Uri uri7 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (uri7 == null ? 0 : uri7.hashCode())) * 31;
        Uri uri8 = this.LJIIJJI;
        return iHashCode9 + (uri8 != null ? uri8.hashCode() : 0);
    }

    public final String toString() {
        return "FileResultInfo(originResourceUri=" + this.LIZ + ", originOuterFilePath=" + this.LIZIZ + ", sandboxFileUri=" + this.LIZJ + ", sandboxRgbaBufferPath=" + this.LIZLLL + ", sandboxRgbaBufferWidth=" + this.LJ + ", sandboxRgbaBufferHeight=" + this.LJFF + ", sandboxResizedImageFileUri=" + this.LJI + ", sandboxImageBufferFileUri=" + this.LJII + ", sandboxVideoTranscodeFileUri=" + this.LJIIIIZZ + ", sandboxPreviewThumbnailFileUri=" + this.LJIIIZ + ", sandboxCutImageFileUri=" + this.LJIIJ + ", sandboxVideo2ImageFileUri=" + this.LJIIJJI + ')';
    }

    public C760930TmK(Uri originResourceUri) {
        Intrinsics.checkNotNullParameter(originResourceUri, "originResourceUri");
        this.LIZ = originResourceUri;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
