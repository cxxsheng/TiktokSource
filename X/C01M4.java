package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M4 {

    @SerializedName("has_condition")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01M4) && Intrinsics.areEqual(this.LIZ, ((C01M4) obj).LIZ);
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
        sb.append("CheckFastEntranceWindowConditionResponse(hasCondition=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C01M4() {
        this(Boolean.FALSE);
    }

    public C01M4(Boolean bool) {
        this.LIZ = bool;
    }
}
