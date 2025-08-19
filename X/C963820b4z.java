package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963820b4z {

    @SerializedName("time_limit")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963820b4z) && Intrinsics.areEqual(this.LIZ, ((C963820b4z) obj).LIZ);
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
        sb.append("CampaignExtraInfo(timeLimit=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C963820b4z() {
        this(Boolean.FALSE);
    }

    public C963820b4z(Boolean bool) {
        this.LIZ = bool;
    }
}
