package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756170Tee {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final AbstractC677400Qat LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public C756170Tee() {
        this(null, null, false, 0, 0, 0, 0, null, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C756170Tee)) {
            return false;
        }
        C756170Tee c756170Tee = (C756170Tee) obj;
        return Intrinsics.areEqual(this.LIZ, c756170Tee.LIZ) && Intrinsics.areEqual(this.LIZIZ, c756170Tee.LIZIZ) && this.LIZJ == c756170Tee.LIZJ && Intrinsics.areEqual(this.LIZLLL, c756170Tee.LIZLLL) && this.LJ == c756170Tee.LJ && this.LJFF == c756170Tee.LJFF && this.LJI == c756170Tee.LJI && this.LJII == c756170Tee.LJII && this.LJIIIIZZ == c756170Tee.LJIIIIZZ && this.LJIIIZ == c756170Tee.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c756170Tee.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c756170Tee.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c756170Tee.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str = this.LJIIL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PixelMaterialData(originPath=" + this.LIZ + ", fileUrl=" + this.LIZIZ + ", needPrepare=" + this.LIZJ + ", prepareFilePath=" + this.LIZLLL + ", originWidth=" + this.LJ + ", originHeight=" + this.LJFF + ", duration=" + this.LJI + ", startTime=" + this.LJII + ", endTime=" + this.LJIIIIZZ + ", rotateDegree=" + this.LJIIIZ + ", type=" + this.LJIIJ + ", originAbsolutePath=" + this.LJIIJJI + ", assetId=" + this.LJIIL + ')';
    }

    public C756170Tee(String originPath, String fileUrl, boolean z, int i, int i2, int i3, int i4, AbstractC677400Qat abstractC677400Qat, String str, String str2, int i5) {
        String prepareFilePath;
        int i6;
        int i7 = i3;
        int i8 = i4;
        AbstractC677400Qat type = abstractC677400Qat;
        originPath = (i5 & 1) != 0 ? "" : originPath;
        fileUrl = (i5 & 2) != 0 ? "" : fileUrl;
        z = (i5 & 4) != 0 ? false : z;
        if ((i5 & 8) != 0) {
            prepareFilePath = "";
        } else {
            prepareFilePath = null;
        }
        i = (i5 & 16) != 0 ? -1 : i;
        int i9 = (i5 & 32) == 0 ? i2 : -1;
        i7 = (i5 & 64) != 0 ? 0 : i7;
        if ((i5 & 256) != 0) {
            i6 = i7;
        } else {
            i6 = 0;
        }
        i8 = (i5 & 512) != 0 ? 0 : i8;
        type = (i5 & 1024) != 0 ? new AbstractC677400Qat() { // from class: X.0Qau
        } : type;
        String originAbsolutePath = (i5 & 2048) == 0 ? str : "";
        String str3 = (i5 & 4096) == 0 ? str2 : null;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(prepareFilePath, "prepareFilePath");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(originAbsolutePath, "originAbsolutePath");
        this.LIZ = originPath;
        this.LIZIZ = fileUrl;
        this.LIZJ = z;
        this.LIZLLL = prepareFilePath;
        this.LJ = i;
        this.LJFF = i9;
        this.LJI = i7;
        this.LJII = 0;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i8;
        this.LJIIJ = type;
        this.LJIIJJI = originAbsolutePath;
        this.LJIIL = str3;
    }
}
