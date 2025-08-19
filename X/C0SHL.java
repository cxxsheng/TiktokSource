package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHL)) {
            return false;
        }
        C0SHL c0shl = (C0SHL) obj;
        return Intrinsics.areEqual(this.LIZ, c0shl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0shl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0shl.LIZJ) && this.LIZLLL == c0shl.LIZLLL && this.LJ == c0shl.LJ && this.LJFF == c0shl.LJFF && this.LJI == c0shl.LJI && this.LJII == c0shl.LJII && this.LJIIIIZZ == c0shl.LJIIIIZZ && this.LJIIIZ == c0shl.LJIIIZ && this.LJIIJ == c0shl.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0shl.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        long j4 = this.LJIIIZ;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIJ;
        return ((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "AudioParam(audioName=" + this.LIZ + ", audioPath=" + this.LIZIZ + ", audioId=" + this.LIZJ + ", startTime=" + this.LIZLLL + ", endTime=" + this.LJ + ", maxSlotDuration=" + this.LJFF + ", isMoveTrack=" + this.LJI + ", isFromRecord=" + this.LJII + ", isAudioEffect=" + this.LJIIIIZZ + ", timeClipStart=" + this.LJIIIZ + ", timeClipEnd=" + this.LJIIJ + ", audioType=" + this.LJIIJJI + ')';
    }

    public C0SHL(String audioName, String audioPath, String str, long j, long j2, long j3, boolean z, long j4, long j5, String str2, int i) {
        long j6 = j;
        long j7 = j2;
        long j8 = j3;
        long j9 = j4;
        boolean z2 = z;
        long j10 = j5;
        String audioType = str2;
        String str3 = (i & 4) != 0 ? null : str;
        j6 = (i & 8) != 0 ? 0L : j6;
        j7 = (i & 16) != 0 ? 0L : j7;
        j8 = (i & 32) != 0 ? -1L : j8;
        z2 = (i & 256) != 0 ? false : z2;
        j9 = (i & 512) != 0 ? 0L : j9;
        j10 = (i & 1024) != 0 ? 0L : j10;
        audioType = (i & 2048) != 0 ? "EDITOR_MUSIC" : audioType;
        Intrinsics.checkNotNullParameter(audioName, "audioName");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        this.LIZ = audioName;
        this.LIZIZ = audioPath;
        this.LIZJ = str3;
        this.LIZLLL = j6;
        this.LJ = j7;
        this.LJFF = j8;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = j9;
        this.LJIIJ = j10;
        this.LJIIJJI = audioType;
    }
}
