package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20808916Oe {

    @SerializedName("comprehensive_lynx_preload")
    public final C966830b9q LIZ;

    @SerializedName("cache_strategy_config")
    public final C20808816Od LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20808916Oe)) {
            return false;
        }
        C20808916Oe c20808916Oe = (C20808916Oe) obj;
        return Intrinsics.areEqual(this.LIZ, c20808916Oe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20808916Oe.LIZIZ);
    }

    public final int hashCode() {
        C966830b9q c966830b9q = this.LIZ;
        int iHashCode = (c966830b9q == null ? 0 : c966830b9q.hashCode()) * 31;
        C20808816Od c20808816Od = this.LIZIZ;
        return iHashCode + (c20808816Od != null ? c20808816Od.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComprehensiveGoodsDetailInfo(comprehensiveLynxPreload=");
        sb.append(this.LIZ);
        sb.append(", cacheStrategyConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20808816Od LIZ() {
        return this.LIZIZ;
    }

    public final C966830b9q LIZIZ() {
        return this.LIZ;
    }

    public C20808916Oe() {
        this(null, null);
    }

    public C20808916Oe(C966830b9q c966830b9q, C20808816Od c20808816Od) {
        this.LIZ = c966830b9q;
        this.LIZIZ = c20808816Od;
    }
}
