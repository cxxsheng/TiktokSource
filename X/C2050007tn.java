package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2050007tn {

    @SerializedName("time_index")
    public Integer LIZ;

    @SerializedName("target_color")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2050007tn)) {
            return false;
        }
        C2050007tn c2050007tn = (C2050007tn) obj;
        return Intrinsics.areEqual(this.LIZ, c2050007tn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2050007tn.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorChange(seconds=");
        sb.append(this.LIZ);
        sb.append(", targetColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2050007tn() {
        this(-1, null);
    }

    public C2050007tn(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
