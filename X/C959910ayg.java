package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959910ayg {

    @SerializedName("shelf_height")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C959910ayg) && Intrinsics.areEqual(this.LIZ, ((C959910ayg) obj).LIZ);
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

    public C959910ayg() {
        this(null);
    }

    public C959910ayg(Integer num) {
        this.LIZ = num;
    }
}
