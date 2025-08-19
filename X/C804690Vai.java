package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804690Vai {
    public boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final Set<String> LJ;
    public final Set<String> LJFF;
    public final Set<String> LJI;
    public final Set<String> LJII;
    public final Set<String> LJIIIIZZ;
    public final Set<String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C804690Vai)) {
            return false;
        }
        C804690Vai c804690Vai = (C804690Vai) obj;
        return this.LIZ == c804690Vai.LIZ && Intrinsics.areEqual(this.LIZIZ, c804690Vai.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c804690Vai.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c804690Vai.LIZLLL) && Intrinsics.areEqual(this.LJ, c804690Vai.LJ) && Intrinsics.areEqual(this.LJFF, c804690Vai.LJFF) && Intrinsics.areEqual(this.LJI, c804690Vai.LJI) && Intrinsics.areEqual(this.LJII, c804690Vai.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c804690Vai.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c804690Vai.LJIIIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderParamInterceptResult(flag=");
        sb.append(this.LIZ);
        sb.append(", netType=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", interceptedUrl=");
        sb.append(this.LIZLLL);
        sb.append(", headerKeys=");
        sb.append(this.LJ);
        sb.append(", interceptedHeaderKeys=");
        sb.append(this.LJFF);
        sb.append(", cookieKeys=");
        sb.append(this.LJI);
        sb.append(", interceptedCookieKeys=");
        sb.append(this.LJII);
        sb.append(", urlQueryKeys=");
        sb.append(this.LJIIIIZZ);
        sb.append(", interceptedUrlQueryKeys=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C804690Vai(String str, String str2) {
        this(false, str, str2, null, new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet());
    }

    public C804690Vai(boolean z, String str, String str2, String str3, Set<String> headerKeys, Set<String> interceptedHeaderKeys, Set<String> cookieKeys, Set<String> interceptedCookieKeys, Set<String> urlQueryKeys, Set<String> interceptedUrlQueryKeys) {
        Intrinsics.checkNotNullParameter(headerKeys, "headerKeys");
        Intrinsics.checkNotNullParameter(interceptedHeaderKeys, "interceptedHeaderKeys");
        Intrinsics.checkNotNullParameter(cookieKeys, "cookieKeys");
        Intrinsics.checkNotNullParameter(interceptedCookieKeys, "interceptedCookieKeys");
        Intrinsics.checkNotNullParameter(urlQueryKeys, "urlQueryKeys");
        Intrinsics.checkNotNullParameter(interceptedUrlQueryKeys, "interceptedUrlQueryKeys");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = headerKeys;
        this.LJFF = interceptedHeaderKeys;
        this.LJI = cookieKeys;
        this.LJII = interceptedCookieKeys;
        this.LJIIIIZZ = urlQueryKeys;
        this.LJIIIZ = interceptedUrlQueryKeys;
    }
}
