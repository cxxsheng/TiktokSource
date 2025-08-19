package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359901Le {

    @SerializedName("layout_type")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C359901Le) && Intrinsics.areEqual(this.LIZ, ((C359901Le) obj).LIZ);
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
        sb.append("DuetInfo(layoutType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C359901Le() {
        this(null);
    }

    public C359901Le(Integer num) {
        this.LIZ = num;
    }
}
