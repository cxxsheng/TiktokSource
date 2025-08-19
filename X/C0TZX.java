package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0TZX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZX {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C0TZZ LIZLLL;
    public final C0TZZ LJ;
    public final C0TZZ LJFF;
    public final C0TZZ LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TZX)) {
            return false;
        }
        C0TZX c0tzx = (C0TZX) obj;
        return this.LIZ == c0tzx.LIZ && this.LIZIZ == c0tzx.LIZIZ && this.LIZJ == c0tzx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0tzx.LIZLLL) && Intrinsics.areEqual(this.LJ, c0tzx.LJ) && Intrinsics.areEqual(this.LJFF, c0tzx.LJFF) && Intrinsics.areEqual(this.LJI, c0tzx.LJI) && this.LJII == c0tzx.LJII && this.LJIIIIZZ == c0tzx.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0tzx.LJIIIZ) && this.LJIIJ == c0tzx.LJIIJ && this.LJIIJJI == c0tzx.LJIIJJI && this.LJIIL == c0tzx.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIZ;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL;
    }

    public final String toString() {
        return StringsKt__IndentKt.trimIndent("\n            PublisherConfig:\n            - prePublishType:" + this.LIZ + "\n            - videoPreUploadEncryptMode:" + this.LIZIZ + "\n            - imagePreUploadEncryptMode:" + this.LIZJ + "\n            - pre_upload_images:" + this.LIZLLL + "\n            - normal_images:" + this.LJ + "\n            - pre_upload_videos:" + this.LJFF + "\n            - normal_videos:" + this.LJI + "\n            - isAllowVideoUploadingWhileCompile:" + this.LJII + "\n            - shouldUseNewUploadSdkFeature:" + this.LJIIIIZZ + "\n            - multiFilesParallelUploadCount:" + this.LJIIIZ + "\n            - multiFilesParallelUploadTimeout:" + this.LJIIJ + "\n            - autoClearCache:" + this.LJIIJJI + "\n            - autoClearCacheSpan:" + this.LJIIL + "\n        ");
    }

    public C0TZX(int i, int i2, C0TZZ preUploadImagesRange, C0TZZ normalUploadImagesRange, C0TZZ preUploadVideosRange, C0TZZ normalUploadVideosRange, Integer num, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(preUploadImagesRange, "preUploadImagesRange");
        Intrinsics.checkNotNullParameter(normalUploadImagesRange, "normalUploadImagesRange");
        Intrinsics.checkNotNullParameter(preUploadVideosRange, "preUploadVideosRange");
        Intrinsics.checkNotNullParameter(normalUploadVideosRange, "normalUploadVideosRange");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 2;
        this.LIZLLL = preUploadImagesRange;
        this.LJ = normalUploadImagesRange;
        this.LJFF = preUploadVideosRange;
        this.LJI = normalUploadVideosRange;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIIZ = num;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
        this.LJIIL = i5;
    }
}
