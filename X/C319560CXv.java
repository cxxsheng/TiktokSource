package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319560CXv {

    @SerializedName("preloadCovers")
    public List<String> LIZ;

    @SerializedName("cacheDisable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319560CXv)) {
            return false;
        }
        C319560CXv c319560CXv = (C319560CXv) obj;
        return Intrinsics.areEqual(this.LIZ, c319560CXv.LIZ) && this.LIZIZ == c319560CXv.LIZIZ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeConfig(preloadCovers=");
        sb.append(this.LIZ);
        sb.append(", cacheDisable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319560CXv() {
        this(null, false);
    }

    public C319560CXv(List<String> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
