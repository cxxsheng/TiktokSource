package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613940Nvp {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, String> LJ;
    public final String LJFF;
    public final boolean LJI;
    public final C2004207mP LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613940Nvp)) {
            return false;
        }
        C613940Nvp c613940Nvp = (C613940Nvp) obj;
        return Intrinsics.areEqual(this.LIZ, c613940Nvp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613940Nvp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613940Nvp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613940Nvp.LIZLLL) && Intrinsics.areEqual(this.LJ, c613940Nvp.LJ) && Intrinsics.areEqual(this.LJFF, c613940Nvp.LJFF) && this.LJI == c613940Nvp.LJI && Intrinsics.areEqual(this.LJII, c613940Nvp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c613940Nvp.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C2004207mP c2004207mP = this.LJII;
        int iHashCode6 = (iHashCode5 + (c2004207mP == null ? 0 : c2004207mP.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeRequestConfig(apiUrl=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", headerMap=");
        sb.append(this.LIZJ);
        sb.append(", queryMap=");
        sb.append(this.LIZLLL);
        sb.append(", bodyMap=");
        sb.append(this.LJ);
        sb.append(", interruptFlag=");
        sb.append(this.LJFF);
        sb.append(", enableNetPerfTiming=");
        sb.append(this.LJI);
        sb.append(", imagePreloadConfig=");
        sb.append(this.LJII);
        sb.append(", apiKey=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C613940Nvp(String apiUrl, String method, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, String str, boolean z, C2004207mP c2004207mP, String str2) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = apiUrl;
        this.LIZIZ = method;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = map3;
        this.LJFF = str;
        this.LJI = z;
        this.LJII = c2004207mP;
        this.LJIIIIZZ = str2;
    }
}
