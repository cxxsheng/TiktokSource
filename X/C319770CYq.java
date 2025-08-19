package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319770CYq {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("blacklist")
    public final Map<String, String[]> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319770CYq)) {
            return false;
        }
        C319770CYq c319770CYq = (C319770CYq) obj;
        return this.LIZ == c319770CYq.LIZ && Intrinsics.areEqual(this.LIZIZ, c319770CYq.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, String[]> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteTraceConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String[]> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C319770CYq() {
        this(false, null);
    }

    public C319770CYq(boolean z, Map<String, String[]> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
