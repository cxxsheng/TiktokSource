package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368410lbY {
    public final FilterDownloadState LIZ;
    public final C1368780lc9 LIZIZ;
    public final C1368280lbL LIZJ;
    public final Exception LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1368410lbY)) {
            return false;
        }
        C1368410lbY c1368410lbY = (C1368410lbY) obj;
        return this.LIZ == c1368410lbY.LIZ && Intrinsics.areEqual(this.LIZIZ, c1368410lbY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1368410lbY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1368410lbY.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C1368280lbL c1368280lbL = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1368280lbL == null ? 0 : c1368280lbL.hashCode())) * 31;
        Exception exc = this.LIZLLL;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterDownloadEvent(state=");
        sb.append(this.LIZ);
        sb.append(", filterMeta=");
        sb.append(this.LIZIZ);
        sb.append(", downloadResult=");
        sb.append(this.LIZJ);
        sb.append(", exception=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1368410lbY(FilterDownloadState state, C1368780lc9 filterMeta, C1368280lbL c1368280lbL, Exception exc) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        this.LIZ = state;
        this.LIZIZ = filterMeta;
        this.LIZJ = c1368280lbL;
        this.LIZLLL = exc;
    }
}
