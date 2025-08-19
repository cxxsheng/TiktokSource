package X;

import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908520zeh {
    public final String LIZ;
    public final DitoPage LIZIZ;
    public final Throwable LIZJ;
    public final C1908380zeT LIZLLL;
    public final C1914690zoe LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1908520zeh)) {
            return false;
        }
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        return Intrinsics.areEqual(this.LIZ, c1908520zeh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1908520zeh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1908520zeh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1908520zeh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1908520zeh.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DitoPage ditoPage = this.LIZIZ;
        int iHashCode2 = (iHashCode + (ditoPage == null ? 0 : ditoPage.hashCode())) * 31;
        Throwable th = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (th == null ? 0 : th.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        C1914690zoe c1914690zoe = this.LJ;
        return iHashCode3 + (c1914690zoe != null ? c1914690zoe.hashCode() : 0);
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

    public C1908520zeh(String type, DitoPage ditoPage, Throwable th, C1908380zeT requestParams, C1914690zoe c1914690zoe, int i) {
        boolean zHasRoot;
        ditoPage = (i & 2) != 0 ? null : ditoPage;
        th = (i & 4) != 0 ? null : th;
        requestParams = (i & 8) != 0 ? new C1908380zeT(null, 31) : requestParams;
        c1914690zoe = (i & 16) != 0 ? null : c1914690zoe;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LIZ = type;
        this.LIZIZ = ditoPage;
        this.LIZJ = th;
        this.LIZLLL = requestParams;
        this.LJ = c1914690zoe;
        if (ditoPage != null) {
            zHasRoot = ditoPage.hasRoot();
        } else {
            zHasRoot = false;
        }
        this.LJFF = zHasRoot;
    }
}
