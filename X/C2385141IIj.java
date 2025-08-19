package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385141IIj {
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;

    public C2385141IIj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2385141IIj)) {
            return false;
        }
        C2385141IIj c2385141IIj = (C2385141IIj) obj;
        return Intrinsics.areEqual(this.LIZ, c2385141IIj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2385141IIj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2385141IIj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2385141IIj.LIZLLL) && Intrinsics.areEqual(this.LJ, c2385141IIj.LJ) && Intrinsics.areEqual(this.LJFF, c2385141IIj.LJFF) && Intrinsics.areEqual(this.LJI, c2385141IIj.LJI) && Intrinsics.areEqual(this.LJII, c2385141IIj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2385141IIj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2385141IIj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2385141IIj.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2385141IIj.LJIIJJI);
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
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.LJIIJJI;
        return iHashCode11 + (l12 != null ? l12.hashCode() : 0);
    }

    public final String toString() {
        return "AudioRecordMob(recordStartTime=" + this.LIZ + ", recordStopTime=" + this.LIZIZ + ", initHandlerDuration=" + this.LIZJ + ", startThreadChangeDuration=" + this.LIZLLL + ", createFileDuration=" + this.LJ + ", resetDataDuration=" + this.LJFF + ", audioKitLaunchDuration=" + this.LJI + ", startRecordTotalDuration=" + this.LJII + ", stopFileWriterDuration=" + this.LJIIIIZZ + ", stopThreadChangeDuration=" + this.LJIIIZ + ", clearAudioBufferDuration=" + this.LJIIJ + ", stopRecordTotalDuration=" + this.LJIIJJI + ')';
    }

    public C2385141IIj(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
