package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959920ayh {

    @SerializedName("shelf_height")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C959920ayh) && Intrinsics.areEqual(this.LIZ, ((C959920ayh) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfUiSettings(shelfHeight=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C959920ayh() {
        this(null);
    }

    public C959920ayh(Integer num) {
        this.LIZ = num;
    }
}
