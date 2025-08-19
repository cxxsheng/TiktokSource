package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1036103ue {

    @SerializedName("enable_f_plan_pendant_stop_round_jump")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1036103ue) && Intrinsics.areEqual(this.LIZ, ((C1036103ue) obj).LIZ);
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
        sb.append("ActivateEnableJumpModule(enableJump=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C1036103ue() {
        this(Boolean.FALSE);
    }

    public C1036103ue(Boolean bool) {
        this.LIZ = bool;
    }
}
