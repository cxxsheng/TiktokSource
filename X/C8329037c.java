package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8329037c {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("white_scenes")
    public List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8329037c)) {
            return false;
        }
        C8329037c c8329037c = (C8329037c) obj;
        return this.LIZ == c8329037c.LIZ && Intrinsics.areEqual(this.LIZIZ, c8329037c.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JXExpireAutoRefreshConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteScenes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C8329037c() {
        this(false, null);
    }

    public C8329037c(boolean z, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
