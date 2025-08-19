package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319720CYl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("trigger_time")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("default_time")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319720CYl)) {
            return false;
        }
        C319720CYl c319720CYl = (C319720CYl) obj;
        return this.LIZ == c319720CYl.LIZ && Intrinsics.areEqual(this.LIZIZ, c319720CYl.LIZIZ) && this.LIZJ == c319720CYl.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Integer> map = this.LIZIZ;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MRShowingDelayConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", triggerTime=");
        sb.append(this.LIZIZ);
        sb.append(", defaultTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZJ() {
        return this.LIZIZ;
    }

    public C319720CYl() {
        this(false, null, -1);
    }

    public C319720CYl(boolean z, Map<String, Integer> map, int i) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = i;
    }
}
