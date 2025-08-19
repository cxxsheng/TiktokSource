package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062107vk {

    @SerializedName("icon_size_adjust")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2062107vk) && Intrinsics.areEqual(this.LIZ, ((C2062107vk) obj).LIZ);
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
        sb.append("IconOptConfig(isIconSizeAdjust=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C2062107vk() {
        this(Boolean.FALSE);
    }

    public C2062107vk(Boolean bool) {
        this.LIZ = bool;
    }
}
