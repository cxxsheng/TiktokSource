package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279670Aqw {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Map<String, Object> LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C279670Aqw)) {
            return false;
        }
        C279670Aqw c279670Aqw = (C279670Aqw) obj;
        return Intrinsics.areEqual(this.LIZ, c279670Aqw.LIZ) && this.LIZIZ == c279670Aqw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c279670Aqw.LIZJ) && this.LIZLLL == c279670Aqw.LIZLLL && this.LJ == c279670Aqw.LJ && Intrinsics.areEqual(this.LJFF, c279670Aqw.LJFF) && Intrinsics.areEqual(this.LJI, c279670Aqw.LJI) && Intrinsics.areEqual(this.LJII, c279670Aqw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c279670Aqw.LJIIIIZZ) && this.LJIIIZ == c279670Aqw.LJIIIZ && this.LJIIJ == c279670Aqw.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c279670Aqw.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c279670Aqw.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c279670Aqw.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c279670Aqw.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c279670Aqw.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int iHashCode3 = (((((((((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        long j4 = this.LJIIIZ;
        int i2 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIJ;
        int iHashCode4 = (((((((i2 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31;
        String str = this.LJIILJJIL;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILL;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RequestParam(url=" + this.LIZ + ", maxTime=" + this.LIZIZ + ", reqFrom=" + this.LIZJ + ", isDraw=" + this.LIZLLL + ", roomId=" + this.LJ + ", anchorId=" + this.LJFF + ", enterSource=" + this.LJI + ", exemptImpressionGidList=" + this.LJII + ", forceMap=" + this.LJIIIIZZ + ", groupId=" + this.LJIIIZ + ", groupType=" + this.LJIIJ + ", featureSequence=" + this.LJIIJJI + ", skipFeatureSequence=" + this.LJIIL + ", impressionRoomIds=" + this.LJIILIIL + ", retryType=" + this.LJIILJJIL + ", cutKey=" + this.LJIILL + ')';
    }

    public C279670Aqw(String url, long j, String reqFrom, long j2, long j3, String anchorId, String enterSource, String exemptImpressionGidList, Map<String, ? extends Object> forceMap, long j4, long j5, String featureSequence, String skipFeatureSequence, String impressionRoomIds, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        Intrinsics.checkNotNullParameter(exemptImpressionGidList, "exemptImpressionGidList");
        Intrinsics.checkNotNullParameter(forceMap, "forceMap");
        Intrinsics.checkNotNullParameter(featureSequence, "featureSequence");
        Intrinsics.checkNotNullParameter(skipFeatureSequence, "skipFeatureSequence");
        Intrinsics.checkNotNullParameter(impressionRoomIds, "impressionRoomIds");
        this.LIZ = url;
        this.LIZIZ = j;
        this.LIZJ = reqFrom;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = anchorId;
        this.LJI = enterSource;
        this.LJII = exemptImpressionGidList;
        this.LJIIIIZZ = forceMap;
        this.LJIIIZ = j4;
        this.LJIIJ = j5;
        this.LJIIJJI = featureSequence;
        this.LJIIL = skipFeatureSequence;
        this.LJIILIIL = impressionRoomIds;
        this.LJIILJJIL = str;
        this.LJIILL = str2;
    }
}
