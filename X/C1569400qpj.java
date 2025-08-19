package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569400qpj {
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final NativeSiteConfig LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569400qpj)) {
            return false;
        }
        C1569400qpj c1569400qpj = (C1569400qpj) obj;
        return Intrinsics.areEqual(this.LIZ, c1569400qpj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1569400qpj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1569400qpj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1569400qpj.LIZLLL) && this.LJ == c1569400qpj.LJ && Intrinsics.areEqual(this.LJFF, c1569400qpj.LJFF) && Intrinsics.areEqual(this.LJI, c1569400qpj.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        NativeSiteConfig nativeSiteConfig = this.LJFF;
        int iHashCode4 = (iHashCode3 + (nativeSiteConfig == null ? 0 : nativeSiteConfig.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadAdConfig(siteId=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZJ);
        sb.append(", sence=");
        sb.append(this.LIZLLL);
        sb.append(", preloadWeb=");
        sb.append(this.LJ);
        sb.append(", nativeSiteConfig=");
        sb.append(this.LJFF);
        sb.append(", channelName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1569400qpj(String str, Long l, String str2, String sence, int i, NativeSiteConfig nativeSiteConfig, String str3) {
        Intrinsics.checkNotNullParameter(sence, "sence");
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = sence;
        this.LJ = i;
        this.LJFF = nativeSiteConfig;
        this.LJI = str3;
    }
}
