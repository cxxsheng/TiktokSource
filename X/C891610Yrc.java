package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891610Yrc {
    public final C891630Yre LIZ;
    public final C891620Yrd LIZIZ;
    public final CachalotAsyncConfig<SearchAggregateCommodity> LIZJ;
    public final C891780Yrt LIZLLL;
    public final C590250Myi LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C891610Yrc() {
        this(null, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891610Yrc)) {
            return false;
        }
        C891610Yrc c891610Yrc = (C891610Yrc) obj;
        return Intrinsics.areEqual(this.LIZ, c891610Yrc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c891610Yrc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c891610Yrc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c891610Yrc.LIZLLL) && Intrinsics.areEqual(this.LJ, c891610Yrc.LJ);
    }

    public final int hashCode() {
        C891630Yre c891630Yre = this.LIZ;
        int iHashCode = (c891630Yre == null ? 0 : c891630Yre.hashCode()) * 31;
        C891620Yrd c891620Yrd = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c891620Yrd == null ? 0 : c891620Yrd.hashCode())) * 31;
        CachalotAsyncConfig<SearchAggregateCommodity> cachalotAsyncConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (cachalotAsyncConfig == null ? 0 : cachalotAsyncConfig.hashCode())) * 31;
        C891780Yrt c891780Yrt = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c891780Yrt == null ? 0 : c891780Yrt.hashCode())) * 31;
        C590250Myi c590250Myi = this.LJ;
        return iHashCode4 + (c590250Myi != null ? c590250Myi.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ESCommonListConfig(autoPlayConfig=");
        sb.append(this.LIZ);
        sb.append(", preloadMoreConfig=");
        sb.append(this.LIZIZ);
        sb.append(", asyncBindConfig=");
        sb.append(this.LIZJ);
        sb.append(", topSectionConfig=");
        sb.append(this.LIZLLL);
        sb.append(", flingConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C891610Yrc(C891620Yrd c891620Yrd, CachalotAsyncConfig cachalotAsyncConfig, int i) {
        this(null, (i & 2) != 0 ? null : c891620Yrd, (i & 4) != 0 ? null : cachalotAsyncConfig, null, null);
    }

    public C891610Yrc(C891630Yre c891630Yre, C891620Yrd c891620Yrd, CachalotAsyncConfig<SearchAggregateCommodity> cachalotAsyncConfig, C891780Yrt c891780Yrt, C590250Myi c590250Myi) {
        this.LIZ = c891630Yre;
        this.LIZIZ = c891620Yrd;
        this.LIZJ = cachalotAsyncConfig;
        this.LIZLLL = c891780Yrt;
        this.LJ = c590250Myi;
    }
}
