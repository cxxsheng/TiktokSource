package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MET, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MET {
    public final FirstFetchMode LIZ;
    public final boolean LIZIZ;
    public final C0MEK LIZJ;
    public final C552230LeU LIZLLL;
    public final C0MEM LJ;

    public C0MET() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MET)) {
            return false;
        }
        C0MET c0met = (C0MET) obj;
        return this.LIZ == c0met.LIZ && this.LIZIZ == c0met.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0met.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0met.LIZLLL) && Intrinsics.areEqual(this.LJ, c0met.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C0MEK c0mek = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0mek == null ? 0 : c0mek.hashCode())) * 31;
        C552230LeU c552230LeU = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c552230LeU == null ? 0 : c552230LeU.hashCode())) * 31;
        C0MEM c0mem = this.LJ;
        return iHashCode3 + (c0mem != null ? c0mem.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshConfig(firstFetchMode=");
        sb.append(this.LIZ);
        sb.append(", enableAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", fastRefreshConfig=");
        sb.append(this.LIZJ);
        sb.append(", retryConfig=");
        sb.append(this.LIZLLL);
        sb.append(", refreshRecallConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0MET(int i) {
        this(FirstFetchMode.ON_VIEW_CREATED, false, null, null, null);
    }

    public C0MET(FirstFetchMode firstFetchMode, boolean z, C0MEK c0mek, C552230LeU c552230LeU, C0MEM c0mem) {
        Intrinsics.checkNotNullParameter(firstFetchMode, "firstFetchMode");
        this.LIZ = firstFetchMode;
        this.LIZIZ = z;
        this.LIZJ = c0mek;
        this.LIZLLL = c552230LeU;
        this.LJ = c0mem;
    }
}
