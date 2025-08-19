package X;

import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ypo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876970ypo {
    public final boolean LIZ;
    public final int LIZIZ;
    public final PixelPlasticAlbumChosenImpl.DownloadResult LIZJ;
    public final List<C756170Tee> LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final long LJII;
    public final C1876980ypp LJIIIIZZ;
    public final String LJIIIZ;
    public final Long LJIIJ;
    public final Long LJIIJJI;
    public final long LJIIL;

    public C1876970ypo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876970ypo)) {
            return false;
        }
        C1876970ypo c1876970ypo = (C1876970ypo) obj;
        return this.LIZ == c1876970ypo.LIZ && this.LIZIZ == c1876970ypo.LIZIZ && this.LIZJ == c1876970ypo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1876970ypo.LIZLLL) && this.LJ == c1876970ypo.LJ && Intrinsics.areEqual(this.LJFF, c1876970ypo.LJFF) && this.LJI == c1876970ypo.LJI && this.LJII == c1876970ypo.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1876970ypo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1876970ypo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1876970ypo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1876970ypo.LJIIJJI) && this.LJIIL == c1876970ypo.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        long j = this.LJII;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        C1876980ypp c1876980ypp = this.LJIIIIZZ;
        int iHashCode2 = (((i + (c1876980ypp == null ? 0 : c1876980ypp.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        Long l = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (l2 != null ? l2.hashCode() : 0)) * 31;
        long j2 = this.LJIIL;
        return iHashCode4 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "LoadingResult(success=" + this.LIZ + ", taskType=" + this.LIZIZ + ", downloadResult=" + this.LIZJ + ", materialList=" + this.LIZLLL + ", downloadProgress=" + this.LJ + ", errorMsg=" + this.LJFF + ", errorCode=" + this.LJI + ", duration=" + this.LJII + ", preparePreset=" + this.LJIIIIZZ + ", tipMsg=" + this.LJIIIZ + ", startTime=" + this.LJIIJ + ", endTime=" + this.LJIIJJI + ", resourceSize=" + this.LJIIL + ')';
    }

    public C1876970ypo(boolean z, int i, PixelPlasticAlbumChosenImpl.DownloadResult downloadResult, List materialList, int i2, String str, int i3, long j, C1876980ypp c1876980ypp, Long l, Long l2, long j2, int i4) {
        int i5 = i3;
        String errorMsg = str;
        long j3 = j;
        Long l3 = l;
        C1876980ypp c1876980ypp2 = c1876980ypp;
        long j4 = j2;
        errorMsg = (i4 & 32) != 0 ? "" : errorMsg;
        i5 = (i4 & 64) != 0 ? 0 : i5;
        j3 = (i4 & 128) != 0 ? 0L : j3;
        c1876980ypp2 = (i4 & 256) != 0 ? null : c1876980ypp2;
        String tipMsg = (i4 & 512) == 0 ? null : "";
        l3 = (i4 & 1024) != 0 ? null : l3;
        Long l4 = (i4 & 2048) == 0 ? l2 : null;
        j4 = (i4 & 4096) != 0 ? -1L : j4;
        Intrinsics.checkNotNullParameter(downloadResult, "downloadResult");
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = downloadResult;
        this.LIZLLL = materialList;
        this.LJ = i2;
        this.LJFF = errorMsg;
        this.LJI = i5;
        this.LJII = j3;
        this.LJIIIIZZ = c1876980ypp2;
        this.LJIIIZ = tipMsg;
        this.LJIIJ = l3;
        this.LJIIJJI = l4;
        this.LJIIL = j4;
    }
}
