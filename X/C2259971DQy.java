package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259971DQy {
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final UrlModel LIZLLL;
    public final UrlModel LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final UrlModel LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2259971DQy)) {
            return false;
        }
        C2259971DQy c2259971DQy = (C2259971DQy) obj;
        return Intrinsics.areEqual(this.LIZ, c2259971DQy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2259971DQy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2259971DQy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2259971DQy.LIZLLL) && Intrinsics.areEqual(this.LJ, c2259971DQy.LJ) && this.LJFF == c2259971DQy.LJFF && this.LJI == c2259971DQy.LJI && Intrinsics.areEqual(this.LJII, c2259971DQy.LJII) && this.LJIIIIZZ == c2259971DQy.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.LJ;
        int iHashCode5 = (((((iHashCode4 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        UrlModel urlModel4 = this.LJII;
        return ((iHashCode5 + (urlModel4 != null ? urlModel4.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvDownloadRequest(ktvId=");
        sb.append(this.LIZ);
        sb.append(", musicId=");
        sb.append(this.LIZIZ);
        sb.append(", originalAudioUrl=");
        sb.append(this.LIZJ);
        sb.append(", accompanyAudioUrl=");
        sb.append(this.LIZLLL);
        sb.append(", lyricUrl=");
        sb.append(this.LJ);
        sb.append(", needFetchMusic=");
        sb.append(this.LJFF);
        sb.append(", showDialog=");
        sb.append(this.LJI);
        sb.append(", tuningMidiUrl=");
        sb.append(this.LJII);
        sb.append(", tryToSingKSong=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2259971DQy() {
        this(null, null, null, null, null, false, true, null, false);
    }

    public C2259971DQy(String str, String str2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, boolean z, boolean z2, UrlModel urlModel4, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = urlModel2;
        this.LJ = urlModel3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = urlModel4;
        this.LJIIIIZZ = z3;
    }
}
