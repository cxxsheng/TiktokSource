package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C802602y5 {

    @SerializedName("next_req_time")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C802602y5) && Intrinsics.areEqual(this.LIZ, ((C802602y5) obj).LIZ);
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
        sb.append("AssistantPushData(nextReqTimeS=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C802602y5() {
        this(null);
    }

    public C802602y5(Integer num) {
        this.LIZ = num;
    }
}
