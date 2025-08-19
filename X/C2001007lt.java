package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2001007lt {

    @SerializedName("widget_loop_state")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2001007lt) && Intrinsics.areEqual(this.LIZ, ((C2001007lt) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public C2001007lt() {
        this(-1);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinTaskExitData(widgetLoopStatus=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2001007lt(Integer num) {
        this.LIZ = num;
    }
}
