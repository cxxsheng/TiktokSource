package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422101do {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("freq_ctrl_config")
    public final Map<String, C1919290zw4> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422101do)) {
            return false;
        }
        C422101do c422101do = (C422101do) obj;
        return this.LIZ == c422101do.LIZ && Intrinsics.areEqual(this.LIZIZ, c422101do.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, C1919290zw4> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveIconRedDotFreqSwitchConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1919290zw4> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C422101do() {
        this(false, null);
    }

    public C422101do(boolean z, Map<String, C1919290zw4> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
