package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361101Lq {

    @SerializedName("merge_num")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361101Lq) && Intrinsics.areEqual(this.LIZ, ((C361101Lq) obj).LIZ);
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
        sb.append("ClothesPreviewConfig(mergeNum=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C361101Lq() {
        this(null);
    }

    public C361101Lq(Integer num) {
        this.LIZ = num;
    }
}
