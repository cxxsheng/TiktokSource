package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C807102yo implements InterfaceC807002yn {

    @SerializedName("lotties")
    public final Map<String, C1FEP> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C807102yo) && Intrinsics.areEqual(this.LIZ, ((C807102yo) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C1FEP> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieConfig(lotties=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1FEP> LIZ() {
        return this.LIZ;
    }

    public C807102yo() {
        this(null);
    }

    public C807102yo(Map<String, C1FEP> map) {
        this.LIZ = map;
    }
}
