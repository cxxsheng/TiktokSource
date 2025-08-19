package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncBindConfig$2;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295561EmV<T> {
    public final Function3<String, Integer, T, C892570YtA> LIZ;
    public final Function4<Integer, Integer, Integer, Boolean, Boolean> LIZIZ;
    public final IAsyncPrefetchStrategy LIZJ;
    public final IPreloadResultListener LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C2295561EmV() {
        this(null, null, null, false, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2295561EmV)) {
            return false;
        }
        C2295561EmV c2295561EmV = (C2295561EmV) obj;
        return Intrinsics.areEqual(this.LIZ, c2295561EmV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2295561EmV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2295561EmV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2295561EmV.LIZLLL) && this.LJ == c2295561EmV.LJ && this.LJFF == c2295561EmV.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IAsyncPrefetchStrategy iAsyncPrefetchStrategy = this.LIZJ;
        int iHashCode2 = (iHashCode + (iAsyncPrefetchStrategy == null ? 0 : iAsyncPrefetchStrategy.hashCode())) * 31;
        IPreloadResultListener iPreloadResultListener = this.LIZLLL;
        return ((((iHashCode2 + (iPreloadResultListener != null ? iPreloadResultListener.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachalotAsyncBindConfig(cardPreloadConfigs=");
        sb.append(this.LIZ);
        sb.append(", skipAsyncBind=");
        sb.append(this.LIZIZ);
        sb.append(", preloadStrategy=");
        sb.append(this.LIZJ);
        sb.append(", resultListener=");
        sb.append(this.LIZLLL);
        sb.append(", enableMainPrefetch=");
        sb.append(this.LJ);
        sb.append(", fixChunkAsyncBindReuse=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2295561EmV(Function3 cardPreloadConfigs, IAsyncPrefetchStrategy iAsyncPrefetchStrategy, C2295541EmT c2295541EmT, boolean z, boolean z2, int i) {
        CachalotAsyncBindConfig$2 skipAsyncBind;
        cardPreloadConfigs = (i & 1) != 0 ? AFLambdaS495S0000000_42.get$arr$(8) : cardPreloadConfigs;
        if ((i & 2) != 0) {
            skipAsyncBind = (CachalotAsyncBindConfig$2) new Function4<Integer, Integer, Integer, Boolean, Boolean>() { // from class: com.ss.ugc.android.cachalot.core.async.CachalotAsyncBindConfig$2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Integer num3, Boolean bool) {
                    num.intValue();
                    int iIntValue = num2.intValue();
                    num3.intValue();
                    boolean z3 = true;
                    if (!bool.booleanValue() && iIntValue < 1) {
                        z3 = false;
                    }
                    return Boolean.valueOf(z3);
                }
            };
        } else {
            skipAsyncBind = null;
        }
        iAsyncPrefetchStrategy = (i & 4) != 0 ? null : iAsyncPrefetchStrategy;
        c2295541EmT = (i & 8) != 0 ? null : c2295541EmT;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(cardPreloadConfigs, "cardPreloadConfigs");
        Intrinsics.checkNotNullParameter(skipAsyncBind, "skipAsyncBind");
        this.LIZ = cardPreloadConfigs;
        this.LIZIZ = skipAsyncBind;
        this.LIZJ = iAsyncPrefetchStrategy;
        this.LIZLLL = c2295541EmT;
        this.LJ = z;
        this.LJFF = z2;
    }
}
