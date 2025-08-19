package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUF {

    @SerializedName("replaceAll")
    public boolean LIZ;

    @SerializedName("tabIds")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUF)) {
            return false;
        }
        C0UUF c0uuf = (C0UUF) obj;
        return this.LIZ == c0uuf.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uuf.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainMobReplaceConfig(replaceAll=");
        sb.append(this.LIZ);
        sb.append(", tabIds=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C0UUF() {
        this(false, null);
    }

    public C0UUF(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
