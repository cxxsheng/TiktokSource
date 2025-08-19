package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MU {

    @SerializedName("router_intercept_enable")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MU) && Intrinsics.areEqual(this.LIZ, ((C01MU) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiTabSettingEntity(canUseMultiTab=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C01MU() {
        this(null);
    }

    public C01MU(Boolean bool) {
        this.LIZ = bool;
    }
}
