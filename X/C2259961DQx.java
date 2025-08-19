package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259961DQx {
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final UrlModel LIZLLL;
    public final UrlModel LJ;
    public final boolean LJFF;
    public final UrlModel LJI;
    public final boolean LJII;

    public C2259961DQx() {
        this(null, null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2259961DQx)) {
            return false;
        }
        C2259961DQx c2259961DQx = (C2259961DQx) obj;
        return Intrinsics.areEqual(this.LIZ, c2259961DQx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2259961DQx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2259961DQx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2259961DQx.LIZLLL) && Intrinsics.areEqual(this.LJ, c2259961DQx.LJ) && this.LJFF == c2259961DQx.LJFF && Intrinsics.areEqual(this.LJI, c2259961DQx.LJI) && this.LJII == c2259961DQx.LJII;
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
        int iHashCode5 = (((iHashCode4 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        UrlModel urlModel4 = this.LJI;
        return ((iHashCode5 + (urlModel4 != null ? urlModel4.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVKtvDownloadRequest(ktvId=");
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
        sb.append(", tuningMidiUrl=");
        sb.append(this.LJI);
        sb.append(", tryToSingKSong=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2259961DQx(String str, String str2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        urlModel = (i & 4) != 0 ? null : urlModel;
        urlModel2 = (i & 8) != 0 ? null : urlModel2;
        urlModel3 = (i & 16) != 0 ? null : urlModel3;
        urlModel4 = (i & 64) != 0 ? null : urlModel4;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
        this.LIZLLL = urlModel2;
        this.LJ = urlModel3;
        this.LJFF = false;
        this.LJI = urlModel4;
        this.LJII = false;
    }
}
