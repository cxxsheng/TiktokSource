package X;

import com.ss.android.ugc.aweme.discover.mixfeed.LogData;
import com.ss.android.ugc.aweme.discover.model.EasterEggConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ywk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894790Ywk {
    public final String LIZ;
    public final String LIZIZ;
    public final SearchResultParam LIZJ;
    public final int LIZLLL;
    public final Aweme LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final EasterEggConfig LJIIIZ;
    public final LogData LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C894790Ywk)) {
            return false;
        }
        C894790Ywk c894790Ywk = (C894790Ywk) obj;
        return Intrinsics.areEqual(this.LIZ, c894790Ywk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c894790Ywk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c894790Ywk.LIZJ) && this.LIZLLL == c894790Ywk.LIZLLL && Intrinsics.areEqual(this.LJ, c894790Ywk.LJ) && this.LJFF == c894790Ywk.LJFF && this.LJI == c894790Ywk.LJI && this.LJII == c894790Ywk.LJII && this.LJIIIIZZ == c894790Ywk.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c894790Ywk.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c894790Ywk.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        SearchResultParam searchResultParam = this.LIZJ;
        int iHashCode2 = (((iHashCode + (searchResultParam == null ? 0 : searchResultParam.hashCode())) * 31) + this.LIZLLL) * 31;
        Aweme aweme = this.LJ;
        int iHashCode3 = (((((((iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        long j = this.LJIIIIZZ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        EasterEggConfig easterEggConfig = this.LJIIIZ;
        int iHashCode4 = (i + (easterEggConfig == null ? 0 : easterEggConfig.hashCode())) * 31;
        LogData logData = this.LJIIJ;
        return iHashCode4 + (logData != null ? logData.hashCode() : 0);
    }

    public final String toString() {
        return "LynxViewInitData(scheme=" + this.LIZ + ", rawData=" + this.LIZIZ + ", params=" + this.LIZJ + ", position=" + this.LIZLLL + ", aweme=" + this.LJ + ", videoWith=" + this.LJFF + ", videoHeight=" + this.LJI + ", videoLeftMarginDp=" + this.LJII + ", nativeInitTime=" + this.LJIIIIZZ + ", easterEggConfig=" + this.LJIIIZ + ", logdata=" + this.LJIIJ + ')';
    }

    public C894790Ywk(String scheme, String rawData, SearchResultParam searchResultParam, int i, Aweme aweme, int i2, int i3, long j, EasterEggConfig easterEggConfig, LogData logData, int i4) {
        i2 = (i4 & 32) != 0 ? 0 : i2;
        i3 = (i4 & 64) != 0 ? 0 : i3;
        j = (i4 & 256) != 0 ? 0L : j;
        easterEggConfig = (i4 & 512) != 0 ? null : easterEggConfig;
        logData = (i4 & 1024) != 0 ? null : logData;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = scheme;
        this.LIZIZ = rawData;
        this.LIZJ = searchResultParam;
        this.LIZLLL = i;
        this.LJ = aweme;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = 0;
        this.LJIIIIZZ = j;
        this.LJIIIZ = easterEggConfig;
        this.LJIIJ = logData;
    }
}
