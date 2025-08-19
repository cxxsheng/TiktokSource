package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350551Gt0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public boolean LJII;
    public VideoModel LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public final C2350581Gt3 LJIILIIL;

    public C2350551Gt0() {
        this(null, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2350551Gt0)) {
            return false;
        }
        C2350551Gt0 c2350551Gt0 = (C2350551Gt0) obj;
        return Intrinsics.areEqual(this.LIZ, c2350551Gt0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2350551Gt0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2350551Gt0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2350551Gt0.LIZLLL) && Intrinsics.areEqual(this.LJ, c2350551Gt0.LJ) && Intrinsics.areEqual(this.LJFF, c2350551Gt0.LJFF) && Intrinsics.areEqual(this.LJI, c2350551Gt0.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoItem(vid=");
        sb.append(this.LIZ);
        sb.append(", jsonModel=");
        sb.append(this.LIZIZ);
        sb.append(", playAuthToken=");
        sb.append(this.LIZJ);
        sb.append(", playDomain=");
        sb.append(this.LIZLLL);
        sb.append(", preloadTaskKey=");
        sb.append(this.LJ);
        sb.append(", directUrl=");
        sb.append(this.LJFF);
        sb.append(", localUrl=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2350551Gt0(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 16) != 0 ? null : str5;
        str6 = (i & 32) != 0 ? null : str6;
        str7 = (i & 64) != 0 ? null : str7;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJIIL = -1;
        this.LJIILIIL = new C2350581Gt3();
    }
}
