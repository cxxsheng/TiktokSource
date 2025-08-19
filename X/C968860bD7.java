package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968860bD7 {

    @SerializedName("ugc_item")
    public final C968850bD6 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C968860bD7) && Intrinsics.areEqual(this.LIZ, ((C968860bD7) obj).LIZ);
    }

    public final int hashCode() {
        C968850bD6 c968850bD6 = this.LIZ;
        if (c968850bD6 == null) {
            return 0;
        }
        return c968850bD6.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateItemData(ugcItem=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968850bD6 LIZ() {
        return this.LIZ;
    }

    public C968860bD7() {
        this(null);
    }

    public C968860bD7(C968850bD6 c968850bD6) {
        this.LIZ = c968850bD6;
    }
}
