package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0wbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791070wbG {

    @SerializedName("enable")
    public Boolean LIZ = Boolean.FALSE;

    @SerializedName("foregroud_cache_clean_limit")
    public Integer LIZIZ = 100;

    @SerializedName("backgroud_cache_clean_limit")
    public Integer LIZJ = 1024;

    @SerializedName("clean_interval")
    public Long LIZLLL = 3L;

    @SerializedName("exclude_specific_module")
    public Boolean LJ = Boolean.TRUE;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanByAvailableStorageConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", foregroudCacheCleanLimit=");
        sb.append(this.LIZIZ);
        sb.append(", backgroudCacheCleanLimit=");
        sb.append(this.LIZJ);
        sb.append(", cleanInterval=");
        sb.append(this.LIZLLL);
        sb.append(", excludeSpecificModule=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
