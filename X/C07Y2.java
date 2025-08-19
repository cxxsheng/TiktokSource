package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Y2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Y2 {

    @SerializedName("notice_type")
    public final Integer LIZ;

    @SerializedName("disable")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07Y2)) {
            return false;
        }
        C07Y2 c07y2 = (C07Y2) obj;
        return Intrinsics.areEqual(this.LIZ, c07y2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07y2.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeDisableStruct(type=");
        sb.append(this.LIZ);
        sb.append(", disable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07Y2() {
        this(0, Boolean.FALSE);
    }

    public C07Y2(Integer num, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = bool;
    }
}
