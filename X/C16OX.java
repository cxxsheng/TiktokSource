package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16OX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OX {

    @SerializedName("comprehensive_lynx_preload")
    public final C966840b9r LIZ;

    @SerializedName("cache_strategy_config")
    public final C20808716Oc LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16OX)) {
            return false;
        }
        C16OX c16ox = (C16OX) obj;
        return Intrinsics.areEqual(this.LIZ, c16ox.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16ox.LIZIZ);
    }

    public final int hashCode() {
        C966840b9r c966840b9r = this.LIZ;
        int iHashCode = (c966840b9r == null ? 0 : c966840b9r.hashCode()) * 31;
        C20808716Oc c20808716Oc = this.LIZIZ;
        return iHashCode + (c20808716Oc != null ? c20808716Oc.hashCode() : 0);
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

    public final C20808716Oc LIZ() {
        return this.LIZIZ;
    }

    public final C966840b9r LIZIZ() {
        return this.LIZ;
    }

    public C16OX() {
        this(null, null);
    }

    public C16OX(C966840b9r c966840b9r, C20808716Oc c20808716Oc) {
        this.LIZ = c966840b9r;
        this.LIZIZ = c20808716Oc;
    }
}
