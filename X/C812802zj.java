package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C812802zj {

    @SerializedName("play_time")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C812802zj) && Intrinsics.areEqual(this.LIZ, ((C812802zj) obj).LIZ);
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
        sb.append("RequestExtra(playTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C812802zj() {
        this(0);
    }

    public C812802zj(Integer num) {
        this.LIZ = num;
    }
}
