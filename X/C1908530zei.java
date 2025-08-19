package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908530zei {
    public final String LIZ;
    public final DitoPage LIZIZ;
    public final Throwable LIZJ;
    public final C1908480zed LIZLLL;
    public final C1914680zod LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1908530zei)) {
            return false;
        }
        C1908530zei c1908530zei = (C1908530zei) obj;
        return Intrinsics.areEqual(this.LIZ, c1908530zei.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1908530zei.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1908530zei.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1908530zei.LIZLLL) && Intrinsics.areEqual(this.LJ, c1908530zei.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DitoPage ditoPage = this.LIZIZ;
        int iHashCode2 = (iHashCode + (ditoPage == null ? 0 : ditoPage.hashCode())) * 31;
        Throwable th = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (th == null ? 0 : th.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        C1914680zod c1914680zod = this.LJ;
        return iHashCode3 + (c1914680zod != null ? c1914680zod.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoRequestProcessData(type=");
        sb.append(this.LIZ);
        sb.append(", ditoPage=");
        sb.append(this.LIZIZ);
        sb.append(", throwable=");
        sb.append(this.LIZJ);
        sb.append(", requestParams=");
        sb.append(this.LIZLLL);
        sb.append(", originResponse=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZ, "API_REQUEST_ERROR") && !Intrinsics.areEqual(this.LIZ, "DATA_PARSE_ERROR") && !Intrinsics.areEqual(this.LIZ, "REQUEST_ERROR")) {
            return false;
        }
        return true;
    }

    public C1908530zei(String type, DitoPage ditoPage, Throwable th, C1908480zed requestParams, C1914680zod c1914680zod, int i) {
        ditoPage = (i & 2) != 0 ? null : ditoPage;
        th = (i & 4) != 0 ? null : th;
        requestParams = (i & 8) != 0 ? new C1908480zed(null) : requestParams;
        c1914680zod = (i & 16) != 0 ? null : c1914680zod;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = type;
        this.LIZIZ = ditoPage;
        this.LIZJ = th;
        this.LIZLLL = requestParams;
        this.LJ = c1914680zod;
        if (ditoPage != null) {
            ditoPage.hasRoot();
        }
    }
}
