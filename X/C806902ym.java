package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806902ym implements InterfaceC807002yn {

    @SerializedName("samples")
    public final Map<String, Float> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C806902ym) && Intrinsics.areEqual(this.LIZ, ((C806902ym) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Float> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeStateSeriesConfig(samples=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Float> LIZ() {
        return this.LIZ;
    }

    public C806902ym() {
        this(null);
    }

    public C806902ym(Map<String, Float> map) {
        this.LIZ = map;
    }
}
