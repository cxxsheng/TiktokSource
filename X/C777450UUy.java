package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777450UUy {

    @SerializedName("activity_stage")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777450UUy) && Intrinsics.areEqual(this.LIZ, ((C777450UUy) obj).LIZ);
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
        sb.append("NetFreeVIPActivityDetail(activityStage=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C777450UUy() {
        this(null);
    }

    public C777450UUy(Integer num) {
        this.LIZ = num;
    }
}
