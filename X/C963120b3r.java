package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963120b3r {

    @SerializedName("enable_trace")
    public final boolean LIZ;

    @SerializedName("module_configs")
    public final List<C1451460nlV> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963120b3r)) {
            return false;
        }
        C963120b3r c963120b3r = (C963120b3r) obj;
        return this.LIZ == c963120b3r.LIZ && Intrinsics.areEqual(this.LIZIZ, c963120b3r.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C1451460nlV> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameLiveTraceConfig(enableTrace=");
        sb.append(this.LIZ);
        sb.append(", moduleConfigs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1451460nlV> LIZIZ() {
        return this.LIZIZ;
    }

    public C963120b3r() {
        this(false, null);
    }

    public C963120b3r(boolean z, List<C1451460nlV> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
