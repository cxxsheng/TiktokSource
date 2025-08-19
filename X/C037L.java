package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037L, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037L {

    @SerializedName("is_groupon")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C037L) && Intrinsics.areEqual(this.LIZ, ((C037L) obj).LIZ);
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
        sb.append("GetUsingCardResponse(isGroupon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C037L() {
        this(Boolean.FALSE);
    }

    public C037L(Boolean bool) {
        this.LIZ = bool;
    }
}
