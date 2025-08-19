package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319660CYf {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("cache_key")
    public final HashMap<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319660CYf)) {
            return false;
        }
        C319660CYf c319660CYf = (C319660CYf) obj;
        return this.LIZ == c319660CYf.LIZ && Intrinsics.areEqual(this.LIZIZ, c319660CYf.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        HashMap<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMAIDoubleInviteListCacheConfig(enableCache=");
        sb.append(this.LIZ);
        sb.append(", cacheKeyMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C319660CYf() {
        this(1, null);
    }

    public C319660CYf(int i, HashMap<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
