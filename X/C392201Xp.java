package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C392201Xp {

    @SerializedName("tab_edge_slide_width")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C392201Xp) && Intrinsics.areEqual(this.LIZ, ((C392201Xp) obj).LIZ);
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
        sb.append("TabConfig(edgeSlideWidth=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C392201Xp() {
        this(null);
    }

    public C392201Xp(Integer num) {
        this.LIZ = num;
    }
}
