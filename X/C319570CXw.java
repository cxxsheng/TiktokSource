package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319570CXw {

    @SerializedName("preloadCovers")
    public List<String> LIZ;

    @SerializedName("cacheDisable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319570CXw)) {
            return false;
        }
        C319570CXw c319570CXw = (C319570CXw) obj;
        return Intrinsics.areEqual(this.LIZ, c319570CXw.LIZ) && this.LIZIZ == c319570CXw.LIZIZ;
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

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C319570CXw() {
        this(null, false);
    }

    public C319570CXw(List<String> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
