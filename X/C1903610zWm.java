package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903610zWm {
    public final boolean LIZ;
    public final PrefetchType LIZIZ;
    public final C1903620zWn LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;
    public final Function2<SsResponse<?>, String, Unit> LJFF;
    public final Map<String, String> LJI;

    public C1903610zWm() {
        this(false, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1903610zWm)) {
            return false;
        }
        C1903610zWm c1903610zWm = (C1903610zWm) obj;
        return this.LIZ == c1903610zWm.LIZ && this.LIZIZ == c1903610zWm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1903610zWm.LIZJ) && this.LIZLLL == c1903610zWm.LIZLLL && Intrinsics.areEqual(this.LJ, c1903610zWm.LJ) && Intrinsics.areEqual(this.LJFF, c1903610zWm.LJFF) && Intrinsics.areEqual(this.LJI, c1903610zWm.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        C1903620zWn c1903620zWn = this.LIZJ;
        return ((((((((iHashCode + (c1903620zWn == null ? 0 : c1903620zWn.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRequestConfig(isPrefetch=");
        sb.append(this.LIZ);
        sb.append(", prefetchType=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", repeatRequest=");
        sb.append(this.LIZLLL);
        sb.append(", extParams=");
        sb.append(this.LJ);
        sb.append(", getDataCallBack=");
        sb.append(this.LJFF);
        sb.append(", customHeaders=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1903610zWm(boolean z, PrefetchType prefetchType, C1903620zWn c1903620zWn, Function2 getDataCallBack, Map customHeaders, int i) {
        z = (i & 1) != 0 ? false : z;
        prefetchType = (i & 2) != 0 ? PrefetchType.INTERCEPTOR_PREFETCH : prefetchType;
        c1903620zWn = (i & 4) != 0 ? null : c1903620zWn;
        LinkedHashMap extParams = (i & 16) != 0 ? new LinkedHashMap() : null;
        getDataCallBack = (i & 32) != 0 ? AFLambdaS422S0000000_9.get$arr$(13) : getDataCallBack;
        customHeaders = (i & 64) != 0 ? new LinkedHashMap() : customHeaders;
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        Intrinsics.checkNotNullParameter(extParams, "extParams");
        Intrinsics.checkNotNullParameter(getDataCallBack, "getDataCallBack");
        Intrinsics.checkNotNullParameter(customHeaders, "customHeaders");
        this.LIZ = z;
        this.LIZIZ = prefetchType;
        this.LIZJ = c1903620zWn;
        this.LIZLLL = false;
        this.LJ = extParams;
        this.LJFF = getDataCallBack;
        this.LJI = customHeaders;
    }
}
