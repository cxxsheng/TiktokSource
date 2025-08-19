package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U62, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U62 {
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public final Long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final Map<String, Triple<Long, Long, Integer>> LJIIJ;
    public final Map<String, C0U63> LJIIJJI;

    public C0U62() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U62)) {
            return false;
        }
        C0U62 c0u62 = (C0U62) obj;
        return Intrinsics.areEqual(this.LIZ, c0u62.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u62.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u62.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0u62.LIZLLL) && Intrinsics.areEqual(this.LJ, c0u62.LJ) && Intrinsics.areEqual(this.LJFF, c0u62.LJFF) && this.LJI == c0u62.LJI && this.LJII == c0u62.LJII && this.LJIIIIZZ == c0u62.LJIIIIZZ && this.LJIIIZ == c0u62.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0u62.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0u62.LJIIJJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l6 != null ? l6.hashCode() : 0)) * 31;
        long j = this.LJI;
        int i = (iHashCode6 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIIIZZ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIZ;
        return ((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "PixelImageTemplateStageModel(clickNoteTime=" + this.LIZ + ", editPageCreateTime=" + this.LIZIZ + ", editPageFirstFrameTime=" + this.LIZJ + ", startPullTemplateListTime=" + this.LIZLLL + ", loadTemplateListSuccessTime=" + this.LJ + ", enterTemplatePanelTime=" + this.LJFF + ", stageEnterEditPageDuration=" + this.LJI + ", stageEditPageFirstFrameDuration=" + this.LJII + ", stageStartLoadDataDuration=" + this.LJIIIIZZ + ", stageLoadDataSuccessDuration=" + this.LJIIIZ + ", panelInfo=" + this.LJIIJ + ", templateInfo=" + this.LJIIJJI + ')';
    }

    public final void LIZ() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ.clear();
        this.LJIIJJI.clear();
    }

    public C0U62(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = linkedHashMap;
        this.LJIIJJI = linkedHashMap2;
    }
}
