package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777350wF8 {
    public int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public long LJ;
    public C1777180wEr LJFF;
    public String LJI;
    public final C1777420wFF LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public float LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final boolean LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;

    public C1777350wF8() {
        this(null, null, 8388607);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777350wF8)) {
            return false;
        }
        C1777350wF8 c1777350wF8 = (C1777350wF8) obj;
        return this.LIZ == c1777350wF8.LIZ && Intrinsics.areEqual(this.LIZIZ, c1777350wF8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1777350wF8.LIZJ) && this.LIZLLL == c1777350wF8.LIZLLL && this.LJ == c1777350wF8.LJ && Intrinsics.areEqual(this.LJFF, c1777350wF8.LJFF) && Intrinsics.areEqual(this.LJI, c1777350wF8.LJI) && Intrinsics.areEqual(this.LJII, c1777350wF8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1777350wF8.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1777350wF8.LJIIIZ) && Float.compare(this.LJIIJ, c1777350wF8.LJIIJ) == 0 && Intrinsics.areEqual(this.LJIIJJI, c1777350wF8.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1777350wF8.LJIIL) && this.LJIILIIL == c1777350wF8.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1777350wF8.LJIILJJIL) && this.LJIILL == c1777350wF8.LJIILL && this.LJIILLIIL == c1777350wF8.LJIILLIIL && this.LJIIZILJ == c1777350wF8.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1777350wF8.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1777350wF8.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1777350wF8.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1777350wF8.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1777350wF8.LJIL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int iHashCode2 = (((((((((((((((((((((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31;
        String str = this.LJIJ;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIJI.hashCode()) * 31) + this.LJIJJ.hashCode()) * 31;
        String str2 = this.LJIJJLI;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIL;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "CProject(editType=" + this.LIZ + ", id=" + this.LIZIZ + ", name=" + this.LIZJ + ", taskId=" + this.LIZLLL + ", updateTime=" + this.LJ + ", canvasLayoutParams=" + this.LJFF + ", cropLayerId=" + this.LJI + ", cropLayerEditParams=" + this.LJII + ", originPath=" + this.LJIIIIZZ + ", oriCompressPath=" + this.LJIIIZ + ", compressRatio=" + this.LJIIJ + ", beautyPath=" + this.LJIIJJI + ", beautyCompressPath=" + this.LJIIL + ", isUseBeauty=" + this.LJIILIIL + ", filterId=" + this.LJIILJJIL + ", filterValue=" + this.LJIILL + ", filterFirstVisiblePosition=" + this.LJIILLIIL + ", filterFirstVisibleOffset=" + this.LJIIZILJ + ", filterFirstVisibleItemCId=" + this.LJIJ + ", filterPath=" + this.LJIJI + ", textLayerId=" + this.LJIJJ + ", lastModelId=" + this.LJIJJLI + ", lastModelName=" + this.LJIL + ')';
    }

    public C1777350wF8(String str, String str2, int i) {
        C1777180wEr canvasLayoutParams;
        String cropLayerId;
        C1777420wFF cropLayerEditParams;
        String originPath;
        String oriCompressPath;
        float f;
        String beautyPath;
        String beautyCompressPath;
        String filterId;
        int i2;
        String str3;
        String filterPath;
        String name = str2;
        String id = str;
        id = (i & 2) != 0 ? "" : id;
        name = (i & 4) != 0 ? "" : name;
        if ((i & 32) != 0) {
            canvasLayoutParams = new C1777180wEr(0);
        } else {
            canvasLayoutParams = null;
        }
        if ((i & 64) != 0) {
            cropLayerId = "";
        } else {
            cropLayerId = null;
        }
        if ((i & 128) != 0) {
            cropLayerEditParams = new C1777420wFF(0);
        } else {
            cropLayerEditParams = null;
        }
        if ((i & 256) != 0) {
            originPath = "";
        } else {
            originPath = null;
        }
        if ((i & 512) != 0) {
            oriCompressPath = "";
        } else {
            oriCompressPath = null;
        }
        if ((i & 1024) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if ((i & 2048) != 0) {
            beautyPath = "";
        } else {
            beautyPath = null;
        }
        if ((i & 4096) != 0) {
            beautyCompressPath = "";
        } else {
            beautyCompressPath = null;
        }
        if ((i & 16384) != 0) {
            filterId = "";
        } else {
            filterId = null;
        }
        if ((32768 & i) != 0) {
            i2 = 70;
        } else {
            i2 = 0;
        }
        if ((262144 & i) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((524288 & i) != 0) {
            filterPath = "";
        } else {
            filterPath = null;
        }
        String textLayerId = (i & 1048576) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(canvasLayoutParams, "canvasLayoutParams");
        Intrinsics.checkNotNullParameter(cropLayerId, "cropLayerId");
        Intrinsics.checkNotNullParameter(cropLayerEditParams, "cropLayerEditParams");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(oriCompressPath, "oriCompressPath");
        Intrinsics.checkNotNullParameter(beautyPath, "beautyPath");
        Intrinsics.checkNotNullParameter(beautyCompressPath, "beautyCompressPath");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        Intrinsics.checkNotNullParameter(textLayerId, "textLayerId");
        this.LIZ = 0;
        this.LIZIZ = id;
        this.LIZJ = name;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = canvasLayoutParams;
        this.LJI = cropLayerId;
        this.LJII = cropLayerEditParams;
        this.LJIIIIZZ = originPath;
        this.LJIIIZ = oriCompressPath;
        this.LJIIJ = f;
        this.LJIIJJI = beautyPath;
        this.LJIIL = beautyCompressPath;
        this.LJIILIIL = false;
        this.LJIILJJIL = filterId;
        this.LJIILL = i2;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0;
        this.LJIJ = str3;
        this.LJIJI = filterPath;
        this.LJIJJ = textLayerId;
        this.LJIJJLI = null;
        this.LJIL = null;
    }
}
