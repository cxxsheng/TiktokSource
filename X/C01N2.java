package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01N2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N2 {

    @SerializedName("delay")
    public final Map<String, Long> LIZ;

    @SerializedName("enable_delay_setting")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01N2)) {
            return false;
        }
        C01N2 c01n2 = (C01N2) obj;
        return Intrinsics.areEqual(this.LIZ, c01n2.LIZ) && this.LIZIZ == c01n2.LIZIZ;
    }

    public final int hashCode() {
        Map<String, Long> map = this.LIZ;
        return ((map == null ? 0 : map.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSendStateConfigSettingConfig(delay=");
        sb.append(this.LIZ);
        sb.append(", enable_delay_setting=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Long> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C01N2() {
        this(MapsKt__MapsKt.emptyMap(), false);
    }

    public C01N2(Map<String, Long> map, boolean z) {
        this.LIZ = map;
        this.LIZIZ = z;
    }
}
