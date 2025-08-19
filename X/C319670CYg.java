package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.settings.PreloadViewHolderConfig;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319670CYg {

    @SerializedName("open_reload_lynx_view_holder")
    public final boolean LIZ;

    @SerializedName("search_commodity_preload_config_list")
    public final Set<PreloadViewHolderConfig> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319670CYg)) {
            return false;
        }
        C319670CYg c319670CYg = (C319670CYg) obj;
        return this.LIZ == c319670CYg.LIZ && Intrinsics.areEqual(this.LIZIZ, c319670CYg.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<PreloadViewHolderConfig> set = this.LIZIZ;
        return i + (set == null ? 0 : set.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCommodityPreloadLynxViewHolderConfig(openPreloadLynxViewHolder=");
        sb.append(this.LIZ);
        sb.append(", preloadConfigList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Set<PreloadViewHolderConfig> LIZIZ() {
        return this.LIZIZ;
    }

    public C319670CYg() {
        this(true, null);
    }

    public C319670CYg(boolean z, Set<PreloadViewHolderConfig> set) {
        this.LIZ = z;
        this.LIZIZ = set;
    }
}
