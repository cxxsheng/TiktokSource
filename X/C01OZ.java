package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OZ {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OZ)) {
            return false;
        }
        C01OZ c01oz = (C01OZ) obj;
        return Intrinsics.areEqual(this.LIZ, c01oz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01oz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UlikeTemplateReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C01OZ() {
        this(null, null);
    }

    public C01OZ(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
