package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ar4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279750Ar4 {

    @SerializedName("trigger_type")
    public final Integer LIZ;

    @SerializedName("trigger_num")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C279750Ar4)) {
            return false;
        }
        C279750Ar4 c279750Ar4 = (C279750Ar4) obj;
        return Intrinsics.areEqual(this.LIZ, c279750Ar4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c279750Ar4.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trigger(triggerType=");
        sb.append(this.LIZ);
        sb.append(", triggerNum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C279750Ar4() {
        this(null, null);
    }

    public C279750Ar4(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
