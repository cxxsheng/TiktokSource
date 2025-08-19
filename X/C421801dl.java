package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421801dl {

    @SerializedName("anchor_info")
    public final C421901dm LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C421801dl) && Intrinsics.areEqual(this.LIZ, ((C421801dl) obj).LIZ);
    }

    public final int hashCode() {
        C421901dm c421901dm = this.LIZ;
        if (c421901dm == null) {
            return 0;
        }
        return c421901dm.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(anchorInformation=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C421901dm LIZ() {
        return this.LIZ;
    }

    public C421801dl(C421901dm c421901dm) {
        this.LIZ = c421901dm;
    }
}
